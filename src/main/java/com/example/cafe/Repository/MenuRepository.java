package com.example.cafe.Repository;

import com.example.cafe.Entity.Menu;
import org.jspecify.annotations.NullMarked;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.ArrayList;

public interface MenuRepository extends JpaRepository<Menu, Long> {
    @Override
    @NullMarked
    ArrayList<Menu> findAll();
}
