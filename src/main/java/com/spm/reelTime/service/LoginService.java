package com.spm.reelTime.service;

import com.spm.reelTime.exceptions.InvalidLogin;
import com.spm.reelTime.model.User;
import com.spm.reelTime.model.response.LoginResponse;
import com.spm.reelTime.repo.UserRepo;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.UUID;

@Service
public class LoginService {
    private UserRepo userRepo;

    public LoginService(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    public LoginResponse login(String username, String password){
        User user = userRepo.findByUsername(username).orElseThrow();
        if(user.getPassword().equals(password)){
            String token = createToken(user);
            LoginResponse loginResponse = new LoginResponse();
            loginResponse.setToken(token);
            loginResponse.setUser(user);

            return loginResponse;
        }
        else {
            throw new InvalidLogin(username);
        }
    }

    private String createToken(User user){
        String raw = user.getUsername() + ":" + UUID.randomUUID();
        return Base64.getUrlEncoder().withoutPadding()
                .encodeToString(raw.getBytes(StandardCharsets.UTF_8));
    }
}
