package com.example.ecommerce.auth;

import com.example.ecommerce.user.*;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController @RequestMapping("/api/auth")
public class AuthController {
 private final UserRepository users; private final PasswordEncoder encoder; private final AuthenticationManager authManager; private final JwtService jwt;
 public AuthController(UserRepository users,PasswordEncoder encoder,AuthenticationManager authManager,JwtService jwt){this.users=users;this.encoder=encoder;this.authManager=authManager;this.jwt=jwt;}
 @PostMapping("/register") @ResponseStatus(HttpStatus.CREATED) public AuthResponse register(@Valid @RequestBody RegisterRequest request){String email=request.email().trim().toLowerCase();if(users.existsByEmail(email))throw new ResponseStatusException(HttpStatus.CONFLICT,"Email already registered");User user=users.save(new User(email,encoder.encode(request.password()),request.fullName().trim(),Role.CUSTOMER));return response(user);}
 @PostMapping("/login") public AuthResponse login(@Valid @RequestBody LoginRequest request){authManager.authenticate(new UsernamePasswordAuthenticationToken(request.email().trim().toLowerCase(),request.password()));return response(users.findByEmail(request.email().trim().toLowerCase()).orElseThrow());}
 private AuthResponse response(User user){return new AuthResponse(jwt.generate(user),"Bearer",jwt.expirationSeconds(),user.getEmail(),user.getRole().name());}
}
