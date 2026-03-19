package com.best.projectB.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Component
public class JwtUtil {
    private String secretKey = "mySecretKey"; // 请使用更安全的密钥管理方式，如环境变量或密钥管理服务
    private long expirationTime = 86400000; // 1天过期时间，单位是毫秒

    // 从token中获取用户名信息
    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    // 从token中提取声明
    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    public String validateToken(String token){
        String username = extractUsername(token);
        if(username != null){
            return username;
        }
        throw new RuntimeException("token 不合法！");
    }

    public Map<String,String> getInfo(String token) {
       Claims claims =  extractAllClaims(token);
       String sub = claims.getSubject();
       Map<String,String> map = new HashMap<>();
       map.put("sub",sub);
       map.put("userId", String.valueOf(claims.get("userId")));
       map.put("userName", String.valueOf(claims.get("userName")));
       return map;
    }

    // 获取token中的所有声明
    private Claims extractAllClaims(String token) {
        return Jwts.parser().setSigningKey(secretKey).parseClaimsJws(token).getBody();
    }

    // 生成token的方法
    public String generateToken(String username) {
        Map<String, Object> claims = new HashMap<>();
        return createToken(claims, username);
    }
    public String generateToken(String username, String userId) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("userId",userId);
        claims.put("userName", username);
        return createToken(claims, username);
    }

    public String generateToken(String username, String userId, String role) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("userId",userId);
        claims.put("userName", username);
        claims.put("role", role);
        return createToken(claims, username);
    }


    // 根据用户信息生成token的方法
    private String createToken(Map<String, Object> claims, String subject) {
        return Jwts.builder()
                .addClaims(claims)
//                   .setClaims(claims)
                   .setSubject(subject)
                   .setIssuedAt(new Date(System.currentTimeMillis()))
                   .setExpiration(new Date(System.currentTimeMillis() + expirationTime)) // 设置过期时间
                   .signWith(SignatureAlgorithm.HS256, secretKey) // 使用HS256算法签名，并指定密钥
                   .compact();
    }

    // 验证token是否过期的方法
    public boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    // 从token中获取过期时间的方法
    private Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }
}
