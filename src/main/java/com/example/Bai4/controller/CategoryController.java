package com.example.Bai4.controller;

import com.example.Bai4.model.Category;
import com.example.Bai4.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/categories")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    // LIST
    @GetMapping
    public String listCategories(Model model){

        model.addAttribute("categories", categoryService.getAllCategories());

        return "category/list";
    }

    // ADD FORM
    @GetMapping("/add")
    public String showAddForm(Model model){

        model.addAttribute("category", new Category());

        return "category/add";
    }

    // SAVE
    @PostMapping("/save")
    public String saveCategory(@ModelAttribute Category category){

        categoryService.saveCategory(category);

        return "redirect:/categories";
    }

    // EDIT FORM
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Integer id, Model model){

        Category category = categoryService.getCategoryById(id);

        model.addAttribute("category", category);

        return "category/edit";
    }

    // DELETE
    @GetMapping("/delete/{id}")
    public String deleteCategory(@PathVariable Integer id){

        categoryService.deleteCategory(id);

        return "redirect:/categories";
    }

}