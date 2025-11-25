package com.darwinruiz.conocimientoabiertoapi.controllers;

import com.darwinruiz.conocimientoabiertoapi.models.Category;
import com.darwinruiz.conocimientoabiertoapi.services.CategoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


@RestController
@RequestMapping(value = "/api/v1/categories")
public class CategoryController {

    private CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping
    public ResponseEntity<List<Category>> getCategories() {

        return ResponseEntity.ok(this.categoryService.getAll());
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<Category> getCategoryById(@PathVariable Long id) {
        Category category = this.categoryService.getById(id);

        if(category == null){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(category);
    }

    @PostMapping
    public ResponseEntity<Category> createCategory(@RequestBody Category category){
        return ResponseEntity.status(HttpStatus.CREATED).body(this.categoryService.save(category));
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<Category> updateCategory(@PathVariable Long id, @RequestBody Category category){
        Category categoryDB = this.categoryService.getById(id);

        if(categoryDB == null){
            return ResponseEntity.notFound().build();
        }

        categoryDB.setActive(category.getActive());
        categoryDB.setName(category.getName());
        categoryDB.setDescription(category.getDescription());

        return ResponseEntity.ok(this.categoryService.save(categoryDB));
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<String> deleteCategory(@PathVariable Long id){
        Category categoryDB = this.categoryService.getById(id);

        if(categoryDB == null){
            return ResponseEntity.notFound().build();
        }

        this.categoryService.deleteById(id);
        return ResponseEntity.ok("Categoría eliminada");
    }
}
