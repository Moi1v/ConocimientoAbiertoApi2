package com.darwinruiz.conocimientoabiertoapi.repositories;

import com.darwinruiz.conocimientoabiertoapi.models.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ICategoryRespository extends JpaRepository<Category, Long> {
}
