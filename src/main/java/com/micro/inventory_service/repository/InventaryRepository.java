package com.micro.inventory_service.repository;

import com.micro.inventory_service.model.Inventary;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InventaryRepository extends JpaRepository<Inventary,Long> {

}
