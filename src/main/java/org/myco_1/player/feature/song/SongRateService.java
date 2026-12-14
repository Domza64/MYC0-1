package org.myco_1.player.feature.song;

import lombok.RequiredArgsConstructor;
import org.myco_1.player.feature.song.dto.SongRateRequest;
import org.myco_1.player.feature.song.entity.SongEntity;
import org.myco_1.player.feature.song.entity.SongRateEntity;
import org.myco_1.player.feature.song.repository.SongRateRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SongRateService {
    private final SongRateRepository songRateRepository;

    public Map<Long, Integer> getRatings(Long userId, List<SongEntity> songs) {
        List<Long> songIds = songs.stream()
                .map(SongEntity::getId)
                .toList();

        return songRateRepository
                .findAllByUserIdAndSongIdIn(userId, songIds)
                .stream()
                .collect(Collectors.toMap(
                        SongRateEntity::getSongId,
                        SongRateEntity::getRate
                ));
    }

    @Transactional
    public void rateSong(Long userId, SongRateRequest request) {
        songRateRepository.rateSong(userId, request.songId(), request.rate());
    }
}
