// package com.utm.ip.mbipweb.mbip56.controllers;

// import java.util.List;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Controller;
// import org.springframework.ui.Model;
// import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.PostMapping;
// import org.springframework.web.bind.annotation.RequestBody;
// import org.springframework.web.bind.annotation.RequestMapping;
// import org.springframework.web.bind.annotation.RequestParam;
// import org.springframework.web.servlet.ModelAndView;

// import com.utm.ip.mbipweb.mbip56.models.user.User;
package com.utm.ip.mbipweb.mbip56.controllers;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import com.utm.ip.mbipweb.mbip56.models.user.User;
import com.utm.ip.mbipweb.mbip56.services.user.UserService;

@Controller
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    // This method might be used for showing the registration form
    @GetMapping("/regist")
    public String register(HttpSession session) {
        // Redirect to home if user is already logged in
        if (session.getAttribute("user") != null) {
            return "redirect:/home"; // Redirect to a home or dashboard page
        }
        return "AccountAccess/register";
    }

    // This method processes the user registration
    @PostMapping("/register")
    public String registerUser(@ModelAttribute User user, HttpSession session) {
        User registeredUser = userService.addUser(user);
        // If registration is successful, set the user in the session
        if (registeredUser != null) {
            session.setAttribute("user", registeredUser);
            // Redirect to a home or dashboard page
            return "redirect:/home";
        }
        // If registration fails, redirect back to the registration form
        return "redirect:/user/regist";
    }

    // Add a method to show the user profile or home page
    @GetMapping("/home")
    public String userHome(HttpSession session) {
        // Check if user is logged in
        if (session.getAttribute("user") == null) {
            // Redirect to login page if not logged in
            return "redirect:/login";
        }
        // Render the user home page
        return "user/home";
    }

    // Other methods...
}



// import com.utm.ip.mbipweb.mbip56.services.user.UserService;

// @Controller
// @RequestMapping("/user")
// public class UserController {

//     @Autowired
//     private UserService userService;

//     @RequestMapping("/regist")
//     public String register() {
//         return "AccountAccess/register";
//     }

//     @RequestMapping("/register")
//     public User registerUser(@RequestBody User user) {
//         return userService.addUser(user);
//         // return "redirect:/product/list";
//     }
// }
