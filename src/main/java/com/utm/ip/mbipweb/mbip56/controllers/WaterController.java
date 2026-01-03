package com.utm.ip.mbipweb.mbip56.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.utm.ip.mbipweb.mbip56.models.water.Water;
import com.utm.ip.mbipweb.mbip56.services.water.WaterService;
@Controller
@RequestMapping("/water")
public class WaterController {
        @Autowired
    private WaterService waterService;
    @GetMapping("/showWaterForm")
    public String showWaterForm() {
        // Add any necessary attributes to the model
        return "forms/waterForm"; // Assuming "WaterForm" is the name of your JSP/HTML file
    }

@RequestMapping("/addWater")
public Water addWater(Water water) {
    return waterService.addWater(water);
}

}
