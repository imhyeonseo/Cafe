package com.example.cafe.Service;

import com.example.cafe.Entity.Customer;
import com.example.cafe.Repository.CustomerRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
@NoArgsConstructor
public class CustomerService {
    @Autowired
    private CustomerRepository customerRepository;


    public Customer show(Long id) {
        return customerRepository.findById(id).orElse(null);
    }
}
