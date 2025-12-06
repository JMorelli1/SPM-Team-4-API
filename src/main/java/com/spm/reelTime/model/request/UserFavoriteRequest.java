package com.spm.reelTime.model.request;

import com.spm.reelTime.enums.FavoriteType;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

import java.io.Serializable;

public class UserFavoriteRequest implements Serializable {
    public String userId;
    @Enumerated(EnumType.STRING)
    public FavoriteType favoriteType;
    public String favoriteId;
}
