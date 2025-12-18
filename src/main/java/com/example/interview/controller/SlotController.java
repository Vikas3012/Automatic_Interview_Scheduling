package com.example.interview.controller;
import org.springframework.web.bind.annotation.*;
import com.example.interview.service.SlotService;
import com.example.interview.entity.InterviewSlot;

@RestController
@RequestMapping("/slots")
public class SlotController {
 private final SlotService service;
 public SlotController(SlotService service){this.service=service;}

 @PostMapping("/{id}/book")
 public InterviewSlot book(@PathVariable Long id){
  return service.book(id);
 }
}