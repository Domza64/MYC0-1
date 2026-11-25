package org.myco_1.player.feature.songscan;

import lombok.RequiredArgsConstructor;
import org.myco_1.player.feature.songscan.async.SongScanService;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SongScanClientService {
    private final SongScanService songScanService;
    private final SongScanRepository songScanRepository;

    public void scanLocalLibrary() {
        if (songScanRepository.findByStatus(SongScanStatus.IN_PROGRESS).isPresent()) {
            throw new SongScanAlreadyInProgressException("Song scan is already running");
        }
        songScanService.startImport();
    }
}
