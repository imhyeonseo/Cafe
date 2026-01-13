package com.example.cafe.Repository;

import com.example.cafe.Entity.Customer;
import com.example.cafe.Entity.Menu;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
