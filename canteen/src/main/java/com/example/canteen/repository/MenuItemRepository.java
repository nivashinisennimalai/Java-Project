package com.example.canteen.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.canteen.model.MenuItem;

public interface MenuItemRepository extends JpaRepository<MenuItem, Long> {
}
