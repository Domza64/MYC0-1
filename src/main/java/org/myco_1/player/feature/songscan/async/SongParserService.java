package org.myco_1.player.feature.songscan.async;

import lombok.extern.slf4j.Slf4j;
import org.apache.tika.io.TikaInputStream;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.metadata.TikaCoreProperties;
import org.apache.tika.metadata.XMPDM;
import org.apache.tika.parser.AutoDetectParser;
import org.apache.tika.sax.BodyContentHandler;
import org.jspecify.annotations.Nullable;
import org.myco_1.player.feature.songscan.async.dto.ParsedSongData;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Slf4j
@Service
public class SongParserService {
    private final AutoDetectParser parser;

    public SongParserService() {
        this.parser = new AutoDetectParser();
    }

    public final ParsedSongData parse(File file) {
        ParsedSongData parsedSongData = new ParsedSongData(file);
        List<byte[]> images = new ArrayList<>();

        try {
            Metadata metadata = new Metadata();

            try (TikaInputStream stream = TikaInputStream.get(file)) {
                parser.parse(
                        stream,
                        new BodyContentHandler(-1),
                        metadata,
                        ImageExtractor.getParseContext(images)
                );
            }

            extractAndPopulateMetadata(metadata, parsedSongData);

        } catch (Exception e) {
            log.warn("Unable to parse file: {}", file, e);
        }

        if (!images.isEmpty()) {
            images.getFirst(); // TODO: save to some tmp dir and return that path
            // parsedSongData.setImagePath(tmpPath);
        }

        return parsedSongData;
    }

    private void extractAndPopulateMetadata(Metadata metadata, ParsedSongData parsedSongData) {
        parsedSongData.setTitle(
                metadata.get(TikaCoreProperties.TITLE)
        );

        parsedSongData.getAuthors().addAll(
                getValues(metadata, XMPDM.ARTIST.getName())
        );

        parsedSongData.getAlbums().addAll(
                getValues(metadata, XMPDM.ALBUM.getName())
        );

        parsedSongData.getGenres().addAll(
                getValues(metadata, XMPDM.GENRE.getName())
        );

        parsedSongData.setYear(
                parseInteger(metadata.get(XMPDM.RELEASE_DATE))
        );

        parsedSongData.setDuration(
                parseInteger(metadata.get(XMPDM.DURATION))
        );
    }

    private List<String> getValues(Metadata metadata, String key) {
        return Arrays.stream(metadata.getValues(key))
                .filter(value -> value != null && !value.isBlank())
                .distinct()
                .toList();
    }

    private @Nullable Integer parseInteger(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }

        try {
            return (int) Double.parseDouble(value);
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
