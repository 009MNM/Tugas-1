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
        products.add(new Product(1L, "Laptop ASUS", "Elektronik", 15000000.0, 10));
        products.add(new Product(2L, "iPhone 15", "Elektronik", 18000000.0, 5));
        products.add(new Product(3L, "Java Programming", "Buku", 150000.0, 50));
        products.add(new Product(4L, "Kopi Kenangan", "Makanan", 25000.0, 100));
        products.add(new Product(5L, "Headset Sony", "Elektronik", 2000000.0, 15));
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