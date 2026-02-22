package com.example.spring_mvc_lab2.controller;

import com.example.spring_mvc_lab2.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class StatisticsController {
    private final ProductService productService;

    // Constructor Injection
    public StatisticsController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/statistics")
    public String showStatistics(Model model) {
        model.addAttribute("totalProducts", productService.findAll().size());
        model.addAttribute("categoryStats", productService.getCountByCategory());
        model.addAttribute("mostExpensive", productService.getMostExpensive());
        model.addAttribute("cheapest", productService.getCheapest());
        model.addAttribute("avgPrice", productService.getAveragePrice());
        model.addAttribute("lowStockCount", productService.getLowStockCount());
        model.addAttribute("title", "Statistik Inventaris");

        return "statistics"; // Merujuk ke statistics.html
    }
}