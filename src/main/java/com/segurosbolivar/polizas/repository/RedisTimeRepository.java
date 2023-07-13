package com.segurosbolivar.polizas.repository;

import com.segurosbolivar.polizas.domain.dto.model.RedisTimeEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface RedisTimeRepository extends MongoRepository<RedisTimeEntity, Integer> {
    Optional<RedisTimeEntity> findByKeyName(String key);
}
