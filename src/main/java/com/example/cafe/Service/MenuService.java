package com.example.cafe.Service;

import com.example.cafe.Entity.Menu;
import com.example.cafe.Repository.MenuRepository;
import jakarta.annotation.Nullable;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;

import java.util.List;

@Service
@AllArgsConstructor
@NoArgsConstructor
public class MenuService {
    @Autowired
    private MenuRepository menuRepository;

    public List<Menu> index() {
        return menuRepository.findAll();

    }

    public Menu show(Long id) {
        return menuRepository.findById(id).orElse(null);
    }
}
