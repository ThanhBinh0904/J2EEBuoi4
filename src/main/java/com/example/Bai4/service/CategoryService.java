package com.example.Bai4.service;

import com.example.Bai4.model.Category;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class CategoryService {
    private List<Category> listCategory = new ArrayList<>();

    public CategoryService() {
        listCategory.add(new Category(1, "Điện thoại"));
        listCategory.add(new Category(2, "Máy tính bảng"));
    }

    public List<Category> getAll() { return listCategory; }
    public Category get(int id) {
        return listCategory.stream().filter(c -> c.getId() == id).findFirst().orElse(null);
    }
}