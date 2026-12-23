package com.Tender.Entites;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.Tender.Entites.Enums.BidStatus;
import com.Tender.Entites.Enums.TechnicalStatus;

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
@Table(name = "Bids")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Bid {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long bidId;
	private Double quotedAmount;
	@Enumerated(EnumType.STRING)
	private TechnicalStatus technicalStatus;
	@Enumerated(EnumType.STRING)
	private BidStatus bidStatus;
	private LocalDateTime submittedAt;
	@ManyToOne
	@JoinColumn(name = "tender_id")
	private Tender tender;
	@ManyToOne
	@JoinColumn(name = "contractor_id")
	private User contractor;
}
//tanvi