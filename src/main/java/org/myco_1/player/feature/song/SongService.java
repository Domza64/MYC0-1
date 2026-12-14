package org.myco_1.player.feature.song;

import lombok.RequiredArgsConstructor;
import org.myco_1.player.feature.song.dto.SongResponse;
import org.myco_1.player.feature.song.entity.SongEntity;
import org.myco_1.player.feature.song.repository.SongRepository;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class SongService {
    private final SongRateService songRateService;
    private final SongRepository songRepository;

    public List<SongResponse> getSongs(Long userId, Pageable pageable) {
        List<SongEntity> songs = songRepository.findAllByOrderByCreatedAtDesc(pageable);
        Map<Long, Integer> ratings = songRateService.getRatings(userId, songs);

        return songs
                .stream()
                .map(entity -> SongResponse.from(entity, ratings.getOrDefault(entity.getId(), 0)))
                .toList();
    }

    public List<SongResponse> getPlayHistory(Long userId, int limit) {
        return songRepository.findByPlayHistory(userId, limit)
                .stream()
                .map(SongResponse::from)
                .toList();
    }
}
