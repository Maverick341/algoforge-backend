package com.algoforge.security;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.algoforge.entities.User;
import com.algoforge.repository.UserRespository;

import lombok.RequiredArgsConstructor;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
	private final UserRespository repo;

	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

		User details = repo.findByEmail(email)
				.orElseThrow(() -> new UsernameNotFoundException("User by supplied email doesn't exist!!!!"));
		return new CustomUserDetails(details);
	}

}
