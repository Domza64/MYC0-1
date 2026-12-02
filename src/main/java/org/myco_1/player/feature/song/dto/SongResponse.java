package org.myco_1.player.feature.song.dto;

import org.jspecify.annotations.Nullable;
import org.myco_1.player.feature.song.entity.SongEntity;

import java.util.List;

public record SongResponse(
    Long id,
    @Nullable String title,
    List<String> genres,
    @Nullable Integer year,
    @Nullable String image,
    @Nullable Integer duration,
    String filePath,
    String fileName,
    Long fileSize,
    int rating
) {
    public static SongResponse from(SongWithRatingView song) {
        return new SongResponse(
                song.getId(),
                song.getTitle(),
                song.getGenres(),
                song.getYear(),
                song.getImage(),
                song.getDuration(),
                song.getFilePath(),
                song.getFileName(),
                song.getFileSize(),
                song.getRating()
        );
    }

    public static SongResponse from(SongEntity song, Integer rating) {
        return new SongResponse(
                song.getId(),
                song.getTitle(),
                song.getGenres(),
                song.getYear(),
                song.getImage(),
                song.getDuration(),
                song.getFilePath(),
                song.getFileName(),
                song.getFileSize(),
                rating
        );
    }
}
