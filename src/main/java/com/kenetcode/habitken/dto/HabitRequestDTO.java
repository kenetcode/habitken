package com.kenetcode.habitken.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class HabitRequestDTO {
    private String name;
    private String description;
    private String category;
    private Integer frequency;
    private String unit;
    private Integer target_value;
    private LocalDate start_date;
    private LocalDate end_date;
}
