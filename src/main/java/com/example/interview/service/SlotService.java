package com.example.interview.service;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.interview.repository.SlotRepository;
import com.example.interview.entity.InterviewSlot;

@Service
public class SlotService {
 private final SlotRepository repo;
 public SlotService(SlotRepository repo){this.repo=repo;}

 @Transactional
 public InterviewSlot book(Long id){
  InterviewSlot slot = repo.findById(id).orElseThrow();
  if(slot.isBooked()) throw new RuntimeException("Already booked");
  slot.setBooked(true);
  return repo.save(slot);
 }
}