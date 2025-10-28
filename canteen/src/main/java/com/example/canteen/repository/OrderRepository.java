package com.example.canteen.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.canteen.model.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
