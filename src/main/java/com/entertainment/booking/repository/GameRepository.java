package com.entertainment.booking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.entertainment.booking.model.Game;

public interface GameRepository extends JpaRepository<Game, Long> {
}
