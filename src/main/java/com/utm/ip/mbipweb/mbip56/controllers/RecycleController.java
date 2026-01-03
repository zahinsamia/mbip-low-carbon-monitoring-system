package com.utm.ip.mbipweb.mbip56.controllers;

import com.utm.ip.mbipweb.mbip56.models.recycle.Recycle;
import com.utm.ip.mbipweb.mbip56.models.user.User;
import com.utm.ip.mbipweb.mbip56.services.recycle.RecycleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.servlet.http.HttpSession;
import java.sql.Timestamp;

@Controller
@RequestMapping("/Recycle")
public class RecycleController {

    @Autowired
    private RecycleService recycleService;

    @GetMapping("/showRecycleForm")
    public String showRecycleForm(HttpSession session, RedirectAttributes redirectAttributes) {
        if (session.getAttribute("user") == null) {
            redirectAttributes.addFlashAttribute("error", "You must be logged in to enter data");
            return "redirect:/"; // Redirect to the login page
        }
        return "forms/recyclingForm"; // Assuming you have a separate form for recycling data
    }

    @PostMapping("/addRecycle")
    public String addRecycle(@RequestParam("month") String month,
                             @RequestParam("dateRecorded") Timestamp dateRecorded,
                             @RequestParam("recyclingAmount") double recyclingAmount, // Change this parameter name as needed
                             HttpSession session, RedirectAttributes redirectAttributes) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            redirectAttributes.addFlashAttribute("error", "You must be logged in to submit data");
            return "redirect:/login";
        }

        Recycle recycle = new Recycle();
        recycle.setUserID(user.getUserId());
        recycle.setMonth(month);
        recycle.setDateRecorded(dateRecorded);
        recycle.setRecycleAmount(recyclingAmount); // Update this method as per your Recycle model

        recycleService.addRecyclingEntry(recycle.toDAO());

        redirectAttributes.addFlashAttribute("success", "Recycling data submitted successfully");
        return "redirect:/user/home"; // Redirect to a suitable page
    }
}
