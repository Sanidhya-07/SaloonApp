package com.zosh.repository;

import com.zosh.DTO.UserDto;
import com.zosh.model.ServiceOffering;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface ServiceOfferingRepository extends JpaRepository<ServiceOffering, Long> {

    List<ServiceOffering> findBySaloonId(Long Saloond);
}
