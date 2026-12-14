package org.myco_1.player.feature.song.repository;

import org.jspecify.annotations.Nullable;
import org.myco_1.player.feature.song.dto.SimpleSongView;
import org.myco_1.player.feature.song.dto.SongWithRatingView;
import org.myco_1.player.feature.song.entity.SongEntity;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface SongRepository extends JpaRepository<SongEntity, Long> {
    List<SongEntity> findAllByOrderByCreatedAtDesc(Pageable pageable);
    List<SongEntity> findByFolderId(@Nullable Long folderId);

    @Query(value = """
            SELECT
                s.id,
                s.title,
                s.genres,
                s.year,
                s.image,
                s.duration,
                s.file_path,
                s.file_name,
                s.file_size,
                COALESCE(sr.rate, 0) AS rating
            FROM songs s
            JOIN authors_songs aus
                ON s.id = aus.song_id
            LEFT JOIN song_rates sr
                ON s.id = sr.song_id
                AND sr.user_id = :userId
            WHERE aus.author_id = :authorId
            """, nativeQuery = true)
    List<SongWithRatingView> findByAuthor(Long userId, Long authorId);

    @Query(value = """
            SELECT
                s.id,
                s.title,
                s.genres,
                s.year,
                s.image,
                s.duration,
                s.file_path,
                s.file_name,
                s.file_size,
                COALESCE(sr.rate, 0) AS rating
            FROM songs s
            JOIN albums_songs als
                ON s.id = als.song_id
            LEFT JOIN song_rates sr
                ON s.id = sr.song_id
                AND sr.user_id = :userId
            WHERE als.album_id = :albumId
            """, nativeQuery = true)
    List<SongWithRatingView> findByAlbum(Long userId, Long albumId);

    @Query(value = """
            SELECT
                s.id,
                s.title,
                s.genres,
                s.year,
                s.image,
                s.duration,
                s.file_path,
                s.file_name,
                s.file_size,
                COALESCE(sr.rate, 0) AS rating
            FROM songs s
            JOIN playlists_songs pls
                ON s.id = pls.song_id
            LEFT JOIN song_rates sr
                ON s.id = sr.song_id
                AND sr.user_id = :userId
            WHERE pls.playlist_id = :playlistId
            """, nativeQuery = true)
    List<SongWithRatingView> findByPlaylist(Long userId, Long playlistId);

    @Query(value = """
            SELECT
                s.id,
                s.title,
                s.genres,
                s.year,
                s.image,
                s.duration,
                s.file_path,
                s.file_name,
                s.file_size,
                COALESCE(sr.rate, 0) AS rating
            FROM songs s
            JOIN song_play_record spr
                on s.id = spr.song_id
            LEFT JOIN song_rates sr
                ON s.id = sr.song_id
                AND sr.user_id = :userId
            WHERE spr.user_id = :userId
            ORDER BY s.created_at DESC
            LIMIT :limit
            """, nativeQuery = true)
    List<SongWithRatingView> findByPlayHistory(Long userId, int limit);

    @Query(value = """
            SELECT *
            FROM songs
            WHERE search_text ILIKE '%' || :query || '%'
            ORDER BY
                CASE
                    WHEN search_text ILIKE :query || '%' THEN 0
                    ELSE 1
                END
            LIMIT :limit
            """, nativeQuery = true)
    List<SimpleSongView> autocomplete(String query, int limit);
}
