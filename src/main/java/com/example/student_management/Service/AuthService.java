package com.example.student_management.Service;
//this handles user related login operations ex: user accverification,authentication manager...
import com.example.student_management.User;
import com.example.student_management.dto.LoginRequest;
import com.example.student_management.dto.AuthResponse;
import com.example.student_management.User;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.stereotype.Service;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.AuthenticationException;

import java.time.Instant;

@Service
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtEncoder jwtEncoder;
    private final CustomUserDetailsService userDetailsService;
    @Value("${app.jwt.expiration}")
    private long expiration;

    public AuthService(
            AuthenticationManager authenticationManager,
            JwtEncoder jwtEncoder,
            CustomUserDetailsService userDetailsService) {

        this.authenticationManager = authenticationManager;
        this.jwtEncoder = jwtEncoder;
        this.userDetailsService = userDetailsService;
    }

    public AuthResponse login(LoginRequest request) {
        Authentication authentication;
        try{
            authentication =
                    authenticationManager.authenticate(
                            new UsernamePasswordAuthenticationToken(
                                    request.getEmail(),
                                    request.getPassword()
                            )
                    );

        }catch(AuthenticationException ex){
            throw new BadCredentialsException("Invalid email or password");

        }



        var userDetails = userDetailsService.loadUserByUsername(
                authentication.getName()
        );

        String email = userDetails.getUsername();

        User user = userDetailsService.getUserByEmail(email);

        Instant now = Instant.now();
        Instant expiry = now.plusMillis(expiration);
//creation of jwt claims
        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer("campusconnect")
                .issuedAt(now)
                .expiresAt(expiry)
                .subject(user.getEmail())
                .claim("roles", user.getRole().name())
                .build();
//creates jwt signing header
        JwsHeader header = JwsHeader
                .with(MacAlgorithm.HS256)
                .build();
//encode and sign jwt
        String token = jwtEncoder.encode(
                JwtEncoderParameters.from(header, claims)
        ).getTokenValue();
//return authentication response
        return new AuthResponse(
                token,
                user.getEmail(),
                user.getRole().name()
        );
    }
}