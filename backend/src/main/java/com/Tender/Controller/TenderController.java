package com.Tender.Controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Tender.Dtos.ErrorResponse;
import com.Tender.Dtos.ProfileRequest;
import com.Tender.Dtos.TenderCreateDto;
import com.Tender.Dtos.UpdateTenderRequest;
import com.Tender.Entites.Tender;
import com.Tender.Entites.User;
import com.Tender.Entites.Enums.Status;
import com.Tender.Service.TenderService;
import com.Tender.Service.UserService;

import lombok.RequiredArgsConstructor;
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/tenders")
public class TenderController {
	private final TenderService tenservice;
	
	@PostMapping("/addTender")
	public ResponseEntity<?> addTender(@RequestBody TenderCreateDto req) {
		try {
			return ResponseEntity.status(HttpStatus.CREATED).body(tenservice.createTender(req));
		} catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(new ErrorResponse(LocalDateTime.now(), e.getMessage()));
		}
	}
	@GetMapping
	public List<Tender> findAllTenders() {
		return tenservice.findAll();
	}
	@PutMapping("/Update/{id}")
	public ResponseEntity<?> updateTender(
	        @PathVariable Long id,
	        @RequestBody UpdateTenderRequest update) {

	    try {
	        return ResponseEntity.ok(tenservice.updateTender(id, update));

	    } catch (Exception e) {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND)
	                .body(new ErrorResponse(LocalDateTime.now(), e.getMessage()));
	    }
	}
	@PutMapping("/UpdateStatus/{id}/{status}")
	public ResponseEntity<?> updateTenderStatus(
	        @PathVariable Long id,@PathVariable
	        @RequestBody Status status) {

	    try {
	        return ResponseEntity.ok(tenservice.updateTenderStatus(id, status));

	    } catch (Exception e) {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND)
	                .body(new ErrorResponse(LocalDateTime.now(), e.getMessage()));
	    }
	}
	@DeleteMapping("/delete/{id}")
	void deleteById(Long id) {
		tenservice.deleteById(id);
	}
}
