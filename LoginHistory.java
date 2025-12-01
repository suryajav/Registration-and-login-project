package com.registration.registration.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "loginhistory")


public class LoginHistory {
	
	
	
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private String username;  // email or phone
	    private LocalDateTime loginTime;
		public LoginHistory() {
			super();
			// TODO Auto-generated constructor stub
		}
		public LoginHistory(Long id, String username, LocalDateTime loginTime) {
			super();
			this.id = id;
			this.username = username;
			this.loginTime = loginTime;
		}
		public Long getId() {
			return id;
		}
		public void setId(Long id) {
			this.id = id;
		}
		public String getUsername() {
			return username;
		}
		public void setUsername(String username) {
			this.username = username;
		}
		public LocalDateTime getLoginTime() {
			return loginTime;
		}
		public void setLoginTime(LocalDateTime loginTime) {
			this.loginTime = loginTime;
		}

}
