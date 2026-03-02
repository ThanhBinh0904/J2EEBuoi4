package com.example.Bai4.controller;

import com.example.Bai4.model.Product;
import com.example.Bai4.model.Category;
import com.example.Bai4.service.ProductService;
import com.example.Bai4.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;
    @Autowired
    private CategoryService categoryService;

    @GetMapping()
    public String Index(Model model) {
        model.addAttribute("listproduct", productService.getAll());
        return "product/products";
    }

    // Đường dẫn hiển thị form: http://localhost:8080/products/create
    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("product", new Product());
        model.addAttribute("categories", categoryService.getAll());
        return "product/crate"; // Trả về file crate.html
    }

    // Đường dẫn xử lý gửi form: POST http://localhost:8080/products/create
    @PostMapping("/create")
    public String createProduct(@Valid @ModelAttribute("product") Product newProduct,
                                BindingResult result,
                                @RequestParam("imageProduct") MultipartFile imageProduct,
                                Model model) {
        if (result.hasErrors()) {
            model.addAttribute("categories", categoryService.getAll());
            return "product/crate";
        }
        try {
            if (imageProduct != null && !imageProduct.isEmpty()) {
                productService.updateImage(newProduct, imageProduct);
            }
            productService.add(newProduct);
        } catch (Exception e) {
            model.addAttribute("categories", categoryService.getAll());
            return "product/crate";
        }
        return "redirect:/products";
    }
}