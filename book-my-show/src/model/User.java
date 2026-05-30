package model;

import enums.UserRole;
import lombok.Getter;

@Getter
public class User {
    private final String userId;
    private final UserRole role;

    public User(String userId, UserRole role){
        this.userId = userId;
        this.role = role;
    }

}
