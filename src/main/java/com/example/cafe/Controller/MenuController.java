package com.example.cafe.Controller;

import com.example.cafe.Entity.Menu;
import com.example.cafe.Repository.MenuRepository;
import com.example.cafe.Service.MenuService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
@Slf4j
public class MenuController {
    @Autowired
    private MenuRepository menuRepository;

    @Autowired
    private MenuService menuService;

    @GetMapping("/Void_Cafe/menus")
    public String index(Model model) {
//        Iterable<Menu> menuEntityList = menuRepository.findAll();
//        log.info(menuEntityList.toString());
        model.addAttribute("menuList", menuService.index());
        return "Menu/index";
    }

    @GetMapping("/Void_Cafe/menus/{id}")
    public String show(@PathVariable Long id, Model model) {
//        log.info(String.valueOf(id));
//        Menu menuEntity = menuRepository.findById(id).orElse(null);
//        log.info(String.valueOf(menuEntity));
        model.addAttribute("menu", menuService.show(id));
        return "Menu/show";
    }
}
