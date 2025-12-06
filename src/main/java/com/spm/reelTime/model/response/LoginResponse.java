package com.spm.reelTime.model.response;

import com.spm.reelTime.model.User;
import lombok.Data;

@Data
public class LoginResponse {
    private String token;
    private User user;
}
