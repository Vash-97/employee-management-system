
package com.example.ems.util;

import com.example.ems.config.JwtProperties;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Encoders;
import io.jsonwebtoken.security.Keys;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import javax.crypto.SecretKey;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

public class JwtUtilTest {

    private JwtUtil jwtUtil;
    private JwtProperties jwtProperties;

    private String secret;

    @BeforeEach
    void setUp() {
        // 生成一个测试专用的随机密钥
        SecretKey key = Keys.secretKeyFor(
                io.jsonwebtoken.SignatureAlgorithm.HS256
        );
        secret = Encoders.BASE64.encode(key.getEncoded());

        jwtProperties = new JwtProperties();
        jwtProperties.setSecret(secret);
        jwtProperties.setExpiration(1000);

        jwtUtil = new JwtUtil(jwtProperties);
    }

    @Test
    void generateToken_shouldReturnValidToken() {
        String token = jwtUtil.generateToken(2L, "admin", "ADMIN");

        assertNotNull(token);
        assertFalse(token.isBlank());
    }

    @Test
    void parseToken_shouldReturnCorrectClaims() {
        String token = jwtUtil.generateToken(2L, "admin", "ADMIN");

        Claims claims = jwtUtil.parseToken(token);

        assertEquals("2", claims.getSubject());
        assertEquals("admin", claims.get("username", String.class));
        assertEquals("ADMIN", claims.get("role", String.class));
    }

    @Test
    void parseToken_shouldFail_whenTokenExpired() throws InterruptedException {
        String token = jwtUtil.generateToken(2L, "admin", "ADMIN");

        Thread.sleep(1500);

        assertThrows(
                Exception.class,
                () -> jwtUtil.parseToken(token)
        );
    }

    @Test
    void parseToken_shouldFail_whenSignatureInvalid() {
        // 使用另一把密钥生成 Token
        SecretKey anotherKey = Keys.secretKeyFor(
                io.jsonwebtoken.SignatureAlgorithm.HS256
        );

        String invalidToken = Jwts.builder()
                .subject("2")
                .claim("username", "admin")
                .claim("role", "ADMIN")
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + 60000))
                .signWith(anotherKey)
                .compact();

        // 使用原来的密钥解析，应该验证失败
        assertThrows(
                Exception.class,
                () -> jwtUtil.parseToken(invalidToken)
        );
    }
}
