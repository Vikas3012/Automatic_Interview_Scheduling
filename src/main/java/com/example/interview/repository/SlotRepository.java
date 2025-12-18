package com.example.interview.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.interview.entity.InterviewSlot;

public interface SlotRepository extends JpaRepository<InterviewSlot,Long>{}