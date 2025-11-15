package com.nadeesha.nadeeshafinal.controller;

import com.nadeesha.nadeeshafinal.entity.Delivery;
import com.nadeesha.nadeeshafinal.entity.User;
import com.nadeesha.nadeeshafinal.service.DeliveryService;
import com.nadeesha.nadeeshafinal.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/manager")
public class ManagerController {

    @Autowired
    private DeliveryService deliveryService;

    @Autowired
    private UserService userService;

    @GetMapping("/dashboard")
    public String managerDashboard(Model model) {
        List<Delivery> deliveries = deliveryService.getAllDeliveries();
        List<String> orderNumbers = deliveryService.getDistinctOrderNumbers();
        List<User> deliveryStaff = userService.getDeliveryStaff();

        model.addAttribute("deliveries", deliveries);
        model.addAttribute("orderNumbers", orderNumbers);
        model.addAttribute("deliveryStaff", deliveryStaff);

        // Initialize a new delivery with default values
        Delivery newDelivery = new Delivery();
        newDelivery.setStatusText("pending"); // Set default status
        model.addAttribute("delivery", newDelivery);

        return "Mdashboard";
    }

    @PostMapping("/deliveries")
    public String createDelivery(@ModelAttribute Delivery delivery) {
        // Ensure required fields are set
        if (delivery.getStatusText() == null || delivery.getStatusText().isEmpty()) {
            delivery.setStatusText("pending");
        }
        deliveryService.saveDelivery(delivery);
        return "redirect:/manager/dashboard";
    }

    @GetMapping("/deliveries/by-order")
    public String getDeliveriesByOrder(@RequestParam String orderNumber, Model model) {
        List<Delivery> deliveries = deliveryService.getDeliveriesByOrderNumber(orderNumber);
        List<String> orderNumbers = deliveryService.getDistinctOrderNumbers();

        model.addAttribute("deliveries", deliveries);
        model.addAttribute("orderNumbers", orderNumbers);
        model.addAttribute("selectedOrder", orderNumber);

        return "Mdeliveries-by-order";
    }

    @GetMapping("/deliveries/{id}")
    public String getDeliveryDetails(@PathVariable Long id, Model model) {
        Optional<Delivery> delivery = deliveryService.getDeliveryById(id);
        if (delivery.isPresent()) {
            model.addAttribute("delivery", delivery.get());
        }
        return "Mdelivery-details";
    }

    @GetMapping("/deliveries/edit/{id}")
    public String editDeliveryForm(@PathVariable Long id, Model model) {
        Optional<Delivery> delivery = deliveryService.getDeliveryById(id);
        List<User> deliveryStaff = userService.getDeliveryStaff();

        if (delivery.isPresent()) {
            model.addAttribute("delivery", delivery.get());
            model.addAttribute("deliveryStaff", deliveryStaff);
            return "Medit-delivery";
        }
        return "redirect:/manager/dashboard";
    }

    @PostMapping("/deliveries/update")
    public String updateDelivery(@ModelAttribute Delivery delivery) {
        deliveryService.saveDelivery(delivery);
        return "redirect:/manager/dashboard";
    }

    @GetMapping("/deliveries/delete/{id}")
    public String deleteDelivery(@PathVariable Long id) {
        deliveryService.deleteDelivery(id);
        return "redirect:/manager/dashboard";
    }
}