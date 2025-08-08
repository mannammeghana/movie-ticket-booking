package com.example.movie_ticket_booking.repository;

import com.example.movie_ticket_booking.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
