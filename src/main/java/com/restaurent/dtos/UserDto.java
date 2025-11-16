package com.restaurent.dtos;

import com.restaurent.enums.UserRole;
import lombok.Data;

@Data
public class UserDto {


    private Long id;

    private  String name;

    private String email;

    private String password;

    private UserRole userrole;
}
