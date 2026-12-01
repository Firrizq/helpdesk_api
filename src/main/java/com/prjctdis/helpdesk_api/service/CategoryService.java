package com.prjctdis.helpdesk_api.service;

import com.prjctdis.helpdesk_api.entity.Category;
import com.prjctdis.helpdesk_api.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository repo;

    public CategoryService(CategoryRepository repo) {
        this.repo = repo;
    }

    public Category save(Category category) {
        return repo.save(category);
    }

    public List<Category> findAll(String name) {
        if (name != null && !name.isBlank()) {
            return repo.findByCatNameContainingIgnoreCase(name);
        }
        return repo.findAll();
    }

    public Category findByCode(String code) {
        return repo.findById(code).orElseThrow(() -> new RuntimeException("Category tidak ditemukan: " + code));
    }

    public void delete(String code) {
        repo.deleteById(code);
    }
}