package com.spm.reelTime.controller;

import com.spm.reelTime.exceptions.InvalidLogin;
import com.spm.reelTime.model.User;
import com.spm.reelTime.model.UserFavorite;
import com.spm.reelTime.model.request.LoginRequest;
import com.spm.reelTime.model.request.UserFavoriteRequest;
import com.spm.reelTime.model.response.LoginResponse;
import com.spm.reelTime.service.LoginService;
import com.spm.reelTime.service.UserService;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UserController {
    private UserService userService;
    private LoginService loginService;

    public UserController(UserService userService, LoginService loginService) {
        this.userService = userService;
        this.loginService = loginService;
    }

    @GetMapping("/user/{id}")
    public ResponseEntity<User> findById(@PathVariable String id){
        User foundUser = userService.findByIdOrUsername(id);

        return foundUser != null
                ? ResponseEntity.ok(userService.findByIdOrUsername(id))
                : ResponseEntity.notFound().build();
    }

    @PostMapping("/user")
    public ResponseEntity<User> save(@RequestBody User user){
        try{
           User savedUser = userService.save(user);
           return ResponseEntity.ok(savedUser);
        }
        catch(DataIntegrityViolationException e){
            return ResponseEntity.badRequest().build();
        }
        catch(Exception e){
            return ResponseEntity.internalServerError().build();
        }
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest){
        try{
            return ResponseEntity.ok(loginService.login(loginRequest.getUsername(), loginRequest.getPassword()));
        }
        catch(InvalidLogin e){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        catch(Exception e){
            return ResponseEntity.internalServerError().build();
        }
    }

    @GetMapping("/user/{id}/favorite")
    public ResponseEntity<List<UserFavorite>> getFavorites(@PathVariable String id){
        String userId = userService.findByIdOrUsername(id).getId();
        return ResponseEntity.ok(userService.getFavorites(userId));
    }

    @PostMapping("/user/favorite")
    public ResponseEntity<UserFavorite> favorite(@RequestBody UserFavoriteRequest favoriteRequest){
        return  ResponseEntity.ok(userService.favorite(favoriteRequest));
    }

    @DeleteMapping("/user/favorite")
    public ResponseEntity<String> unfavorite(@RequestBody UserFavoriteRequest favoriteRequest){
        userService.unfavorite(favoriteRequest);
        return  ResponseEntity.ok("Successfully deleted");
    }

    @DeleteMapping("/user/{id}/favorite/{favoriteId}")
    public ResponseEntity<UserFavorite> deleteFavorite(@PathVariable String id, @PathVariable String favoriteId){
        return ResponseEntity.ok(userService.deleteFavorite(id,favoriteId));
    }
}
