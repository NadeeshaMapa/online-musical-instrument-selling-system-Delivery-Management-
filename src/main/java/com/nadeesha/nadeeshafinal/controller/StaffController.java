package com.nadeesha.nadeeshafinal.controller;

import com.nadeesha.nadeeshafinal.entity.Delivery;
import com.nadeesha.nadeeshafinal.service.DeliveryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/staff")
public class StaffController {

    @Autowired
    private DeliveryService deliveryService;

    // For demo purposes, using staff ID 4 (Nipun Fernando)
    private static final Integer DEMO_STAFF_ID = 4;

    @GetMapping("/dashboard")
    public String staffDashboard(Model model) {
        List<Delivery> deliveries = deliveryService.getDeliveriesByStaff(DEMO_STAFF_ID);
        model.addAttribute("deliveries", deliveries);
        return "dashboard";
    }

    @GetMapping("/deliveries")
    public String getMyDeliveries(Model model) {
        List<Delivery> deliveries = deliveryService.getDeliveriesByStaff(DEMO_STAFF_ID);
        model.addAttribute("deliveries", deliveries);
        return "my-deliveries";
    }

    @GetMapping("/deliveries/{id}")
    public String getDeliveryDetails(@PathVariable Long id, Model model) {
        Optional<Delivery> delivery = deliveryService.getDeliveryById(id);

        // Check if delivery exists and is assigned to this staff member
        if (delivery.isPresent() && DEMO_STAFF_ID.equals(delivery.get().getAssignedTo())) {
            model.addAttribute("delivery", delivery.get());
            return "delivery-details";
        }

        return "redirect:/staff/dashboard";
    }

    @PostMapping("/deliveries/update-status")
    public String updateDeliveryStatus(@RequestParam Long deliveryId,
                                       @RequestParam String statusText) {
        deliveryService.updateDeliveryStatus(deliveryId, statusText);
        return "redirect:/staff/deliveries";
    }
}