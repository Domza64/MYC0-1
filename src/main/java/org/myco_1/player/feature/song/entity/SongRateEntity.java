package org.myco_1.player.feature.song.entity;

import lombok.Getter;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;

@Entity
@Table(name = "song_rates")
@IdClass(SongRateId.class)
@Getter
@NoArgsConstructor
public class SongRateEntity {

    @Id
    @Column(name = "user_id")
    private Long userId;

    @Id
    @Column(name = "song_id")
    private Long songId;

    @Column(nullable = false)
    private Integer rate;
}
