package org.myco_1.player.feature.songscan.async.dto;

import java.util.Map;
import java.util.Set;

public record ScanResult(
        // Key is folder path, value contains all subfolders (paths)
        Map<String, Set<String>> folders,
        // Key is song path+filename, value is song data
        Map<String, ScannedSong> songs,
        // Key is author name, value is set of song path+filename
        Map<String, Set<String>> authorsSongs,
        // Key is album name, value is set of song path+filename
        Map<String, Set<String>> albumsSongs,
        // Key is album name, value is set of it's authors
        Map<String, Set<String>> albumsAuthors
) {
}
