package com.Tender.Entites;

import java.time.LocalDate;

import com.Tender.Entites.Enums.ApprovalStatus;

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
@Table(name = "ChangeRequests")
@NoArgsConstructor
@ToString
@Getter
@Setter
@AllArgsConstructor
public class ChangeRequest {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long changeId;
	private String reason;
	private Double requestedAmount;
	private Double approvedAmount;
	@Enumerated(EnumType.STRING)
	private ApprovalStatus approvalStatus;
	private LocalDate decisionDate;
	@ManyToOne
	@JoinColumn(name = "requester_id")
	private User requester;
	@ManyToOne
	@JoinColumn(name = "project_id")
	private Project project;
}
