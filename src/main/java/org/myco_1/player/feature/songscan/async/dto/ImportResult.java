package org.myco_1.player.feature.songscan.async.dto;

public record ImportResult(
        int updated,
        int deleted,
        int added
) {
}
