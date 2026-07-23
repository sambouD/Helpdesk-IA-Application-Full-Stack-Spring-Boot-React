package com.codewithsamboudouc.backendhelpdeskai.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequestDTO {
    String firstName;
    String lastName;
    String email;
    String password;


}
