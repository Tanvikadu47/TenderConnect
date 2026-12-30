package com.Tender.ServiceImplementation;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.Tender.Dtos.ProfileRequest;
import com.Tender.Dtos.ProfileResponse;
import com.Tender.Dtos.UpdateProfileRequest;
import com.Tender.Entites.User;
import com.Tender.Entites.Enums.AccountStatus;
import com.Tender.Repository.UserRepository;

import com.Tender.Service.UserService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
@Service
@Transactional
@RequiredArgsConstructor
public class UserServiceImp implements UserService {
	
	  private final UserRepository userrepo;

	  @Override
	  public ProfileResponse getProfile(Long UserId) {
		User user=userrepo.findById(UserId).orElseThrow(()-> new RuntimeException("Id not fund"));
		
		return new ProfileResponse(UserId, user.getName(),user.getEmail(),user.getPhoneNo(),user.getRole(),user.getAccountStatus(),user.getCreatedAt());
	  }

	  @Override
	  public List findAll() {
		// TODO Auto-generated method stub
		  
		return userrepo.findAll() ;
	  }

	  @Override
	  public User createUser(ProfileRequest req) {
	      User u = new User(
	              null,
	              req.name(),
	              req.email(),
	              req.phoneNo(),
	              req.passwordHash(),
	              req.role(),
	              AccountStatus.ACTIVE,
	              LocalDateTime.now());

	        return userrepo.save(u);
	    }

	  @Override
	  public int updateMyProfile(String email, UpdateProfileRequest req) {
		// TODO Auto-generated method stub
		return  userrepo.updateProfile(email, req.getName(), req.getPhone());
	  }

	  @Override
	  public int updateAccountStatus(Long userId, AccountStatus accstatus) {
		// TODO Auto-generated method stub
		return userrepo.UpdateStatus(userId, accstatus);
	  }

	  @Override
	  public void deleteById(Long id) {
		// TODO Auto-generated method stub
		userrepo.deleteById(id);
	  }  

	   

	}
	 
	  
