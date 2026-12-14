package org.myco_1.player.feature.songscan.async.dto;

import org.myco_1.player.feature.album.AlbumEntity;
import org.myco_1.player.feature.author.AuthorEntity;
import org.myco_1.player.feature.song.entity.SongEntity;

import java.util.Optional;

public record SongParserResult(
        SongEntity newSong,
        Optional<byte[]> image,
        Optional<AuthorEntity> author,
        Optional<AlbumEntity> album
) {
}
