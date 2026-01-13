package com.example.cafe.Entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@NoArgsConstructor
@Table(name = "`Menu`")
public class Menu {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Menu_id")
    private Long menuId;

    @Column(name = "menuName")
    private String menuName;

    @Column(name = "price")
    private int price;

    @Column(name = "menu_explain")
    private String menuExplain;
}