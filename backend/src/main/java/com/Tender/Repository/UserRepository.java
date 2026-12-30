
package com.Tender.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import com.Tender.Dtos.ProfileResponse;
import com.Tender.Entites.User;
import com.Tender.Entites.Enums.AccountStatus;

public interface UserRepository extends JpaRepository<User, Long> {
	List<User> findAll();
	Optional<User> findByEmail(String email);
	
	 @Transactional
	    @Modifying
	    @Query("""
	            UPDATE User u set u.name = :name, u.phoneNo = :phone where u.email = :email
	            """)
	    int updateProfile(String email, String name, String phone);
	 
	 @Transactional
	 @Modifying(clearAutomatically = true)
	 @Query("""
	         UPDATE User u set u.accountStatus = :accountStatus where u.userId = :userId
	         """)
	 int UpdateStatus(Long userId, AccountStatus accountStatus);
	 
	 void deleteById(Long id);
}


