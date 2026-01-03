package com.kenetcode.habitken.controller;

import com.kenetcode.habitken.dto.HabitRequestDTO;
import com.kenetcode.habitken.model.Habit;
import com.kenetcode.habitken.repository.HabitRepository;
import com.kenetcode.habitken.service.HabitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/habits")
public class HabitController {

    private HabitRepository habitRepository;
    private HabitService habitService;

    @Autowired
    HabitController(HabitRepository habitRepository, HabitService habitService) {
        this.habitRepository = habitRepository;
        this.habitService = habitService;
    }

    @PostMapping("/create")
    public ResponseEntity<Habit> createHabit(@RequestBody HabitRequestDTO dto) {
        Habit habit = habitService.convertToEntity(dto);
        habitRepository.save(habit);
        return ResponseEntity.ok().body(habit);
    }
}
