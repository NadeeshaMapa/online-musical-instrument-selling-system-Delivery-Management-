package com.nadeesha.nadeeshafinal.repository;

import com.nadeesha.nadeeshafinal.entity.Delivery;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface DeliveryRepository extends JpaRepository<Delivery, Long> {

    List<Delivery> findByOrderNumber(String orderNumber);

    List<Delivery> findByAssignedTo(Integer assignedTo);

    List<Delivery> findByStatusText(String statusText);

    @Query("SELECT DISTINCT d.orderNumber FROM Delivery d")
    List<String> findDistinctOrderNumbers();

    Optional<Delivery> findByDeliveryId(Long deliveryId);
}