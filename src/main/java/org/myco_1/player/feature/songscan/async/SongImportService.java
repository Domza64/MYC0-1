package org.myco_1.player.feature.songscan.async;

import lombok.extern.slf4j.Slf4j;
import org.myco_1.player.feature.album.AlbumRepository;
import org.myco_1.player.feature.author.AuthorRepository;
import org.myco_1.player.feature.song.entity.SongEntity;
import org.myco_1.player.feature.song.repository.SongRepository;
import org.myco_1.player.feature.songscan.async.dto.CurrentData;
import org.myco_1.player.feature.songscan.async.dto.SongParserResult;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Slf4j
@Service
public class SongImportService {
    private final SongRepository songRepository;
    private final Path musicDirectory;
    private final SongParserService songParserService;
    private final AuthorRepository authorRepository;
    private final AlbumRepository albumRepository;
    public SongImportService(
            SongRepository songRepository,
            @Value("${app.music.directory}") String directory,
            SongParserService songParserService,
            AuthorRepository authorRepository,
            AlbumRepository albumRepository
    ) {
        this.songRepository = songRepository;
        this.musicDirectory = Path.of(directory);
        this.songParserService = songParserService;
        this.authorRepository = authorRepository;
        this.albumRepository = albumRepository;
    }

    @Transactional(rollbackFor = Exception.class)
    public void performImport(Instant now) throws IOException {
        CurrentData currentData = getCurrentData();

        List<SongEntity> newSongs = new LinkedList<>();

        for (File file : getMusicFiles()) {
            String relativePath = musicDirectory.relativize(file.toPath()).toString();

            if (currentData.allCurrentSongs().containsKey(relativePath)) {
                // Song already in db, skip updating for now
            } else {
                SongParserResult result = songParserService.parse(file, now, relativePath);
                newSongs.add(result.newSong());
                // TODO: Handle authors, albums and image from result and handle folders
            }

            currentData.allCurrentSongs().remove(relativePath);
        }

        // All songs that exist as physical files were already removed from allCurrentSongs, this means that
        // we can safely remove all songs remaining in it from db as they no longer have their physical files
        // Of course in future this will be decided based on audio fingerprints and not on file paths, so if
        // song is moved to another folder or renamed, it's seen as same song
        List<Long> idsToDelete = currentData.allCurrentSongs().values()
                .stream()
                .map(SongEntity::getId)
                .toList();
        songRepository.deleteAllById(idsToDelete);

        songRepository.saveAll(newSongs);
        log.info("Imported {} new songs and removed {} songs.", newSongs.size(),  idsToDelete.size());
    }

    private CurrentData getCurrentData() {
        Map<String, SongEntity> allCurrentSongs = songRepository.findAll() // replace with some more light-weight model
                .stream()
                .collect(Collectors.toMap(
                        SongEntity::getFilePath,
                        Function.identity()
                ));
        Set<String> authors = new HashSet<>(
                authorRepository.findAll()
                        .stream()
                        .map(ae -> ae.getName().toLowerCase())
                        .toList()
        );
        Set<String> albums = new HashSet<>(
                albumRepository.findAll()
                        .stream()
                        .map(al -> al.getTitle().toLowerCase())
                        .toList()
        );

        return new CurrentData(
                allCurrentSongs,
                authors,
                albums
        );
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