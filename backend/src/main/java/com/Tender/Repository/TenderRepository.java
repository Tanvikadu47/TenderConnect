package com.Tender.Repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import com.Tender.Entites.Tender;
import com.Tender.Entites.Enums.Status;

public interface TenderRepository extends JpaRepository<Tender, Long> {
	List<Tender> findAll();

	@Transactional
	@Modifying
	@Query("""
			UPDATE Tender t SET
			t.title = :title,
			t.description = :description,
			t.department = :department,
			t.location = :location,
			t.estimatedCost = :estimatedCost,
			t.tenderFee = :tenderFee,
			t.bidDeadline = :bidDeadline
			WHERE t.tenderId = :id AND t.status = :status
			""")
	int updateTender(Long id, String title, String description, String department, String location,
			double estimatedCost, double tenderFee, LocalDate bidDeadline, Status status);

	@Transactional
	@Modifying(clearAutomatically = true)
	@Query("""
	        UPDATE Tender t SET t.status = :status
	        WHERE t.tenderId = :tenderId
	        """)
	int updateTenderStatus(Long tenderId, Status status);
	 void deleteById(Long id);
}
