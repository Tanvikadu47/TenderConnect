package com.Tender.Entites;

import java.time.LocalDateTime;

import com.Tender.Entites.Enums.ComplaintStatus;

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
@Table(name = "Complaints")
@NoArgsConstructor
@ToString
@Getter
@Setter
@AllArgsConstructor
public class Complaint {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long cId;
	private String description;
	@Enumerated(EnumType.STRING)
	private ComplaintStatus complaintStatus;
	private Boolean verifiedFlag;
	private String evidencePath;
	private LocalDateTime createdAt;

	@ManyToOne
	@JoinColumn(name = "citizen_id")
	private User citizen;
	@ManyToOne
	@JoinColumn(name = "project_id")
	private Project project;
}
