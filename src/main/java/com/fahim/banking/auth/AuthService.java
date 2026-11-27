package com.fahim.banking.auth;
import com.fahim.banking.user.*; import org.springframework.security.authentication.*; import org.springframework.security.crypto.password.PasswordEncoder; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional;
@Service public class AuthService {
private final UserRepository users;private final PasswordEncoder encoder;private final AuthenticationManager manager;private final JwtService jwt;
public AuthService(UserRepository u,PasswordEncoder e,AuthenticationManager m,JwtService j){users=u;encoder=e;manager=m;jwt=j;}
@Transactional public AuthDtos.AuthResponse register(AuthDtos.RegisterRequest r){String email=r.email().toLowerCase();if(users.existsByEmail(email))throw new IllegalArgumentException("Email already registered");var u=users.save(new AppUser(r.fullName(),email,encoder.encode(r.password()),Role.CUSTOMER));return token(u);}
public AuthDtos.AuthResponse login(AuthDtos.LoginRequest r){String email=r.email().toLowerCase();manager.authenticate(new UsernamePasswordAuthenticationToken(email,r.password()));return token(users.findByEmail(email).orElseThrow());}
private AuthDtos.AuthResponse token(AppUser u){return new AuthDtos.AuthResponse(jwt.generate(u.getEmail(),u.getRole().name()),"Bearer",jwt.expiry()/1000);}
}