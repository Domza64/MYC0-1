package org.myco_1.player.feature.songscan.async;

import lombok.extern.slf4j.Slf4j;
import org.myco_1.player.feature.songscan.async.dto.ImportResult;
import org.myco_1.player.feature.songscan.async.dto.ParsedSongData;
import org.myco_1.player.feature.songscan.async.dto.ScanResult;
import org.myco_1.player.feature.songscan.async.dto.ScannedSong;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.stream.Stream;

@Slf4j
@Service
public class SongImportManagerService {
    private final Path musicDirectory;
    private final SongParserService songParserService;
    private final DatabaseImportService databaseImportService;

    public SongImportManagerService(
            @Value("${app.music.directory}") String directory,
            SongParserService songParserService,
            DatabaseImportService databaseImportService) {
        this.musicDirectory = Path.of(directory);
        this.songParserService = songParserService;
        this.databaseImportService = databaseImportService;
    }

    @Transactional(rollbackFor = Exception.class)
    public void performImport() throws IOException {
        List<File> files = getMusicFiles();

        // Look at ScanResult record for definitions
        Map<String, Set<String>> folders = new HashMap<>();
        Map<String, ScannedSong> songs = new HashMap<>();
        Map<String, Set<String>> authorsSongs = new HashMap<>();
        Map<String, Set<String>> albumsSongs = new HashMap<>();
        Map<String, Set<String>> albumsAuthors = new HashMap<>();

        for (File file : files) {
            // TODO: what about image path from parsedSongData?
            ParsedSongData parsedSongData = songParserService.parse(file);
            String relativePath = musicDirectory.relativize(file.toPath()).toString();

            collectFolders(folders, file);
            addAuthorSongs(authorsSongs, parsedSongData.getAuthors(), relativePath);
            addAlbumSongs(albumsSongs, parsedSongData.getAuthors(), relativePath);
            addAlbumAuthors(albumsAuthors, parsedSongData.getAlbums(), parsedSongData.getAuthors());
        }

        // 2. update db
        ImportResult result = databaseImportService.syncData(new ScanResult(
                folders,
                songs,
                authorsSongs,
                albumsSongs,
                albumsAuthors
        ));

        log.info("Added {} new songs, removed {} songs and updated {} songs.",
                result.added(),
                result.deleted(),
                result.updated()
        );
    }

    private void addAuthorSongs(Map<String, Set<String>> authorsSongs, List<String> authors, String songPath) {
        for (String author : authors) {
            authorsSongs.putIfAbsent(author, new HashSet<>());
            authorsSongs.get(author).add(songPath);
        }
    }

    private void addAlbumSongs(Map<String, Set<String>> albumsSongs, List<String> albums, String songPath) {
        for (String album : albums) {
            albumsSongs.putIfAbsent(album, new HashSet<>());
            albumsSongs.get(album).add(songPath);
        }
    }

    private void addAlbumAuthors(Map<String, Set<String>> albumsAuthors, List<String> albums, List<String> authors) {
        if (authors.isEmpty() || albums.isEmpty()) return;

        for (String album : albums) {
            albumsAuthors.putIfAbsent(album, new HashSet<>());
            albumsAuthors.get(album).addAll(authors);
        }
    }

    private void collectFolders(Map<String, Set<String>> folders, File file) {
        Path relativePath = musicDirectory.relativize(file.toPath());
        Path parent = relativePath.getParent();

        if (parent == null) {
            return;
        }

        // Walk up the directory tree.
        while (parent != null) {
            String folderPath = parent.toString();

            folders.putIfAbsent(folderPath, new HashSet<>());

            Path parentFolder = parent.getParent();

            if (parentFolder != null) {
                folders.putIfAbsent(parentFolder.toString(), new HashSet<>());
                folders.get(parentFolder.toString()).add(folderPath);
            } else {
                // Add the folder to the root directory.
                folders.putIfAbsent("", new HashSet<>());
                folders.get("").add(folderPath);
            }

            parent = parentFolder;
        }
    }

    private List<File> getMusicFiles() throws IOException {
        try (Stream<Path> files = Files.walk(musicDirectory)) {
            return files
                    .filter(Files::isRegularFile)
                    .map(Path::toFile)
                    .toList();
        }
    }
}
