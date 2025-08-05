package com.ms.demo.redis.service;

import java.time.Duration;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class DemoRedisService {

  @Autowired
  private RedisTemplate<String, Object> redisTemplate;

  public ResponseEntity<String> connectionCheck() {
    try {
      assert redisTemplate.getConnectionFactory() != null;
      redisTemplate.getConnectionFactory().getConnection().ping();
      return ResponseEntity.ok("Redis connection successful!");
    } catch (Exception e) {
      return ResponseEntity.status(500).body("Redis connection failed: " + e.getMessage());
    }
  }

  public ResponseEntity<String> addCache(String key,String value) {
    long ttlSeconds = 20;
    redisTemplate.opsForValue().set(key, value, Duration.ofSeconds(ttlSeconds));
    return ResponseEntity.ok("Value set with TTL of " + ttlSeconds + " seconds");
  }

  public ResponseEntity<Object> getCache(String key) {
    Object value = redisTemplate.opsForValue().get(key);
    return ResponseEntity.ok(value != null ? value : "Key not found");
  }


}
