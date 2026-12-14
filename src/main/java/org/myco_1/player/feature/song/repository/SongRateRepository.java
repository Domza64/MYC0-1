package org.myco_1.player.feature.song.repository;

import org.myco_1.player.feature.song.entity.SongRateEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SongRateRepository extends JpaRepository<SongRateEntity, Long> {
    List<SongRateEntity> findAllByUserIdAndSongIdIn(Long userId, List<Long> songId);

    @Modifying
    @Query(value = """
        INSERT INTO song_rates (song_id, user_id, rate)
        VALUES (:songId, :userId, :rate)
        ON CONFLICT (song_id, user_id)
        DO UPDATE SET rate = EXCLUDED.rate
    """, nativeQuery = true)
    void rateSong(Long userId, Long songId, Integer rate);
}
