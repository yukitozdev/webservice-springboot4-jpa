package com.yukitoz.webservice.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.yukitoz.webservice.entities.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {

    

}
