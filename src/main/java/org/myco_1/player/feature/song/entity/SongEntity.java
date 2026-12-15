package org.myco_1.player.feature.song.entity;

import jakarta.persistence.*;
import lombok.*;
import org.jspecify.annotations.Nullable;

import java.time.Instant;
import java.util.List;

@Entity
@Table(name = "songs")
@Getter
@NoArgsConstructor
public class SongEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Nullable
    private String title;

    @Nullable
    private List<String> genres;

    @Nullable
    private Integer year;

    @Nullable
    private String image;

    @Nullable
    private Integer duration;

    @Column(nullable = false)
    private String filePath;

    @Column(nullable = false)
    private String fileName;

    @Column(nullable = false)
    private Long fileSize;

    @Nullable
    private Long folderId;

    @Column(nullable = false)
    private Instant createdAt;
}
