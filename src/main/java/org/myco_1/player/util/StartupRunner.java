package org.myco_1.player.util;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.myco_1.player.feature.songscan.SongScanRepository;
import org.myco_1.player.feature.songscan.SongScanStatus;
import org.myco_1.player.feature.user.Role;
import org.myco_1.player.feature.user.UserEntity;
import org.myco_1.player.feature.user.UserRepository;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Component
@RequiredArgsConstructor
public class StartupRunner {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final SongScanRepository songScanRepository;

    @EventListener(ApplicationReadyEvent.class)
    @Transactional
    public void onStartup() {
        if (userRepository.findAll().isEmpty()) {
            UserEntity admin = new UserEntity(
                    "admin",
                    Role.ADMIN,
                    passwordEncoder.encode("admin")
            );

            userRepository.save(admin);
            log.info("Default admin user created");
        }

        songScanRepository.findByStatus(SongScanStatus.IN_PROGRESS).ifPresent(songScan -> {
            songScanRepository.finish(songScan.getId(), SongScanStatus.FAILED.name());
        });
    }
}
