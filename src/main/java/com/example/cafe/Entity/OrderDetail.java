package com.example.cafe.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Table(name = "`Order_detail`")
public class OrderDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Order_Detail_id")
    private Long orderDetailId;

    @ManyToOne
    @JoinColumn(name = "Order_id")
    private Orders order;

    @ManyToOne
    @JoinColumn(name = "Menu_id")
    private Menu menu;

    @Column(name = "quantity")
    private int quantity;

    @Column(name = "price")
    private int price;


}
