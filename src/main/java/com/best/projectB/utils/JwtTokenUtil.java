package com.best.projectB.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

public class JwtTokenUtil {

    public final static String secretKey = "mySecretKey";

    public static String validateToken(String token) {

        String username = null;
        try {
           username =  extractUsername(token);
        } catch (Exception ex) {
            throw new RuntimeException("token 无效！");
        }
        if (username != null) {
            return username;
        }
        throw new RuntimeException("token 不合法！");
    }
    public static String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }
    public static  <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    private static Claims extractAllClaims(String token) {
        return Jwts.parser().setSigningKey(secretKey).parseClaimsJws(token).getBody();
    }

    public static Map<String,String> getInfo(String token) {
        Claims claims =  extractAllClaims(token);
        String sub = claims.getSubject();
        Map<String,String> map = new HashMap<>();
        map.put("sub",sub);
        map.put("userId", String.valueOf(claims.get("userId")));
        map.put("userName", String.valueOf(claims.get("userName")));
        map.put("userRole",(String)claims.get("role"));
        return map;
    }

}
