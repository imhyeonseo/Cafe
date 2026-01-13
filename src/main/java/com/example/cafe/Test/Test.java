package com.example.cafe.Test;

import com.example.cafe.Entity.*;
import com.example.cafe.Repository.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.jspecify.annotations.NullMarked;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor(force = true)
@Component
@NullMarked
public class Test {
    @Autowired
    private final MenuRepository menuRepository;

    @Autowired
    private final CustomerRepository customerRepository;

    @Autowired
    private final OrdersRepository ordersRepository;

    @Autowired
    private final OrderDetailRepository orderDetailRepository;

    @Autowired
    private final PointHistoryRepository pointHistoryRepository;

    public void printMenus() {
        List<Menu> menus = menuRepository.findAll();
        menus.forEach(m ->
                System.out.println(
                        m.getMenuId() + " | " +
                                m.getMenuName() + " | " +
                                m.getPrice() + " | " +
                                m.getMenuExplain()
                )
        );
    }

    public void printCustomer() {
        List<Customer> customers = customerRepository.findAll();
        customers.forEach(m ->
                System.out.println(
                        m.getCusId() + " | " +
                                m.getUsername() + " | " +
                                m.getPhone() + " | " +
                                m.getEmail() + " | " +
                                m.getCreatedAt()
                )
        );
    }

    public void printOrders() {
        List<Orders> orders = ordersRepository.findAll();
        orders.forEach(m ->
                System.out.println(
                        m.getOrderId() + " | " +
                                m.getCustomer() + " | " +
                                m.getStatus() + " | " +
                                m.getTotalPrice() + " | " +
                                m.getOrderedAt()
                )
        );
    }

    public void printOrderDetail() {
        List<OrderDetail> orderDetail = orderDetailRepository.findAll();
        orderDetail.forEach(m ->
                System.out.println(
                        m.getOrderDetailId() + " | " +
                                m.getOrder() + " | " +
                                m.getMenu() + " | " +
                                m.getQuantity() + " | " +
                                m.getPrice()
                )
        );
    }

    public void printPointHistory() {
        List<PointHistory> orderDetail = pointHistoryRepository.findAll();
        orderDetail.forEach(m ->
                System.out.println(
                        m.getPointHistoryId() + " | " +
                                m.getCustomer() + " | " +
                                m.getOrder() + " | " +
                                m.getAmount() + " | " +
                                m.getType() + " | " +
                                m.getUpdatedAt()
                )
        );
    }
}