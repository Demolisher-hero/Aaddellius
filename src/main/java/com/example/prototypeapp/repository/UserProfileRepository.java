// src/main/java/com/example/prototypeapp/repository/UserProfileRepository.java

package com.example.prototypeapp.repository;

import com.example.prototypeapp.model.UserProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserProfileRepository extends JpaRepository<UserProfile, Long> {
    // Spring Data JPA automatically provides CRUD methods (save, findById, findAll, etc.)
}