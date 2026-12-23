package com.Tender.Entites;

import java.time.LocalDate;

import com.Tender.Entites.Enums.PaymentStatus;
import com.Tender.Entites.Enums.PaymentType;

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
@Table(name = "Payments")
@NoArgsConstructor
@ToString
@Getter
@Setter
@AllArgsConstructor
public class Payment {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long payId;
	private Long gatewayTxnId;
	private Double amount;
	@Enumerated(EnumType.STRING)
	private PaymentType paymentType;
	@Enumerated(EnumType.STRING)
	private PaymentStatus paymentStatus;
	@ManyToOne
	@JoinColumn(name = "bid_id")
	private Bid bid;
	private LocalDate paidAt;
	
	
}
