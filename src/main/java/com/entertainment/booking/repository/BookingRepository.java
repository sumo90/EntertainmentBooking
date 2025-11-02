package com.entertainment.booking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List; // ✅ correct import

import com.entertainment.booking.model.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    @Query("SELECT b FROM Booking b WHERE b.customerEmail = :email")
    List<Booking> findByCustomerEmail(@Param("email") String email);

}
