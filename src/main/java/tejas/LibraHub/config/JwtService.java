package tejas.LibraHub.config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

public class JwtService {

    @Value("${jwt.secret}")
    static String secret="IMTEJASp@tilFromPUNEADDINGJWTHAVINGEXP20ASsoftdeveloper";

    static SecretKey key = Keys.hmacShaKeyFor(secret.getBytes());

    public static String generateToken(Authentication auth){
        String jwt = Jwts.builder()
                .setIssuedAt(new Date())
                .setExpiration(new Date(new Date().getTime()+86400000))
                .claim("email",auth.getName())
                .signWith(key)
                .compact();
        return jwt;
    }

    public static String getEmailFromToken(String jwt){
        Claims claims = Jwts.parserBuilder().setSigningKey(key)
                .build().parseClaimsJws(jwt).getBody();

        String email  =  String.valueOf(claims.get("email"));
        return email;
    }


}
