package com.spm.reelTime.service;

import com.spm.reelTime.model.User;
import com.spm.reelTime.model.UserFavorite;
import com.spm.reelTime.model.request.UserFavoriteRequest;
import com.spm.reelTime.repo.UserFavoriteRepo;
import com.spm.reelTime.repo.UserRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private UserRepo userRepo;
    private UserFavoriteRepo userFavoriteRepo;

    public UserService(UserRepo userRepo, UserFavoriteRepo userFavoriteRepo) {
        this.userRepo = userRepo;
        this.userFavoriteRepo = userFavoriteRepo;
    }

    public User findByIdOrUsername(String id){
        return userRepo.findById(id).or(() -> userRepo.findByUsername(id)).orElse(null);
    }

    public User save(User user){
        return userRepo.save(user);
    }

    public List<UserFavorite> getFavorites(String userId){
        return userFavoriteRepo.getFavoritesByUserId(userId);
    }

    public UserFavorite favorite(UserFavoriteRequest favoriteRequest){
        UserFavorite userFavorite = UserFavorite.builder()
            .favoriteId(favoriteRequest.favoriteId)
            .userId(favoriteRequest.userId)
            .favoriteType(favoriteRequest.favoriteType)
            .build();
        return userFavoriteRepo.save(userFavorite);
    }

    public void unfavorite(UserFavoriteRequest favoriteRequest){
        Optional<UserFavorite> userFavorite = userFavoriteRepo.findByFavoriteIdAndUserId(favoriteRequest.favoriteId, favoriteRequest.userId);
        userFavorite.ifPresent(userFavoriteRepo::delete);
    }

    public UserFavorite deleteFavorite(String userId, String favoriteId){
        return userFavoriteRepo.deleteByUserIdAndFavoriteId(userId, favoriteId);
    }
}
