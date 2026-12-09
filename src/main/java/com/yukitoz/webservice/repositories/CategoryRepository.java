package com.yukitoz.webservice.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.yukitoz.webservice.entities.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    
}
