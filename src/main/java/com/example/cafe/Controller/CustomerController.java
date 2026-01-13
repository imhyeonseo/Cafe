package com.example.cafe.Controller;

import com.example.cafe.Repository.CustomerRepository;
import com.example.cafe.Service.CustomerService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
@Slf4j
public class CustomerController {
    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private CustomerService customerService;

    @GetMapping("/Void_Cafe/user/{id}")
    public String show(@PathVariable Long id, Model model) {
//        log.info(String.valueOf(id));
//        Menu menuEntity = menuRepository.findById(id).orElse(null);
//        log.info(String.valueOf(menuEntity));
        model.addAttribute("customer", customerService.show(id));
        return "Customer/show";
    }
}
