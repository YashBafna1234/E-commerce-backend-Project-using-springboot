package com.SpringBoot_Mini_Project.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.SpringBoot_Mini_Project.model.Order;
@Repository
public interface OrderRepo extends JpaRepository<Order, Long>{
//	Optional<Order> findByOrder_Id(String orderId);

}
