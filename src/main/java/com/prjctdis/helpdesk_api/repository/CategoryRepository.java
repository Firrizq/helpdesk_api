package com.prjctdis.helpdesk_api.repository;

import com.prjctdis.helpdesk_api.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CategoryRepository extends JpaRepository<Category, String> {
    List<Category> findByCatNameContainingIgnoreCase(String catName);
}