package org.myco_1.player.feature.songscan.async.dto;

import lombok.Getter;
import org.jspecify.annotations.Nullable;

import java.io.File;
import java.util.LinkedList;
import java.util.List;

@Getter
public class ParsedSongData {
    private final File file;
    private final List<String> authors;
    private final List<String> albums;
    private final List<String> genres;
    private @Nullable String imagePath;
    private @Nullable String title;
    private @Nullable Integer year;
    private @Nullable Integer duration;

    public ParsedSongData(File file) {
        this.file = file;
        this.authors = new LinkedList<>();
        this.albums = new LinkedList<>();
        this.genres = new LinkedList<>();
    }

    public void setImagePath(@Nullable String imagePath) {
        this.imagePath = imagePath;
    }

    public void setTitle(@Nullable String title) {
        this.title = title;
    }

    public void setYear(@Nullable Integer year) {
        this.year = year;
    }

    public void setDuration(@Nullable Integer duration) {
        this.duration = duration;
    }
}
