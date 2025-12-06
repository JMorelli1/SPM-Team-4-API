package com.spm.reelTime.model;

import com.spm.reelTime.enums.FavoriteType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserFavorite {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    public String userId;
    @Enumerated(EnumType.STRING)
    public FavoriteType favoriteType;
    public String favoriteId;
}
