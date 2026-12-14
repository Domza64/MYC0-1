package org.myco_1.player.feature.folder;

import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.myco_1.player.exception.ResourceNotFoundException;
import org.myco_1.player.feature.song.SongRateService;
import org.myco_1.player.feature.song.entity.SongEntity;
import org.myco_1.player.feature.song.repository.SongRepository;
import org.myco_1.player.feature.song.dto.SongResponse;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class FolderService {
    private final SongRateService songRateService;
    private final FolderRepository folderRepository;
    private final SongRepository songRepository;

    /**
     * Retrieves folders by their parent ID.
     *
     * @param parentId the ID of the parent folder, or {@code null} to retrieve folders in the root folder
     * @return the list of folders belonging to the specified parent
     */
    public List<FolderResponse> getFolders(@Nullable Long parentId) {
        if (parentId != null) getFolderEntity(parentId); // Throws error if author doesn't exist

        return folderRepository.findByParentId(parentId)
                .stream()
                .map(FolderResponse::from)
                .toList();
    }

    /**
     * Retrieves songs from folder by its ID.
     *
     * @param folderId the ID of the folder, or {@code null} to retrieve songs in the root folder
     * @return the list of songs belonging to the specified folder
     */
    public List<SongResponse> getSongs(Long userId, @Nullable Long folderId) {
        if (folderId != null) getFolderEntity(folderId); // Throws error if folder doesn't exist

        List<SongEntity> songs = songRepository.findByFolderId(folderId);
        Map<Long, Integer> ratings = songRateService.getRatings(userId, songs);

        return songs
                .stream()
                .map(entity -> SongResponse.from(entity, ratings.getOrDefault(entity.getId(), 0)))
                .toList();
    }

    private FolderEntity getFolderEntity(Long folderId) {
        return folderRepository.findById(folderId)
                .orElseThrow(() -> new ResourceNotFoundException("Folder %s not found.".formatted(folderId)));
    }
}
