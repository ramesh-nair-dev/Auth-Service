package com.example.authservice.models;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class User extends BaseClass {
    private String name;
    private String email;
    private String password;
}
