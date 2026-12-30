package com.Tender.Service;

import java.util.List;

import com.Tender.Dtos.ProfileRequest;
import com.Tender.Dtos.ProfileResponse;
import com.Tender.Dtos.UpdateProfileRequest;
import com.Tender.Entites.User;
import com.Tender.Entites.Enums.AccountStatus;

public interface UserService {
	ProfileResponse getProfile(Long userId);
	List<User> findAll();
	User createUser(ProfileRequest req);
	int updateMyProfile(String email, UpdateProfileRequest req);
	int updateAccountStatus(Long UserId,AccountStatus accstatus);
	void deleteById(Long id);
	
}
