package com.planitevent.ems.service;

import com.planitevent.ems.model.EmsEvent;
import com.planitevent.ems.repository.EmsRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmsService {

    @Autowired
    private EmsRepository emsRepository;

    // Create Event
    public EmsEvent createEvent(EmsEvent event, Long plannerId) {

        event.setPlannerId(plannerId);

        return emsRepository.save(event);
    }

    // Update Event
    public EmsEvent updateEvent(Long id, EmsEvent event) {

        Optional<EmsEvent> existingEvent = emsRepository.findById(id);

        if(existingEvent.isPresent()) {

            EmsEvent updateEvent = existingEvent.get();

            updateEvent.setTitle(event.getTitle());
            updateEvent.setDate(event.getDate());
            updateEvent.setLocation(event.getLocation());
            updateEvent.setDescription(event.getDescription());
            updateEvent.setStatus(event.getStatus());
            updateEvent.setFeedback(event.getFeedback());

            return emsRepository.save(updateEvent);
        }

        return null;
    }

    // Get Events by Planner
    public List<EmsEvent> getEventsByPlanner(Long plannerId) {

        return emsRepository.findByPlannerId(plannerId);
    }

    // Get All Events
    public List<EmsEvent> getAllEvents() {

        return emsRepository.findAll();
    }

}