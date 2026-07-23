package com.codewithsamboudouc.backendhelpdeskai.security;


import com.codewithsamboudouc.backendhelpdeskai.dto.AuthResponseDTO;
import com.codewithsamboudouc.backendhelpdeskai.dto.LoginRequestDTO;
import com.codewithsamboudouc.backendhelpdeskai.dto.RegisterRequestDTO;
import com.codewithsamboudouc.backendhelpdeskai.entity.Role;
import com.codewithsamboudouc.backendhelpdeskai.entity.UserEntity;
import com.codewithsamboudouc.backendhelpdeskai.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthResponseDTO register (RegisterRequestDTO requestDTO) {

        if(userRepository.existsByEmail(requestDTO.getEmail())) {
            throw new RuntimeException("Email already exists");
        }


        UserEntity user = UserEntity.builder()
                        .firstName(requestDTO.getFirstName())
                        .lastName(requestDTO.getLastName())
                        .email(requestDTO.getEmail())
                        .password(passwordEncoder.encode(requestDTO.getPassword()))
                        .role(Role.USER)
                        .enabled(true)
                        .build();
        UserEntity userSave = userRepository.save(user);

        String token = jwtService.generateToken(userSave);

        return AuthResponseDTO.builder()
                .token(token)
                .email(userSave.getEmail())
                .role(userSave.getRole())
                .build();
    }



    public AuthResponseDTO login(LoginRequestDTO requestDTO){
        authenticationManager.authenticate(
          new UsernamePasswordAuthenticationToken(
                  requestDTO.getEmail(),
                  requestDTO.getPassword()
          )
        );

        UserEntity user = userRepository.findByEmail(requestDTO.getEmail())
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

        String token = jwtService.generateToken(user);

        return AuthResponseDTO.builder()
                .token(token)
                .email(user.getEmail())
                .role(user.getRole())
                .build();
    }


}
