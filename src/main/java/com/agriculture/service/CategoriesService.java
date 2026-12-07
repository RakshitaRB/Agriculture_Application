package com.agriculture.service;

import java.util.List;

import com.agriculture.entity.Categories;

public interface CategoriesService {

	public Categories saveCategories(Categories category) ;
	public List<Categories> getAllCategories();
	public Categories getCategoriesById(Integer id) ;
	 public void deleteCategories(Integer id) ;
	 

}
