package com.restaurent.services.admin;


import com.restaurent.dtos.CategoryDto;
import com.restaurent.entities.Category;
import com.restaurent.repositories.CategoryRepository;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
public class AdminServiceImpl implements AdminService {


    public final CategoryRepository categoryRepository;


    public AdminServiceImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }


    @Override
    public CategoryDto postCategory(CategoryDto categoryDto) throws IOException {
        Category category=new Category();
        category.setName(categoryDto.getName());
        category.setDescription((categoryDto.getDescription()));
        category.setImg(categoryDto.getImg().getBytes());
        Category createdCategory =categoryRepository.save(category);
        CategoryDto createdCategoryDto=new CategoryDto();
        createdCategoryDto.setId(createdCategory.getId());
        return createdCategoryDto;
    }
}
