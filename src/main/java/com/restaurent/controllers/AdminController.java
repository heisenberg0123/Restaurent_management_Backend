package com.restaurent.controllers;


import com.restaurent.dtos.CategoryDto;
import com.restaurent.entities.Category;
import com.restaurent.services.admin.AdminService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RequestMapping("/api/admin")
@RestController
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }


@PostMapping("/category")
    public ResponseEntity<CategoryDto> postCategory(@ModelAttribute CategoryDto categoryDto) throws IOException {
        CategoryDto createdCategoryDto=adminService.postCategory(categoryDto);
        if(createdCategoryDto ==null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(createdCategoryDto);
    }
}
