
package com.example.EventManagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.EventManagement.entity.Event;
import com.example.EventManagement.repository.EventRepository;

@Service
public class EventService {

    @Autowired
    private EventRepository eventRepository;

    public Event addEvent(Event event) {
        return eventRepository.save(event);
    }

    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    public String deleteEvent(Long id) {
        eventRepository.deleteById(id);
        return "Event deleted successfully";
    }
    
    public Event updateEvent(Long id, Event updatedEvent) {

        Event existingEvent = eventRepository.findById(id).orElse(null);

        if (existingEvent != null) {

            existingEvent.setEventName(updatedEvent.getEventName());
            existingEvent.setLocation(updatedEvent.getLocation());
            existingEvent.setDate(updatedEvent.getDate());
            existingEvent.setTime(updatedEvent.getTime());
            existingEvent.setOrganizer(updatedEvent.getOrganizer());
            existingEvent.setDescription(updatedEvent.getDescription());

            return eventRepository.save(existingEvent);
        }

        return null;
    }
}