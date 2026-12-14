package org.myco_1.player.feature.song.dto;

import java.util.List;

public interface SongWithRatingView {
    Long getId();
    String getTitle();
    List<String> getGenres();
    Integer getYear();
    String getImage();
    Integer getDuration();
    String getFilePath();
    String getFileName();
    Long getFileSize();
    Integer getRating();
}
