package com.agriculture.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.agriculture.entity.Categories;
import com.agriculture.service.CategoriesService;

@RestController
@RequestMapping("/api/categories")
public class CategoriesController {

    @Autowired
    private CategoriesService categoryService;

    @PostMapping
    public Categories saveCategory(@RequestBody Categories category) {
        return categoryService.saveCategories(category);
    }

    @GetMapping
    public List<Categories> getAllCategories() {
        return categoryService.getAllCategories();
    }

    @GetMapping("/{id}")
    public Categories getCategoryById(@PathVariable Integer id) {
        return categoryService.getCategoriesById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteCategory(@PathVariable Integer id) {
        categoryService.deleteCategories(id);
        return "Category deleted successfully";
    }
}