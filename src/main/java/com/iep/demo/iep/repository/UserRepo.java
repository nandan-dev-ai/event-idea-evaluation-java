package com.iep.demo.iep.repository;

import com.iep.demo.iep.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepo extends JpaRepository<User, Integer> {
    Optional<User> findByEmail(String email);
    List<UserListView> findAllBy();
}
