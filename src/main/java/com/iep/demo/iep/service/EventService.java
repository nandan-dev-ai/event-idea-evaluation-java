package com.iep.demo.iep.service;

import com.iep.demo.iep.entity.Event;
import com.iep.demo.iep.repository.EventRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventService {
    @Autowired
    EventRepo eventRepo;

    public List<Event> getEventList() {
        return this.eventRepo.findAll();
    }

    public Event addEvent(Event event) {
        Event eventInfo = this.eventRepo.findByTitle(event.getTitle());
        if(eventInfo != null && eventInfo.getTitle().equals(event.getTitle())) {
            throw new RuntimeException("Event with the same title already exists");
        }
        return this.eventRepo.save(event);
    }

    public Event getEventDetails(Integer id) {
        return this.eventRepo.findById(id).orElse(null);
    }
}
