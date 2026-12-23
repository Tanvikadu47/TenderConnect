package com.Tender.Entites;

import java.time.LocalDate;

import com.Tender.Entites.Enums.ProgressStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "Project")
@NoArgsConstructor
@ToString
@Getter
@Setter
@AllArgsConstructor
public class Project {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long pId;
	private Double awardedAmount;
	private LocalDate startDate;
	private LocalDate endDate;
	@Enumerated(EnumType.STRING)
	private ProgressStatus progressStatus;
	private LocalDate completionDate;
	@OneToOne
	@JoinColumn(name = "tender_id")
	private Tender tender;
	@ManyToOne
	@JoinColumn(name = "contractor_id")
	private User contractor;
}
//fs
