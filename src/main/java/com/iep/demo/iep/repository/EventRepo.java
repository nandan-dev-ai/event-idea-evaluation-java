package com.iep.demo.iep.repository;

import com.iep.demo.iep.entity.Event;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepo extends JpaRepository<Event, Integer> {
  Event findByTitle(String title);
}
