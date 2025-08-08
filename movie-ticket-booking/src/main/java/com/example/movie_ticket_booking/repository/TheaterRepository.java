
package com.example.movie_ticket_booking.repository;

import com.example.movie_ticket_booking.model.Theater;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TheaterRepository extends JpaRepository<Theater, Long> {
}
