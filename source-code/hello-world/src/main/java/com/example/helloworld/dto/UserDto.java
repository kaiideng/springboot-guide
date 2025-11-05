package com.example.helloworld.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class UserDto {
    Long id;
    String name;
    String email;
}
