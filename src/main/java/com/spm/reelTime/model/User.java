package com.spm.reelTime.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Data;
import org.hibernate.annotations.UuidGenerator;

import java.util.List;

@Entity(name = "app_user")
@Data
public class User {
    @Id
    @UuidGenerator
    private String id;
    private String username;
    private String password;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    @OneToMany(targetEntity = UserFavorite.class, mappedBy = "userId")
    private List<UserFavorite> favorites;
}
