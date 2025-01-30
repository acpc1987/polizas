package com.segurosbolivar.config.redis;

import com.segurosbolivar.polizas.domain.dto.model.RedisTimeEntity;
import com.segurosbolivar.polizas.repository.RedisTimeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.springframework.cache.CacheManager;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.connection.RedisStandaloneConfiguration;
import org.springframework.data.redis.connection.jedis.JedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.StringRedisSerializer;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.times;

class RedisConfigTest {
    @Mock
    private RedisTimeRepository redisTimeRepository;

    @Mock
    private RedisConnectionFactory redisConnectionFactory;

    @InjectMocks
    private RedisConfig redisConfig;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        redisTimeRepository = Mockito.mock(RedisTimeRepository.class);
        redisConfig = Mockito.spy(new RedisConfig(redisTimeRepository));
        ReflectionTestUtils.setField(redisConfig, "redisHostName", "redisHostName");
        ReflectionTestUtils.setField(redisConfig, "redisPrefix", "redisPrefix");
        ReflectionTestUtils.setField(redisConfig, "redisPort", "1856");
    }

    @Test
    void testCacheManager() {
        CacheManager cacheManager = redisConfig.cacheManager(redisConnectionFactory);

        assertNotNull(cacheManager);
    }

    @Test
    void testCacheManagerPolizas_DefaultExpiration() {
        when(redisTimeRepository.findByKeyName("getCachePolizas")).thenReturn(Optional.empty());

        CacheManager cacheManager = redisConfig.cacheManagerPolizas(redisConnectionFactory);

        assertNotNull(cacheManager);

        verify(redisTimeRepository, times(2)).findByKeyName("getCachePolizas");
    }

    @Test
    void testCacheManagerPolizas_CustomExpiration() {
        RedisTimeEntity entity = new RedisTimeEntity();
        entity.setKeyName("getCachePolizas");
        when(redisTimeRepository.findByKeyName("getCachePolizas")).thenReturn(Optional.of(entity));

        CacheManager cacheManager = redisConfig.cacheManagerPolizas(redisConnectionFactory);

        assertNotNull(cacheManager);

        verify(redisTimeRepository, times(2)).findByKeyName("getCachePolizas");
    }
    @Test
    void testCacheManagerPolizasFUTURE_DefaultExpiration() {
        when(redisTimeRepository.findByKeyName("getCachePolizasFuture")).thenReturn(Optional.empty());

        CacheManager cacheManager = redisConfig.cacheManagerPolizasFuture(redisConnectionFactory);

        assertNotNull(cacheManager);

        verify(redisTimeRepository, times(2)).findByKeyName("getCachePolizasFuture");
    }

    @Test
    void testCacheManagerPolizasFUTURE_CustomExpiration() {
        RedisTimeEntity entity = new RedisTimeEntity();
        entity.setKeyName("getCachePolizasFuture");
        when(redisTimeRepository.findByKeyName("getCachePolizasFuture")).thenReturn(Optional.of(entity));

        CacheManager cacheManager = redisConfig.cacheManagerPolizasFuture(redisConnectionFactory);

        assertNotNull(cacheManager);

        verify(redisTimeRepository, times(2)).findByKeyName("getCachePolizasFuture");
    }
    @Test
    void testCacheManagerPolizasPDF_DefaultExpiration() {
        when(redisTimeRepository.findByKeyName("getCachePolizasPDF")).thenReturn(Optional.empty());

        CacheManager cacheManager = redisConfig.cacheManagerPolizasPDF(redisConnectionFactory);

        assertNotNull(cacheManager);

        verify(redisTimeRepository, times(2)).findByKeyName("getCachePolizasPDF");
    }

    @Test
    void testCacheManagerPolizasPDF_CustomExpiration() {
        RedisTimeEntity entity = new RedisTimeEntity();
        entity.setKeyName("getCachePolizasPDF");
        when(redisTimeRepository.findByKeyName("getCachePolizasPDF")).thenReturn(Optional.of(entity));

        CacheManager cacheManager = redisConfig.cacheManagerPolizasPDF(redisConnectionFactory);

        assertNotNull(cacheManager);

        verify(redisTimeRepository, times(2)).findByKeyName("getCachePolizasPDF");
    }

    @Test
    void testConnectionFactory() {
        RedisTimeRepository redisTimeRepository = Mockito.mock(RedisTimeRepository.class);

        RedisConfig redisConfig = Mockito.spy(new RedisConfig(redisTimeRepository));

        ReflectionTestUtils.setField(redisConfig, "redisHostName", "localhost");
        ReflectionTestUtils.setField(redisConfig, "redisPort", "6379");

        JedisConnectionFactory jedisConnectionFactory = redisConfig.connectionFactory();

        assertNotNull(jedisConnectionFactory);

        RedisStandaloneConfiguration configuration = jedisConnectionFactory.getStandaloneConfiguration();
        assertNotNull(configuration);
        assertEquals("localhost", configuration.getHostName());
        assertEquals(6379, configuration.getPort());
    }

    @Test
    void testRedisTemplate() {
        RedisTimeRepository redisTimeRepository = Mockito.mock(RedisTimeRepository.class);

        RedisConfig redisConfig = Mockito.spy(new RedisConfig(redisTimeRepository));

        JedisConnectionFactory connectionFactory = mock(JedisConnectionFactory.class);
        doReturn(connectionFactory).when(redisConfig).connectionFactory();

        RedisTemplate<String, Object> redisTemplate = redisConfig.redisTemplate();

        assertNotNull(redisTemplate);

        verify(redisConfig, times(1)).connectionFactory();

        assertTrue(redisTemplate.getDefaultSerializer() instanceof StringRedisSerializer);
    }
}