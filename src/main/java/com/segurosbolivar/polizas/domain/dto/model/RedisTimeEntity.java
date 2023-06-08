package com.segurosbolivar.polizas.domain.dto.model;

import com.segurosbolivar.polizas.domain.dto.RedisTimeDTO;
import lombok.Data;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document("redis_cache_time")
public class RedisTimeEntity extends RedisTimeDTO {
    @Id
    ObjectId id;
}