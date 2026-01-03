package com.utm.ip.mbipweb.mbip56.controllers;

import com.utm.ip.mbipweb.mbip56.models.user.User;
import com.utm.ip.mbipweb.mbip56.services.user.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.servlet.http.HttpSession;

@Controller
public class LoginController {

    @Autowired
    private UserService userService;

    @GetMapping("/")
    public String viewHome(HttpSession session) {
        if (session.getAttribute("user") != null) {
            return "redirect:/user/home"; // Redirect to the user's homepage if already logged in
        }
        return "AccountAccess/login"; // Show the login page if not logged in
    }

    @PostMapping("/login")
    public String processLogin(@RequestParam("username") String username,
                               @RequestParam("password") String password,
                               HttpSession session,
                               RedirectAttributes redirectAttributes) {
        User user = userService.authenticateUser(username, password);
        if (user != null) {
            session.setAttribute("user", user);
            return "redirect:/user/home"; // Redirect to the user's homepage on successful login
        } else {
            redirectAttributes.addFlashAttribute("error", "Invalid username or password");
            return "redirect:/"; // Redirect back to the login page if authentication fails
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate(); // Clear the session
        return "redirect:/"; // Redirect to the login page
    }

    @GetMapping("/register")
    public String showRegistrationForm() {
        return "AccountAccess/register"; // Show the registration page
    }
}





















// package com.utm.ip.mbipweb.mbip56.controllers;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Controller;
// import org.springframework.ui.Model;
// import org.springframework.web.bind.annotation.PostMapping;
// import org.springframework.web.bind.annotation.RequestMapping;
// import org.springframework.web.bind.annotation.RequestParam;
// import org.springframework.web.servlet.mvc.support.RedirectAttributes;

// import com.utm.ip.mbipweb.mbip56.models.user.User;
// import com.utm.ip.mbipweb.mbip56.services.user.UserService;
// import javax.servlet.http.HttpSession;
// // import jakarta.servlet.http.HttpSession;

// import java.util.ArrayList;
// import java.util.List;

// @Controller
// public class LoginController {
//     @Autowired
//     private UserService userservice;

//     @RequestMapping("/")
//     public String viewHome(Model model, HttpSession session) {
//         // Check if user is already logged in
//         if (session.getAttribute("user") != null) {
//             return "redirect:/user/home"; // or some dashboard view
//         }

//         List<User> users = userservice.getAllUsers();
//         model.addAttribute("users", users);
//         return "AccountAccess/login";
//     }

//     // Add a method for processing login
//     @PostMapping("/login")
//     public String processLogin(@RequestParam("username") String username,
//                                @RequestParam("password") String password,
//                                HttpSession session,
//                                RedirectAttributes redirectAttributes) {
//         // Authenticate the user
//         User user = userservice.authenticate(username, password);
//         if (user != null) {
//             // Store user in session
//             session.setAttribute("user", user);
//             return "redirect:/user/home"; // or some dashboard view
//         } else {
//             // If user is not found, add error message and redirect to login
//             redirectAttributes.addFlashAttribute("error", "Invalid username or password");
//             return "redirect:/";
//         }
//     }

//     @RequestMapping("/logout")
//     public String logout(HttpSession session) {
//         session.invalidate(); // This will clear the session
//         return "redirect:/";
//     }

// // @Controller
// // public class LoginController {
// //     @Autowired
// //     private UserService userservice;

// //     @RequestMapping("/")
// //     public String viewHome(Model model) {

// //         List<User> users = userservice.getAllUsers();
// //         model.addAttribute("users", users);
// //         return "AccountAccess/login";
// //     }



    
// //     @RequestMapping("/logout ")
// //     public String logout() {
// //         return "AccountAccess/login";
// //     }

//     @RequestMapping("/register")
//     public String showRegistrationForm() {
//         return "AccountAccess/register";
//     }
// }
