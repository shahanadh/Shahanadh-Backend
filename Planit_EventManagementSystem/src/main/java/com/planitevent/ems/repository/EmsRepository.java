package com.planitevent.ems.repository;

import com.planitevent.ems.model.EmsEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmsRepository extends JpaRepository<EmsEvent, Long> {

    List<EmsEvent> findByPlannerId(Long plannerId);

}