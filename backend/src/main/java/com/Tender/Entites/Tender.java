package com.Tender.Entites;

import java.time.LocalDate;

import com.Tender.Entites.Enums.Status;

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
@Table(name = "Tender")
@NoArgsConstructor
@Getter
@Setter
@ToString
@AllArgsConstructor
public class Tender {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long tenderId;
	private String title;
	private String description;
	private String department;
	private String location;
	private double estimatedCost;
	private double tenderFee;
	private LocalDate publishDate;
	private LocalDate bidDeadline;
	@Enumerated(EnumType.STRING)
	private Status status;
	@ManyToOne
	@JoinColumn(name="creater_id")
	private User creator;
	
	

}
