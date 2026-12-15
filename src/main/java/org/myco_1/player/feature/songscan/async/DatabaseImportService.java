package org.myco_1.player.feature.songscan.async;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.myco_1.player.feature.folder.FolderEntity;
import org.myco_1.player.feature.folder.FolderRepository;
import org.myco_1.player.feature.songscan.async.dto.ImportResult;
import org.myco_1.player.feature.songscan.async.dto.ScanResult;
import org.myco_1.player.feature.songscan.async.dto.ScannedSong;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.file.Path;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class DatabaseImportService {
    private final FolderRepository folderRepository;

    @Transactional
    public ImportResult syncData(ScanResult scan) {
        // 1 Synchronize entities and collect IDs.
        // Keys are path for folder/song and name for author/album, while values are database IDs.
        Map<String, Long> folderIds = syncFolders(scan.folders());
        Map<String, Long> authorIds = syncAuthors(scan.authorsSongs().keySet());
        Map<String, Long> albumIds = syncAlbums(scan.albumsSongs().keySet());
        Map<String, Long> songIds = syncSongs(scan.songs());

        // 2 Synchronize relationships.
        syncSongFolders(scan.songs(), folderIds, songIds);
        syncAuthorSongs(scan.authorsSongs(), authorIds, songIds);
        syncAlbumSongs(scan.albumsSongs(), albumIds, songIds);
        syncAlbumAuthors(scan.albumsAuthors(), albumIds, authorIds);

        return new ImportResult(0, 0, 0);
    }

    // Entity sync methods

    private Map<String, Long> syncSongs(Map<String, ScannedSong> songs) {
        // TODO: Implement
        return Map.of();
    }

    private Map<String, Long> syncAuthors(Set<String> authors) {
        // TODO: Implement
        return Map.of();
    }

    private Map<String, Long> syncAlbums(Set<String> albums) {
        // TODO: Implement
        return Map.of();
    }

    private Map<String, Long> syncFolders(Map<String, Set<String>> scannedFolders) {
        Map<String, FolderEntity> existingFolders = folderRepository.findAll()
                .stream()
                .collect(Collectors.toMap(
                        FolderEntity::getPath,
                        Function.identity()
                ));

        // Delete folders that no longer exist on FS
        Set<String> pathsToDelete = new HashSet<>(existingFolders.keySet());
        pathsToDelete.removeAll(scannedFolders.keySet());
        folderRepository.deleteByPathIn(pathsToDelete);
        existingFolders.keySet().removeAll(pathsToDelete);

        // Insert new folders
        List<String> pathsToCreate = scannedFolders.keySet()
                .stream()
                .filter(path -> !existingFolders.containsKey(path)) // remove folders that already exist
                .filter(path -> !path.isEmpty()) // Don't create root folder
                // makes sure that nested folders are created last to prevent trying to insert folder whose parent hasn't been created yet
                .sorted(Comparator.comparingInt(path -> Path.of(path).getNameCount()))
                .toList();

        for (String path : pathsToCreate) {
            Path folderPath = Path.of(path);
            String name = folderPath.getFileName().toString();

            Path parent = folderPath.getParent();
            Long parentId = parent == null
                    ? null
                    : existingFolders.get(parent.toString()).getId();

            FolderEntity folder = new FolderEntity(name, path, parentId);

            folder = folderRepository.save(folder);

            existingFolders.put(path, folder);
        }

        return existingFolders.values()
                .stream()
                .collect(Collectors.toMap(
                        FolderEntity::getPath, FolderEntity::getId
                ));
    }

    // Relationship sync methods - TODO: Implement these

    private void syncAlbumAuthors(Map<String, Set<String>> stringSetMap, Map<String, Long> albumIds, Map<String, Long> authorIds) {
    }

    private void syncAlbumSongs(Map<String, Set<String>> stringSetMap, Map<String, Long> albumIds, Map<String, Long> songIds) {
    }

    private void syncAuthorSongs(Map<String, Set<String>> stringSetMap, Map<String, Long> authorIds, Map<String, Long> songIds) {
    }

    private void syncSongFolders(Map<String, ScannedSong> songs, Map<String, Long> folderIds, Map<String, Long> songIds) {
    }
}
