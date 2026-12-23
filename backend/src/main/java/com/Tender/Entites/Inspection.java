package com.Tender.Entites;

import java.time.LocalDate;

import com.Tender.Entites.Enums.InspectionStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "Inspections")
@NoArgsConstructor
@ToString
@Getter
@Setter
@AllArgsConstructor
public class Inspection {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long iId;
	private LocalDate inspectionDate;
	private Double qualityScore;

	private String remarks;
	@Enumerated(EnumType.STRING)
	private InspectionStatus inspectionStatus;
	private String reportPath;

	@ManyToOne
	@JoinColumn(name = "engineer_id")
	private User engineer;

	@ManyToOne
	@JoinColumn(name = "project_id")
	private Project project;
}
