package com.prjctdis.helpdesk_api.repository;

import com.prjctdis.helpdesk_api.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, String> {
    Optional<User> findByUsername(String username);
}