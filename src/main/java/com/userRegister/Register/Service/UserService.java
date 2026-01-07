package com.userRegister.Register.Service;

import com.userRegister.Register.Entity.User;
import com.userRegister.Register.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // INSERT / SAVE
    public User saveUser(User user) {
        return userRepository.save(user);
    }

    // DELETE BY ID
    public boolean deleteUserById(Long id) {
        if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
            return true;
        }
        return false;
    }

    // GET ALL USERS
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // UPDATE USER
    public User updateUser(User user) {
        Optional<User> existingUser = userRepository.findById(user.getId());

        if (existingUser.isPresent()) {
            User dbUser = existingUser.get();
            dbUser.setName(user.getName());
            dbUser.setEmail(user.getEmail());
            dbUser.setCountry(user.getCountry());
            return userRepository.save(dbUser);
        }
        return null;
    }

    // GET BY ID
    public User getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    // GET USERS BY COUNTRY
    public List<User> getUsersByCountry(String country) {
        return userRepository.findByCountry(country);
    }
}

