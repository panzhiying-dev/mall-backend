package com.zhyp.mall.common.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
public class JwtTokenProvider {

    public final String AccessTokenType = "ACCESS_TOKEN";
    public final String RefreshTokenType = "REFRESH_TOKEN";
    private final SecretKey secretKey;
    private final Long accessTokenExpiration;
    private final Long refreshTokenExpiration;

    public JwtTokenProvider(@Value("${jwt.secret}") String secret, @Value("${jwt.accessTokenExpiration}") long accessTokenExpiration, @Value("${jwt.refreshTokenExpiration}") long refreshTokenExpiration) {
        this.secretKey = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        this.accessTokenExpiration = accessTokenExpiration;
        this.refreshTokenExpiration = refreshTokenExpiration;
    }

    /**
     * 生成 JWT
     */
    private String generateToken(Long userId, Long expiration, String type) {
        Date now = new Date();
        Date expireAt = new Date(now.getTime() + expiration);

        return Jwts.builder().subject(String.valueOf(userId)).issuedAt(now).expiration(expireAt).claim("type", type).signWith(secretKey).compact();
    }

    /**
     * 生成refresh
     */
    public String generateRefreshToken(Long userId) {
        return generateToken(userId, refreshTokenExpiration, RefreshTokenType);
    }

    public boolean isRefreshToken(String token) {
        return getTokenType(token).equals(RefreshTokenType);
    }

    public String getTokenType(String token) {
        try {
            Claims claims = Jwts.parser().verifyWith(secretKey).build().parseSignedClaims(token).getPayload();
            return claims.get("type", String.class);
        } catch (Exception e) {
            return "UNKNOWN";
        }
    }

    public boolean isAccessToken(String token) {
        return getTokenType(token).equals(AccessTokenType);
    }

    public String generateAccessToken(Long userId) {
        return generateToken(userId, accessTokenExpiration, AccessTokenType);
    }

    /**
     * 解析 JWT，获取用户 ID
     */
    public Long getUserId(String token) {

        Claims claims = Jwts.parser().verifyWith(secretKey).build().parseSignedClaims(token).getPayload();

        return Long.valueOf(claims.getSubject());
    }

    /**
     * 验证 JWT
     */
    public boolean validateToken(String token) {
        try {
            Jwts.parser().verifyWith(secretKey).build().parseSignedClaims(token);

            return true;
        } catch (Exception e) {
            return false;
        }
    }
}