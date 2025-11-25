package com.darwinruiz.conocimientoabiertoapi.services;

import com.darwinruiz.conocimientoabiertoapi.models.Category;
import com.darwinruiz.conocimientoabiertoapi.repositories.ICategoryRespository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    private ICategoryRespository categoryRespository;

    public CategoryService(ICategoryRespository categoryRespository) {
        this.categoryRespository = categoryRespository;
    }

    public List<Category> getAll(){
        return categoryRespository.findAll();
    }

    public Category getById(Long id){
        return categoryRespository.findById(id).orElse(null);
    }

    public Category save(Category category){
        return categoryRespository.save(category);
    }

    public void deleteById(Long id){
        categoryRespository.deleteById(id);
    }
}
