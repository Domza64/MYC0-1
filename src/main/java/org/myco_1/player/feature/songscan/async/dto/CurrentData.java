package org.myco_1.player.feature.songscan.async.dto;

import org.myco_1.player.feature.song.entity.SongEntity;

import java.util.Map;
import java.util.Set;

public record CurrentData(
        Map<String, SongEntity> allCurrentSongs,
        Set<String> authors,
        Set<String> albums
) {
}
