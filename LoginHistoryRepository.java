package com.registration.registration.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.registration.registration.entity.LoginHistory;

public interface LoginHistoryRepository   extends JpaRepository<LoginHistory,Long>{
	
	

    List<LoginHistory> findByUsername(String username);

}
