package com.registration.registration.security;

import java.util.Collection;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.registration.registration.entity.Customer;

public class CustomUserDetails  implements UserDetails {
	
	private Customer customer;
	
	
	public CustomUserDetails (Customer customer) {
	this.customer=customer;}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		// TODO Auto-generated method stub
		return List.of(new SimpleGrantedAuthority("ROLE_" + customer.getRole()));
	}

	@Override
	public @Nullable String getPassword() {
		// TODO Auto-generated method stub
		return customer.getPassword();
	}

	@Override
	public String getUsername() {
		// TODO Auto-generated method stub
		return customer.getEmail();}
		
		   public String getPhone(){
		        return customer.getPhone();
		    }

		    @Override
		    public boolean isAccountNonExpired() { return true; }
		    @Override
		    public boolean isAccountNonLocked() { return true; }
		    @Override
		    public boolean isCredentialsNonExpired() { return true; }
		    @Override
		    public boolean isEnabled() { return true; }
	}


