package com.example.canteen.controller;

import com.example.canteen.model.*;
import com.example.canteen.repository.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class OrderController {

    private final OrderRepository orderRepo;
    private final StudentRepository studentRepo;
    private final MenuItemRepository menuRepo;

    public OrderController(OrderRepository orderRepo, StudentRepository studentRepo, MenuItemRepository menuRepo) {
        this.orderRepo = orderRepo;
        this.studentRepo = studentRepo;
        this.menuRepo = menuRepo;
    }

    @GetMapping("/orders")
    public String listOrders(Model model) {
        model.addAttribute("orders", orderRepo.findAll());
        return "orders";
    }

    @GetMapping("/orders/add")
    public String addOrderForm(Model model) {
        model.addAttribute("students", studentRepo.findAll());
        model.addAttribute("menuItems", menuRepo.findAll());
        model.addAttribute("order", new Order());
        return "add-order";
    }

    @PostMapping("/orders/save")
    public String saveOrder(@RequestParam Long studentId, @RequestParam List<Long> itemIds) {
        Student student = studentRepo.findById(studentId).orElse(null);
        List<MenuItem> items = menuRepo.findAllById(itemIds);

        double total = items.stream().mapToDouble(MenuItem::getPrice).sum();

        Order order = new Order();
        order.setStudent(student);
        order.setItems(items);
        order.setTotalAmount(total);

        orderRepo.save(order);
        return "redirect:/orders";
    }
}
