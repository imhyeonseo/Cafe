package com.example.cafe.api;

import com.example.cafe.Entity.Customer;
import com.example.cafe.Entity.Menu;
import com.example.cafe.Service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CustomerApiContoller {
    @Autowired
    private CustomerService customerService;

    @GetMapping("/api/Void_Cafe/user/{id}")
    public Customer show(@PathVariable Long id) { return customerService.show(id); }
}
