package com.example.demo.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.GenericJacksonJsonRedisSerializer;
import org.springframework.data.redis.serializer.StringRedisSerializer;

@Configuration
public class RedisConfig {

    @Bean
    public RedisTemplate<String, Object> redisTemplate(
            RedisConnectionFactory connectionFactory) {

        RedisTemplate<String, Object> template = new RedisTemplate<>();

        template.setConnectionFactory(connectionFactory);

        // Key serializer
        template.setKeySerializer(
                new StringRedisSerializer()
        );

        // Value serializer - Jackson 3
        template.setValueSerializer(
                GenericJacksonJsonRedisSerializer.builder().build()
        );

        // Hash key serializer
        template.setHashKeySerializer(
                new StringRedisSerializer()
        );

        // Hash value serializer - Jackson 3
        template.setHashValueSerializer(
                GenericJacksonJsonRedisSerializer.builder().build()
        );

        template.afterPropertiesSet();

        return template;
    }
}