package com.segurosbolivar.polizas.dao;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;


@Repository("ExampleRepository")
public interface ExampleRepository extends CrudRepository<Object,Integer>{
    
}
