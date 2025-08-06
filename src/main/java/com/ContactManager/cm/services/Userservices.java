package com.ContactManager.cm.services;

import com.ContactManager.cm.entities.User;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public interface Userservices {

     User saveUser(User user);
     User getUserById(String id);
     User updateUser(User user);
     void deleteUser(String id);
     boolean isUserExists(String id);
     boolean isUserExistsByEnail(String email);
     List<User> getAllUsers();
     User findByUsername(String name);
     User findByEmail(String name);
}
