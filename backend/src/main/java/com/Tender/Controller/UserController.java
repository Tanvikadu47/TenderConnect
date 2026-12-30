package com.Tender.Controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Tender.Dtos.ErrorResponse;
import com.Tender.Dtos.ProfileRequest;
import com.Tender.Dtos.ProfileResponse;
import com.Tender.Dtos.UpdateProfileRequest;
import com.Tender.Entites.User;
import com.Tender.Entites.Enums.AccountStatus;
import com.Tender.Service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserController {

	private final UserService userservice;

	@GetMapping("/{userId}")
	public ResponseEntity<?> getProfile(@PathVariable Long userId) {

		try {
			return ResponseEntity.ok(userservice.getProfile(userId));
		} catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(new ErrorResponse(LocalDateTime.now(), e.getMessage()));
		}
	}

	@GetMapping
	public List<User> findAllUsers() {
		return userservice.findAll();
	}

	@PostMapping("/add")
	public ResponseEntity<?> addUser(@RequestBody ProfileRequest req) {
		try {
			return ResponseEntity.status(HttpStatus.CREATED).body(userservice.createUser(req));
		} catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(new ErrorResponse(LocalDateTime.now(), e.getMessage()));
		}
	}

	@PutMapping("/Update")
	public ResponseEntity<?> updateMyProfile(@RequestParam String email, @RequestBody UpdateProfileRequest update) {
		try {
			return ResponseEntity.ok(userservice.updateMyProfile(email, update));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body(new ErrorResponse(LocalDateTime.now(), e.getMessage()));
		}
	}

	@PatchMapping("/{userId}/account-status")
	public ResponseEntity<?> updateStatus(@PathVariable Long userId,
	                                           @RequestParam AccountStatus accountStatus) {
	    int rows = userservice.updateAccountStatus(userId, accountStatus);

	    if (rows == 0) {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
	    }
	    return ResponseEntity.ok("Account status updated");
	}
	
	@DeleteMapping("/delete/{id}")
	void deleteById(Long id) {
		userservice.deleteById(id);
	}

}