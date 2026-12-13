package com.example.demo.Controller;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/redis")
public class redisController {

    private final RedisTemplate<String, String> redisTemplate;

    public redisController(RedisTemplate<String, String> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    // PING
    @GetMapping("/ping")
    public String ping() {

        return redisTemplate
                .getConnectionFactory()
                .getConnection()
                .ping();
    }

    // SET DATA
    @PostMapping("/save")
    public String saveData(
            @RequestParam String key,
            @RequestParam String value) {

        redisTemplate.opsForValue().set(key, value);

        return "Data saved successfully";
    }

    // GET DATA
    @GetMapping("/get")
    public String getData(
            @RequestParam String key) {

        String value = redisTemplate
                .opsForValue()
                .get(key);

        return value;
    }

    // DELETE DATA
    @DeleteMapping("/delete")
    public String deleteData(
            @RequestParam String key) {

        Boolean deleted = redisTemplate.delete(key);

        if (Boolean.TRUE.equals(deleted)) {
            return "Data deleted successfully";
        }

        return "Key not found";
    }
}