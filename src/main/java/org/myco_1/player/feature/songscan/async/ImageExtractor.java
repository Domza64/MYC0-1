package org.myco_1.player.feature.songscan.async;

import org.apache.tika.metadata.Metadata;
import org.apache.tika.parser.ParseContext;
import org.apache.tika.extractor.EmbeddedDocumentExtractor;
import org.apache.tika.io.TikaInputStream;

import java.io.*;
import java.nio.file.*;
import java.util.List;

public class ImageExtractor {

    public static ParseContext getParseContext(List<byte[]> images) {
        ParseContext context = new ParseContext();

        EmbeddedDocumentExtractor extractor = new EmbeddedDocumentExtractor() {

            @Override
            public boolean shouldParseEmbedded(
                    Metadata metadata, ParseContext context
            ) {
                String contentType = metadata.get("Content-Type");
                return contentType != null && contentType.startsWith("image/");
            }

            @Override
            public void parseEmbedded(
                    TikaInputStream stream,
                    org.xml.sax.ContentHandler handler,
                    Metadata metadata,
                    ParseContext context,
                    boolean outputHtml
            ) throws IOException {
                images.add(stream.readAllBytes());
            }
        };

        context.set(EmbeddedDocumentExtractor.class, extractor);
        return context;
    }
}
