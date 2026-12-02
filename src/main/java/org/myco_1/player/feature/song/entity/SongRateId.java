package org.myco_1.player.feature.song.entity;

import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Getter
@NoArgsConstructor
public class SongRateId implements Serializable {
    private Long userId;
    private Long songId;
}
