package com.example.cafe;

import com.example.cafe.Test.Test;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class CafeApplication {

	public static void main(String[] args) {
//		ApplicationContext context =
		SpringApplication.run(CafeApplication.class, args);
//
//		Test test = context.getBean(Test.class);
//		test.printMenus();
//		test.printCustomer();
//		test.printOrders();
//		test.printOrderDetail();
//		test.printPointHistory();
	}
}