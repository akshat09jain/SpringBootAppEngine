package com.example.demo.repository;

import com.example.demo.model.User;
import com.google.cloud.spring.data.spanner.repository.SpannerRepository;
import com.google.cloud.spring.data.spanner.repository.query.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends SpannerRepository<User, Integer> {

    // Custom query methods
    List<User> findByNameContaining(String name);

    User findByEmail(String email);

    @Query("SELECT * FROM users WHERE age > @age")
    List<User> findByAgeGreaterThan(int age);
}
