package com.nadeesha.nadeeshafinal.service;

import com.nadeesha.nadeeshafinal.entity.Delivery;
import com.nadeesha.nadeeshafinal.entity.User;
import com.nadeesha.nadeeshafinal.repository.DeliveryRepository;
import com.nadeesha.nadeeshafinal.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class DeliveryService {

    @Autowired
    private DeliveryRepository deliveryRepository;

    @Autowired
    private UserRepository userRepository;

    public List<Delivery> getAllDeliveries() {
        return deliveryRepository.findAll();
    }

    public Optional<Delivery> getDeliveryById(Long id) {
        return deliveryRepository.findById(id);
    }

    public Delivery saveDelivery(Delivery delivery) {
        // Set default values if not provided
        if (delivery.getStatus() == null) {
            delivery.setStatus(false); // Default to false (not delivered)
        }
        if (delivery.getStatusText() == null || delivery.getStatusText().isEmpty()) {
            delivery.setStatusText("pending"); // Default status
        }
        if (delivery.getCustomerSignature() == null) {
            delivery.setCustomerSignature(false); // Default to false
        }
        if (delivery.getCreatedAt() == null) {
            delivery.setCreatedAt(LocalDateTime.now());
        }
        delivery.setUpdatedAt(LocalDateTime.now());

        return deliveryRepository.save(delivery);
    }

    public void deleteDelivery(Long id) {
        deliveryRepository.deleteById(id);
    }

    public List<Delivery> getDeliveriesByOrderNumber(String orderNumber) {
        return deliveryRepository.findByOrderNumber(orderNumber);
    }

    public List<Delivery> getDeliveriesByStaff(Integer staffId) {
        return deliveryRepository.findByAssignedTo(staffId);
    }

    public List<String> getDistinctOrderNumbers() {
        return deliveryRepository.findDistinctOrderNumbers();
    }

    public List<User> getDeliveryStaff() {
        return userRepository.findActiveDeliveryStaff();
    }

    public Delivery updateDeliveryStatus(Long deliveryId, String status) {
        Optional<Delivery> deliveryOpt = deliveryRepository.findById(deliveryId);
        if (deliveryOpt.isPresent()) {
            Delivery delivery = deliveryOpt.get();
            delivery.setStatusText(status);
            delivery.setUpdatedAt(LocalDateTime.now());

            if ("delivered".equals(status)) {
                delivery.setActualDelivery(LocalDateTime.now());
                delivery.setStatus(true);
            } else {
                delivery.setStatus(false);
            }
            return deliveryRepository.save(delivery);
        }
        return null;
    }
}