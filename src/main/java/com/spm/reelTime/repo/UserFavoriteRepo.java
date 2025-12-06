package com.spm.reelTime.repo;

import com.spm.reelTime.model.UserFavorite;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserFavoriteRepo extends JpaRepository<UserFavorite, String> {
    public List<UserFavorite> getFavoritesByUserId(@Param("userId") String userId);
    public UserFavorite deleteByUserIdAndFavoriteId(@Param("userId") String userId, @Param("favoriteId") String favoriteId);
    public Optional<UserFavorite> findByFavoriteIdAndUserId(@Param("favoriteId") String favoriteId, @Param("userId") String userId);
}
