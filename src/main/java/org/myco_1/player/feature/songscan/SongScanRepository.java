package org.myco_1.player.feature.songscan;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface SongScanRepository extends JpaRepository<SongScanJobEntity, Long> {
    Optional<SongScanJobEntity> findByStatus(SongScanStatus status);

    @Modifying
    @Query(value = """
                UPDATE song_scan
                    SET status = :songScanStatus, finished_at = now()
                    WHERE id = :songScanId
            """, nativeQuery = true)
    void finish(Long songScanId, String songScanStatus);
}
