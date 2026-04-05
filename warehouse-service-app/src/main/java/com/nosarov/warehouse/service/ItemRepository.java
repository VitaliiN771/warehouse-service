package com.nosarov.warehouse.service;

import com.nosarov.warehouse.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ItemRepository extends JpaRepository<Product, Long> {

    List<Product> findByName(String name);

}