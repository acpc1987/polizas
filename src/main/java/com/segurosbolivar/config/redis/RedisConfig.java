package com.segurosbolivar.config.redis;

import com.segurosbolivar.polizas.domain.dto.model.RedisTimeEntity;
import com.segurosbolivar.polizas.repository.RedisTimeRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.cache.RedisCacheManager;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.connection.RedisStandaloneConfiguration;
import org.springframework.data.redis.connection.jedis.JedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.repository.configuration.EnableRedisRepositories;
import org.springframework.data.redis.serializer.StringRedisSerializer;

import java.time.Duration;
import java.util.Optional;

@Configuration
@EnableRedisRepositories
@EnableCaching
public class RedisConfig {

    @Value("${amazon.aws.redis.conexion}")
    private String redisHostName;
    @Value("${amazon.aws.redis.prefix}")
    private String redisPrefix;
    @Value("${amazon.aws.redis.port}")
    private String redisPort;
    private RedisTimeRepository redisTimeRepository;
    public RedisConfig(RedisTimeRepository redisTimeRepository){
        this.redisTimeRepository = redisTimeRepository;
    }
    @Bean
    public JedisConnectionFactory connectionFactory(){

        System.out.print("ruta: " + redisHostName);
        RedisStandaloneConfiguration configuration = new RedisStandaloneConfiguration();
        configuration.setHostName(redisHostName);
        configuration.setPort(Integer.parseInt(redisPort));
        return new JedisConnectionFactory(configuration);
    }

    @Bean
    public RedisTemplate<String, Object> redisTemplate(){
        RedisTemplate<String, Object> redisTemplate = new RedisTemplate<>();
        redisTemplate.setConnectionFactory(connectionFactory());
        redisTemplate.setDefaultSerializer(new StringRedisSerializer());
        return redisTemplate;
    }

    @Primary
    @Bean(name = "cacheManager")
    public CacheManager cacheManager(RedisConnectionFactory redisConnectionFactory){
        return RedisCacheManager.builder(redisConnectionFactory).cacheDefaults(RedisCacheConfiguration.defaultCacheConfig().prefixCacheNameWith("hogar")).build();
    }

    @Bean(name = "getCachePolizas")
    public CacheManager cacheManagerPolizas(RedisConnectionFactory redisConnectionFactory){
        String keyName = "getCachePolizas";
        Optional<RedisTimeEntity> result = redisTimeRepository.findByKeyName(keyName);

        Duration expiration = getExpirationDuration(keyName);
        return RedisCacheManager.builder(redisConnectionFactory)
                .cacheDefaults(RedisCacheConfiguration.defaultCacheConfig()
                        .prefixCacheNameWith(redisPrefix)
                        .entryTtl(expiration))
                .build();
    }
    @Bean(name = "getCachePolizasFuture")
    public CacheManager cacheManagerPolizasFuture(RedisConnectionFactory redisConnectionFactory){
        String keyName = "getCachePolizasFuture";
        Optional<RedisTimeEntity> result = redisTimeRepository.findByKeyName(keyName);

        Duration expiration = getExpirationDuration(keyName);
        return RedisCacheManager.builder(redisConnectionFactory)
                .cacheDefaults(RedisCacheConfiguration.defaultCacheConfig()
                        .prefixCacheNameWith(redisPrefix)
                        .entryTtl(expiration))
                .build();
    }
    @Bean(name = "getCachePolizasPDF")
    public CacheManager cacheManagerPolizasPDF(RedisConnectionFactory redisConnectionFactory){
        String keyName = "getCachePolizasPDF";
        Optional<RedisTimeEntity> result = redisTimeRepository.findByKeyName(keyName);

        Duration expiration = getExpirationDuration(keyName);
        return RedisCacheManager.builder(redisConnectionFactory)
                .cacheDefaults(RedisCacheConfiguration.defaultCacheConfig()
                        .prefixCacheNameWith(redisPrefix)
                        .entryTtl(expiration))
                .build();
    }
    private Duration getExpirationDuration(String keyName) {
        Optional<RedisTimeEntity> result = redisTimeRepository.findByKeyName(keyName);
        if (result.isEmpty()) {
            return Duration.ofMinutes(720);
        } else {
            return Duration.ofMinutes(result.get().getTime());
        }
    }
}