package org.myco_1.player.feature.songscan.async;

import lombok.RequiredArgsConstructor;
import org.myco_1.player.feature.songscan.SongScanJobEntity;
import org.myco_1.player.feature.songscan.SongScanRepository;
import org.myco_1.player.feature.songscan.SongScanStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Service
@RequiredArgsConstructor
public class SongScanStatusService {
    private final SongScanRepository repository;

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public SongScanJobEntity start(Instant now) {
        return repository.save(
                new SongScanJobEntity(SongScanStatus.IN_PROGRESS, now)
        );
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void finish(Long scanId, SongScanStatus status) {
        repository.finish(scanId, status.name());
    }
}
