package org.myco_1.player.feature.songscan.async;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.myco_1.player.feature.songscan.SongScanEntity;
import org.myco_1.player.feature.songscan.SongScanStatus;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.*;

@Service
@RequiredArgsConstructor
@Slf4j
public class SongScanService {
    private final SongScanStatusService statusService;
    private final SongImportService songImportService;

    @Async
    public void startImport() {
        log.info("Song import started");
        Instant now = Instant.now();

        SongScanEntity scan = statusService.start(now);
        SongScanStatus status = SongScanStatus.FINISHED;

        try {
            songImportService.performImport(now);
        } catch (Exception ex) {
            status = SongScanStatus.FAILED;
            log.error("Import failed", ex);
        }

        statusService.finish(scan.getId(), status);
    }
}
