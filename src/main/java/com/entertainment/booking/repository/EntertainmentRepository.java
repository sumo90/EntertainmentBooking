package com.entertainment.booking.repository;
import com.entertainment.booking.model.Entertainment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface EntertainmentRepository extends JpaRepository<Entertainment, Long> {
    List<Entertainment> findByType(String type); 
    List<Entertainment> findByCategory(String category);// ✅ changed to String
}

