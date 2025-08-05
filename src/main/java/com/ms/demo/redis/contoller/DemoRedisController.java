package com.ms.demo.redis.contoller;

import com.ms.demo.redis.service.DemoRedisService;
import java.time.Duration;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class DemoRedisController {

  @Autowired
  DemoRedisService demoRedisService;

  @GetMapping("/ping")
  public ResponseEntity<String> ping() {
    return demoRedisService.connectionCheck();
  }

  @PostMapping("/set")
  public ResponseEntity<String> setValue(@RequestParam String key, @RequestParam String value) {
    return demoRedisService.addCache(key, value);
  }

  @GetMapping("/get/{key}")
  public ResponseEntity<Object> getValue(@PathVariable String key) {
    return demoRedisService.getCache(key);
  }

}
