package com.plantrip.api.config;

import com.github.benmanes.caffeine.cache.Caffeine;
import org.springframework.boot.cache.autoconfigure.CacheManagerCustomizer;
import org.springframework.cache.caffeine.CaffeineCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;

@Configuration
public class CacheConfig {
    @Bean
    public CacheManagerCustomizer<CaffeineCacheManager> weatherCacheCustomizer() {
        return cacheManager -> cacheManager.registerCustomCache("weather", Caffeine.newBuilder().expireAfterWrite(Duration.ofHours(1)).maximumSize(1000).build());
    }
}
