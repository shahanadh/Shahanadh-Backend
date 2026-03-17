package com.planitevent.ems.controller;

import com.planitevent.ems.model.EmsEvent;
import com.planitevent.ems.service.EmsService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api")

public class EmsController {

    @Autowired
    private EmsService emsService;

    // Create Event
    @PostMapping("/planner/event")
    public EmsEvent createEvent(@RequestBody EmsEvent event,
                                @RequestParam Long plannerId) {

        return emsService.createEvent(event, plannerId);
    }

    // Update Event
    @PutMapping("/planner/event/{id}")
    public EmsEvent updateEvent(@PathVariable Long id,
                                @RequestBody EmsEvent event) {

        return emsService.updateEvent(id, event);
    }

    // Get Events by Planner
    @GetMapping("/planner/events")
    public List<EmsEvent> getEventsByPlanner(@RequestParam Long plannerId) {

        return emsService.getEventsByPlanner(plannerId);
    }

    // Get All Events
    @GetMapping("/events")
    public List<EmsEvent> getAllEvents() {

        return emsService.getAllEvents();
    }
}