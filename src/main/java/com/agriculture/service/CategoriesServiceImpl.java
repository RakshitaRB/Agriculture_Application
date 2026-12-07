package com.agriculture.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.agriculture.entity.Categories;

import com.agriculture.repository.CategoriesRepository;


@Service
public class CategoriesServiceImpl implements CategoriesService {

    @Autowired
    private CategoriesRepository categoryRepository;

    public Categories saveCategories(Categories category) {
        return categoryRepository.save(category);
    }

    public List<Categories> getAllCategories() {
        return categoryRepository.findAll();
    }

    public Categories getCategoriesById(Integer id) {
        return categoryRepository.findById(id).orElse(null);
    }

    public void deleteCategories(Integer id) {
        categoryRepository.deleteById(id);
    }
}