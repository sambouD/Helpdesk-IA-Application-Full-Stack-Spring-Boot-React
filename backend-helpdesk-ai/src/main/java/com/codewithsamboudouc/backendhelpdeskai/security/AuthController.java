package com.codewithsamboudouc.backendhelpdeskai.security;

import com.codewithsamboudouc.backendhelpdeskai.dto.AuthResponseDTO;
import com.codewithsamboudouc.backendhelpdeskai.dto.LoginRequestDTO;
import com.codewithsamboudouc.backendhelpdeskai.dto.RegisterRequestDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;


    @PostMapping("/register")
    public ResponseEntity<AuthResponseDTO> register (@RequestBody RegisterRequestDTO requestDTO){
        AuthResponseDTO responseDTO = authService.register(requestDTO);
        return ResponseEntity.ok(responseDTO);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login (@RequestBody LoginRequestDTO loginRequestDTO){
        System.out.println("LOGIN ENDPOINT CALLED");
        AuthResponseDTO responseDTO = authService.login(loginRequestDTO);
        return ResponseEntity.ok(responseDTO);
    }
}
