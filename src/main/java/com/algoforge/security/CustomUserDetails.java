package com.algoforge.security;

import java.util.Collection;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.algoforge.entities.User;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public class CustomUserDetails implements UserDetails {
	private final User details;

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		return List.of(new SimpleGrantedAuthority(details.getRole().name()));
	}

	@Override
	public @Nullable String getPassword() {
		return details.getPassword();
	}

	@Override
	public String getUsername() {
		return details.getEmail();
	}

	@Override
	public String toString() {
		return "CustomUserDetails [details=" + details + "]";
	}
}
