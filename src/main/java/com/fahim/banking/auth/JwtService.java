package com.fahim.banking.auth;
import io.jsonwebtoken.Jwts; import io.jsonwebtoken.security.Keys; import org.springframework.beans.factory.annotation.Value; import org.springframework.stereotype.Service; import javax.crypto.SecretKey; import java.util.*;
@Service public class JwtService {
private final SecretKey key; private final long expiry;
public JwtService(@Value("${app.jwt.secret}") String s,@Value("${app.jwt.expiration-ms}") long e){key=Keys.hmacShaKeyFor(Base64.getDecoder().decode(s));expiry=e;}
public String generate(String email,String role){long n=System.currentTimeMillis();return Jwts.builder().subject(email).claim("role",role).issuedAt(new Date(n)).expiration(new Date(n+expiry)).signWith(key).compact();}
public String subject(String token){return Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload().getSubject();} public long expiry(){return expiry;}
}