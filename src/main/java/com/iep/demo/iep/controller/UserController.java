package com.iep.demo.iep.controller;

import com.iep.demo.iep.entity.User;
import com.iep.demo.iep.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.HttpStatus;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/api/users")
public class UserController {
    @Autowired
    UserService userService;

    @GetMapping("/list")
    public ResponseEntity<?> getAllUsers() {
        try{
          List<?> users = this.userService.getUsers();
          return ResponseEntity.status(HttpStatus.OK).body(users);
        }catch (Exception e){
            Map<String, Object> err = new HashMap<>();
            err.put("error", "Failed to get users");
            err.put("details", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(err);
        }
    }
}
