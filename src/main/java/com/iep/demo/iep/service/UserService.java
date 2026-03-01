package com.iep.demo.iep.service;

import com.iep.demo.iep.entity.User;
import com.iep.demo.iep.repository.UserListView;
import com.iep.demo.iep.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    @Autowired
    UserRepo userRepo;

    public List getUsers() {
        List<UserListView> users = this.userRepo.findAllBy();
        if(users != null && users.isEmpty()) {
            throw new RuntimeException("No Users found");
        }
        return  users;
    }
}
