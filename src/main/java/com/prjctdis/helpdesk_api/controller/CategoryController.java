package com.prjctdis.helpdesk_api.controller;

import com.prjctdis.helpdesk_api.entity.Category;
import com.prjctdis.helpdesk_api.service.CategoryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final CategoryService service;

    public CategoryController(CategoryService service) {
        this.service = service;
    }

    @PostMapping
    public Category create(@RequestBody Category category) {
        return service.save(category);
    }

    @GetMapping
    public List<Category> list(@RequestParam(required = false) String name) {
        return service.findAll(name);
    }

    @GetMapping("/{code}")
    public Category detail(@PathVariable String code) {
        return service.findByCode(code);
    }

    @PutMapping("/{code}")
    public Category update(@PathVariable String code, @RequestBody Category category) {
        category.setCatCode(code);
        return service.save(category);
    }

    @DeleteMapping("/{code}")
    public void delete(@PathVariable String code) {
        service.delete(code);
    }
}