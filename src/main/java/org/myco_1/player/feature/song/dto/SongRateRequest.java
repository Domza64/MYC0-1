package org.myco_1.player.feature.song.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record SongRateRequest(
        @NotNull(message = "songId is required")
        Long songId,
        @NotNull(message = "rate is required")
        @Max(value = 5, message = "Maximum song rate is 5")
        @Min(value = 0, message = "Minimum song rate is 0")
        Integer rate
) {
}
