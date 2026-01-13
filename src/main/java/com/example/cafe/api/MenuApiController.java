package com.example.cafe.api;

import com.example.cafe.Entity.Menu;
import com.example.cafe.Service.MenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class MenuApiController {
    @Autowired
    private MenuService menuService;

    @GetMapping("/api/Void_Cafe/menus")
    public List<Menu> index() {
        return menuService.index();
    }

    @GetMapping("/api/Void_Cafe/menus/{id}")
    public Menu show(@PathVariable Long id) { return menuService.show(id); }
//        @PathVariable Long id, Model model
//        log.info(String.valueOf(id));
//        Menu menuEntity = menuRepository.findById(id).orElse(null);
//        model.addAttribute("menu", menuEntity);
//        return "Menu/show";

}
