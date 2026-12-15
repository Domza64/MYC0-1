package org.myco_1.player.feature.folder;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.jspecify.annotations.Nullable;

@Entity
@Table(name = "folders")
@Getter
@NoArgsConstructor
public class FolderEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String path;

    @Nullable
    private Long parentId;

    public FolderEntity(String name, String path, @Nullable Long parentId) {
        this.name = name;
        this.path = path;
        this.parentId = parentId;
    }
}
