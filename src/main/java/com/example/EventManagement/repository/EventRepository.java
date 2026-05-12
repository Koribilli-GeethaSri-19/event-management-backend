package com.example.EventManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.EventManagement.entity.Event;

public interface EventRepository extends JpaRepository<Event, Long> {

}