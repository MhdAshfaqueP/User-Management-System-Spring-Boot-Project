package com.userRegister.Register.Controller;

import com.userRegister.Register.Entity.User;
import com.userRegister.Register.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class UserController {

    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    // Home page
    @GetMapping("/")
    public String homePage() {
        return "HomePage";
    }

    // Show Register Page
    @GetMapping("/register")
    public String showRegisterPage(Model model) {
        model.addAttribute("user", new User());
        return "IRegister";
    }

    // Save User
    @PostMapping("/saveUser")
    public String saveUser(@ModelAttribute User user, Model model) {
        userService.saveUser(user);
        model.addAttribute("message", "User registered successfully! ID: " + user.getId());
        model.addAttribute("user", new User());
        return "IRegister";
    }

    // View All Users
    @GetMapping("/view")
    public String viewUsers(Model model) {
        List<User> users = userService.getAllUsers();
        model.addAttribute("users", users);
        return "IView";
    }

    // Show Delete Page
    @GetMapping("/delete")
    public String showDeletePage() {
        return "IDelete";
    }

    // Delete User
    @PostMapping("/deleteUser")
    public String deleteUser(@RequestParam Long id, Model model) {
        boolean deleted = userService.deleteUserById(id);
        if (deleted) {
            model.addAttribute("message", "User deleted successfully!");
        } else {
            model.addAttribute("message", "User not found!");
        }
        return "IDelete";
    }

    @DeleteMapping("/delete/{id}")
    @ResponseBody
    public String deleteUser(@PathVariable Long id) {
        userService.deleteUserById(id);
        return "User deleted successfully";
    }

    // Show Edit Page
    @GetMapping("/edit")
    public String showEditPage() {
        return "IEdit";
    }

    @PostMapping("/loadUser")
    public String loadUser(@RequestParam Long id, Model model) {

        User user = userService.getUserById(id);

        if (user != null) {
            model.addAttribute("user", user);
        } else {
            model.addAttribute("message", "User not found!");
        }
        return "IEdit";
    }

    // Update User
    @PostMapping("/updateUser")
    public String updateUser(@ModelAttribute User user, Model model) {
        User updatedUser = userService.updateUser(user);
        if (updatedUser != null) {
            model.addAttribute("message", "User updated successfully!");
        } else {
            model.addAttribute("message", "User not found!");
        }
        return "IEdit";
    }

    // Show Search Page
    @GetMapping("/search")
    public String showSearchPage() {
        return "ISearch";
    }
    // Search by ID
    @PostMapping("/searchById")
    public String searchById(@RequestParam Long id, Model model) {
        User user = userService.getUserById(id);
System.out.println("email:"+user.getEmail());
        if (user != null) {
            model.addAttribute("users", List.of(user));
        } else {
            model.addAttribute("error", "User not found.");
        }
        return "ISearch";
    }

    // Search Users by Country
    @PostMapping("/searchByCountry")
    public String searchByCountry(@RequestParam String country, Model model) {
        List<User> users = userService.getUsersByCountry(country);
        model.addAttribute("users", users);
        return "ISearch";
    }
}

