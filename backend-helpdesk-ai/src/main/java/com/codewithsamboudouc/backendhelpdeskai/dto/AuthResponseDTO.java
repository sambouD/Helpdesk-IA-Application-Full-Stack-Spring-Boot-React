package com.codewithsamboudouc.backendhelpdeskai.dto;

import com.codewithsamboudouc.backendhelpdeskai.entity.Role;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthResponseDTO {
    private String token;
    private String email;
    private Role role;
}
