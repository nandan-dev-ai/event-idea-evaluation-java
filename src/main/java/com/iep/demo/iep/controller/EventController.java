package com.iep.demo.iep.controller;

import com.iep.demo.iep.entity.Event;
import com.iep.demo.iep.service.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Map;
import java.util.HashMap;

@CrossOrigin
@RestController
@RequestMapping("/api/event")
@Component
public class EventController {
    @Autowired
    EventService eventService;

    private static final Logger logger = LoggerFactory.getLogger(EventController.class);

    @GetMapping("/list")
    public ResponseEntity<List<Event>> getEvents(){
        return ResponseEntity.status(HttpStatus.OK).body(this.eventService.getEventList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getEventById(@PathVariable Integer id) {
        try{
            Event event = this.eventService.getEventDetails(id);
            if (event == null) {
                Map<String, Object> err = new HashMap<>();
                err.put("error", "Event not found");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(err);
            }
            return ResponseEntity.status(HttpStatus.OK).body(event);
        }catch (Exception e) {
            logger.error("Failed to get event by id: " + id, e);
            Map<String, Object> err = new HashMap<>();
            err.put("error", "Failed to get event");
            err.put("details", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(err);
        }
    }

    @PostMapping("/add-event")
    public ResponseEntity<Map<String, Object>> addEvent(@RequestBody Event event){
        try {
            this.eventService.addEvent(event);
            Map<String, Object> resp = new HashMap<>();
            resp.put("message", "Event added successfully");
            resp.put("event", event);
            return ResponseEntity.status(HttpStatus.CREATED).body(resp);
        } catch (Exception e) {
            logger.error("Failed to add event", e);
            Map<String, Object> err = new HashMap<>();
            err.put("error", "Failed to add event");
            err.put("details", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(err);
        }
    }

}
