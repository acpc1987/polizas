package com.segurosbolivar.polizas.repository;



import com.segurosbolivar.polizas.domain.dto.model.BcProductEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BcProductRepository extends MongoRepository<BcProductEntity, Integer>
{
    @Override
    List<BcProductEntity> findAll();
}
