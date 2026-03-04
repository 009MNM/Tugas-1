package com.example.spring_mvc_lab2.controller;

import com.example.spring_mvc_lab2.model.Product;
import com.example.spring_mvc_lab2.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    // Constructor Injection (Week 3 pattern)
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // GET /products → tampilkan semua produk
    @GetMapping
    public String listProducts(Model model) { // ← Model object (Baki Pengantar)
        List<Product> products = productService.findAll(); // ← dari Service (Model Layer/Dapur)

        model.addAttribute("products", products); // ← taruh Data Class di Baki
        model.addAttribute("title", "Daftar Produk");
        model.addAttribute("totalProducts", products.size());

        return "product/list"; // → templates/product/list.html
    }

    // GET /products/42 → tampilkan detail produk
    @GetMapping("/{id}")
    public String productDetail(@PathVariable Long id, Model model) {
// Ambil Product langsung (karena service mengembalikan Product, bukan Optional)
        Product product = productService.findById(id);

        if (product != null) {
            model.addAttribute("product", product);
            model.addAttribute("title", "Detail: " + product.getName());
        } else {
            model.addAttribute("error", "Produk dengan ID " + id + " tidak ditemukan");
            model.addAttribute("title", "Produk Tidak Ditemukan");
        }

        return "product/detail";
    }

    // GET /products/category/Elektronik → filter by category
    @GetMapping("/category/{category}")
    public String productsByCategory(@PathVariable String category, Model model) {
        List<Product> products = productService.findByCategory(category);

        model.addAttribute("products", products);
        model.addAttribute("title", "Kategori: " + category);
        model.addAttribute("totalProducts", products.size());
        model.addAttribute("selectedCategory", category);

        return "product/list"; // reuse template yang sama!
    }

    // GET /products/search?keyword=laptop → search produk
    @GetMapping("/search")
    public String searchProducts(@RequestParam(defaultValue = "") String keyword,
                                 Model model) {
        List<Product> products = keyword.isBlank()
                ? productService.findAll()
                : productService.search(keyword);

        model.addAttribute("products", products);
        model.addAttribute("title", "Hasil Pencarian: " + keyword);
        model.addAttribute("totalProducts", products.size());
        model.addAttribute("keyword", keyword);

        return "product/list"; // reuse template yang sama!
    }
    @GetMapping("/categories")
    public String listCategories(Model model) {
        List<String> categories = productService.getAllCategories();
        model.addAttribute("categories", categories);
        model.addAttribute("title", "Ringkasan Kategori");

// Kita kirim productService ke model supaya bisa panggil findByCategory di HTML
        model.addAttribute("service", productService);

        return "product/categories";
    }
    @GetMapping("/statistics")
    public String showStatistics(Model model) {
        // Pastikan nama variabel (key) di bawah ini sesuai dengan di HTML
        model.addAttribute("totalProducts", productService.findAll().size());
        model.addAttribute("lowStockCount", productService.getLowStockCount());
        model.addAttribute("avgPrice", productService.getAveragePrice());
        model.addAttribute("categoryStats", productService.getCountByCategory()); // Cek ini!
        model.addAttribute("mostExpensive", productService.getMostExpensive());
        model.addAttribute("cheapest", productService.getCheapest());
        model.addAttribute("title", "Inventory Analytics");

        return "statistics";
    }
}