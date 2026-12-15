package org.myco_1.player.feature.songscan;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.jspecify.annotations.Nullable;

import java.time.Instant;

@Entity
@Table(name = "song_scan")
@Getter
@NoArgsConstructor
public class SongScanJobEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private SongScanStatus status;

    @Column(nullable = false)
    private Instant startedAt;

    @Nullable
    @Setter
    private Instant finishedAt;

    public SongScanJobEntity(SongScanStatus status, Instant startedAt) {
        this.status = status;
        this.startedAt = startedAt;
    }
}
