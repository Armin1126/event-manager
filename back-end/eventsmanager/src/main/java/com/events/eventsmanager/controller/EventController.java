package com.events.eventsmanager.controller;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.events.eventsmanager.model.Event;
import com.events.eventsmanager.service.EventService;

@RestController
@RequestMapping("/api/events")
public class EventController {

    @Autowired
    private EventService eventService;

    @GetMapping
    public ResponseEntity<List<Event>> getAllEvents() {
        List<Event> events = eventService.getAllEvents();
        return ResponseEntity.ok(events);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getEventById(@PathVariable String id) {
        Optional<Event> event = eventService.getEventById(id);
        if (event.isPresent()) {
            return ResponseEntity.ok(event.get());
        } else {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Event not found");
            return ResponseEntity.status(404).body(error);
        }
    }

    @PostMapping
    public ResponseEntity<?> createEvent(@RequestBody Map<String, String> eventRequest) {
        try {
            String title = eventRequest.get("title");
            String description = eventRequest.get("description");
            String department = eventRequest.get("department");
            String dateStr = eventRequest.get("date");
            String venue = eventRequest.get("venue");

            if (title == null || description == null || department == null || dateStr == null || venue == null) {
                Map<String, String> error = new HashMap<>();
                error.put("error", "All fields are required");
                return ResponseEntity.badRequest().body(error);
            }

            LocalDateTime date = LocalDateTime.parse(dateStr, DateTimeFormatter.ISO_LOCAL_DATE_TIME);
            Event event = new Event(title, description, department, date, venue);
            Event savedEvent = eventService.createEvent(event);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Event created successfully");
            response.put("event", savedEvent);
            return ResponseEntity.status(201).body(response);

        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Invalid date format or other error: " + e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateEvent(@PathVariable String id, @RequestBody Map<String, String> eventRequest) {
        try {
            String title = eventRequest.get("title");
            String description = eventRequest.get("description");
            String department = eventRequest.get("department");
            String dateStr = eventRequest.get("date");
            String venue = eventRequest.get("venue");

            if (title == null || description == null || department == null || dateStr == null || venue == null) {
                Map<String, String> error = new HashMap<>();
                error.put("error", "All fields are required");
                return ResponseEntity.badRequest().body(error);
            }

            LocalDateTime date = LocalDateTime.parse(dateStr, DateTimeFormatter.ISO_LOCAL_DATE_TIME);
            Event eventDetails = new Event(title, description, department, date, venue);

            Event updatedEvent = eventService.updateEvent(id, eventDetails);
            if (updatedEvent != null) {
                Map<String, Object> response = new HashMap<>();
                response.put("success", true);
                response.put("message", "Event updated successfully");
                response.put("event", updatedEvent);
                return ResponseEntity.ok(response);
            } else {
                Map<String, String> error = new HashMap<>();
                error.put("error", "Event not found");
                return ResponseEntity.status(404).body(error);
            }

        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Invalid date format or other error: " + e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteEvent(@PathVariable String id) {
        boolean deleted = eventService.deleteEvent(id);
        if (deleted) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Event deleted successfully");
            return ResponseEntity.ok(response);
        } else {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Event not found");
            return ResponseEntity.status(404).body(error);
        }
    }
}