package com.Tender.Dtos;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TenderCreateDto {

    private String title;
    private String description;
    private String department;
    private String location;
    private double estimatedCost;
    private double tenderFee;
    private LocalDate bidDeadline;
}