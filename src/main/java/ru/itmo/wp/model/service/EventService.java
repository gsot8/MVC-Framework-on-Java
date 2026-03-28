package ru.itmo.wp.model.service;

import ru.itmo.wp.model.domain.Event;
import ru.itmo.wp.model.domain.User;
import ru.itmo.wp.model.repository.impl.EventRepository;

public class EventService {
    private final EventRepository eventRepository = new EventRepository();

    public void addEvent(Event.Type type, User user){
        Event event = new Event();
        eventRepository.save(event, type, user);
    }
}
