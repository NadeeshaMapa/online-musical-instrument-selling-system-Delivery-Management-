package com.nadeesha.nadeeshafinal.repository;

import com.nadeesha.nadeeshafinal.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

    @Query("SELECT u FROM User u WHERE u.role = 'delivery_staff' AND u.status = 'active'")
    List<User> findActiveDeliveryStaff();

    List<User> findByRole(String role);
}