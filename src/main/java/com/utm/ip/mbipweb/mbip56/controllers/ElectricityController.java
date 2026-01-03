package com.utm.ip.mbipweb.mbip56.controllers;

import com.utm.ip.mbipweb.mbip56.models.electricity.Electricity;
import com.utm.ip.mbipweb.mbip56.models.user.User;
import com.utm.ip.mbipweb.mbip56.services.electricity.ElectricityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.servlet.http.HttpSession;
import java.sql.Timestamp;

@Controller
@RequestMapping("/Electricity")
public class ElectricityController {

    @Autowired
    private ElectricityService electricityService;

    @GetMapping("/showElectricityForm")
    public String showElectricityForm(HttpSession session, RedirectAttributes redirectAttributes) {
        // Check if user is logged in
        if (session.getAttribute("user") == null) {
            redirectAttributes.addFlashAttribute("error", "You must be logged in to enter data");
            return "redirect:/"; // Redirect to the login page
        }
        // User is logged in, show the electricity form
        return "forms/electricityForm";
    }

    @PostMapping("/addElectricity")
    public String addElectricity(@RequestParam("month") String month,
            @RequestParam("dateRecorded") Timestamp dateRecorded,
            @RequestParam("electricityConsumption") double electricityConsumption,
            HttpSession session, RedirectAttributes redirectAttributes) {
        // Retrieve the logged-in user from the session
        User user = (User) session.getAttribute("user");
        if (user == null) {
            // No user in session, redirect to login with error message
            redirectAttributes.addFlashAttribute("error", "You must be logged in to submit data");
            return "redirect:/login";
        }

        // Create a new Electricity object with the submitted data
        Electricity electricity = new Electricity();
        electricity.setUserID(user.getUserId()); // Use the user ID from the session
        electricity.setMonth(month);
        electricity.setDateRecorded(dateRecorded);
        electricity.setElectricityConsumption(electricityConsumption);

        // Save the electricity entry to the database
        electricityService.addElectricityEntry(electricity.toDAO());

        // Add a success message and redirect to the form page
        redirectAttributes.addFlashAttribute("success", "Electricity data submitted successfully");
        return "redirect:/user/home";
    }
}
