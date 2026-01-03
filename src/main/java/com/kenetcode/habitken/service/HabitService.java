package com.kenetcode.habitken.service;

import com.kenetcode.habitken.dto.HabitRequestDTO;
import com.kenetcode.habitken.model.Habit;
import com.kenetcode.habitken.repository.HabitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class HabitService {

    private HabitRepository habitRepository;

    @Autowired
    HabitService(HabitRepository habitRepository) {
        this.habitRepository = habitRepository;
    }

    public Habit convertToEntity(HabitRequestDTO dto) {
        Habit habit = new Habit();
        habit.setName(dto.getName());
        habit.setDescription(dto.getDescription());
        habit.setCategory(dto.getCategory());
        habit.setFrequency(dto.getFrequency());
        habit.setUnit(dto.getUnit());
        habit.setTarget_value(dto.getTarget_value());
        habit.setStart_date(dto.getStart_date());
        habit.setEnd_date(dto.getEnd_date());
        return habit;
    }
}