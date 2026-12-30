package com.Tender.Dtos;

import java.time.LocalDate;

import com.Tender.Entites.Enums.Status;

import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
public class UpdateTenderRequest {
	private String title;
	private String description;
	private String department;
	private String location;
	private double estimatedCost;
	private double tenderFee;
	private LocalDate publishDate;
	private LocalDate bidDeadline;
//	private Status status;
}
