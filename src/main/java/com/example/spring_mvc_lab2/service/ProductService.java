package com.example.spring_mvc_lab2.service;

import com.example.spring_mvc_lab2.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ProductService {
    private List<Product> products = new ArrayList<>();

    public ProductService() {
        products.add(new Product(1L, "Laptop ASUS", "Elektronik", 12500000.0, 15));
        products.add(new Product(2L, "Mouse Logitech", "Elektronik", 350000.0, 50));
        products.add(new Product(3L, "Buku Java Programming", "Buku", 150000.0, 30));
        products.add(new Product(4L, "Kopi Arabica 250g", "Makanan", 85000.0, 100));
        products.add(new Product(5L, "Headphone Sony", "Elektronik", 1200000.0, 20));
        products.add(new Product(6L, "Novel Laskar Pelangi", "Buku", 75000.0, 45));
    }

    public List<Product> findAll() {
        return products;
    }

    public Product findById(Long id) {
        return products.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public List<Product> findByCategory(String category) {
        return products.stream()
                .filter(p -> p.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
    }

    public List<Product> search(String keyword) {
        return products.stream()
                .filter(p -> p.getName().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }

// === METHOD UNTUK EKSPERIMEN 3 (STATISTIK) ===

    // 1. Mendapatkan semua kategori unik
    public List<String> getAllCategories() {
        return products.stream()
                .map(Product::getCategory)
                .distinct()
                .toList();
    }

    // 2. Menghitung jumlah produk per kategori (Map<String, Long>)
    public Map<String, Long> getCountByCategory() {
        return products.stream()
                .collect(Collectors.groupingBy(Product::getCategory, Collectors.counting()));
    }

    // 3. Mendapatkan produk termahal
    public Product getMostExpensive() {
        return products.stream()
                .max(Comparator.comparing(Product::getPrice))
                .orElse(null);
    }

    // 4. Mendapatkan produk termurah
    public Product getCheapest() {
        return products.stream()
                .min(Comparator.comparing(Product::getPrice))
                .orElse(null);
    }

    // 5. Menghitung rata-rata harga
    public double getAveragePrice() {
        return products.stream()
                .mapToDouble(Product::getPrice)
                .average()
                .orElse(0.0);
    }

    // 6. Menghitung jumlah produk dengan stok < 20
    public long getLowStockCount() {
        return products.stream()
                .filter(p -> p.getStock() < 20)
                .count();
    }
}