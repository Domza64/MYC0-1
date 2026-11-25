package org.myco_1.player.feature.songscan;

import org.myco_1.player.exception.ApiException;
import org.springframework.http.HttpStatus;

public class SongScanAlreadyInProgressException extends ApiException {
    public SongScanAlreadyInProgressException(String message) {
        super(message, null, HttpStatus.CONFLICT, "SONG_SCAN_IN_PROGRESS", true);
    }
}
