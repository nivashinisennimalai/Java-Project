package com.example.canteen.controller;

import com.example.canteen.model.MenuItem;
import com.example.canteen.repository.MenuItemRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class MenuController {

    private final MenuItemRepository repo;

    public MenuController(MenuItemRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/")
    public String viewMenu(Model model) {
        model.addAttribute("menuItems", repo.findAll());
        return "menu";
    }

    @GetMapping("/add")
    public String addMenuForm(Model model) {
        model.addAttribute("menuItem", new MenuItem());
        return "add-menu";
    }

    @PostMapping("/save")
    public String saveMenu(@ModelAttribute MenuItem menuItem) {
        repo.save(menuItem);
        return "redirect:/";
    }
}
