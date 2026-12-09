package com.oyo.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.oyo.entity.OyoEntity;

@Repository
public interface OyoRepository extends CrudRepository<OyoEntity, Integer>
{

}
