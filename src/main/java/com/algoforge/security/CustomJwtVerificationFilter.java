package com.algoforge.security;

import java.io.IOException;
import java.util.List;

import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class CustomJwtVerificationFilter extends OncePerRequestFilter {
	private final JwtUtils jwtUtils;
	
	private final AuthEntryPointJwt authEntryPointJwt;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		try {
			String authHeaderValue = request.getHeader("Authorization");

			if (authHeaderValue != null && authHeaderValue.startsWith("Bearer ")) {
				String jwt = authHeaderValue.substring(7);
				
				if (jwt.isEmpty()) {
                    throw new JwtException("Empty token");
                }

				Claims claims = jwtUtils.verifyJwt(jwt);
				
				Long userId =
	                    claims.get("user_id", Long.class);

	                String role =
	                    claims.get("user_role", String.class);
				
				if (userId == null ||
                        role == null || role.isBlank()) {

                    throw new JwtException(
                        "Missing required claims"
                    );
                }
				JwtDTO dto = new JwtDTO(userId, role);

				UsernamePasswordAuthenticationToken token = new UsernamePasswordAuthenticationToken(dto, null,
						List.of(new SimpleGrantedAuthority(dto.role())));

				SecurityContextHolder.getContext().setAuthentication(token);
			}
			filterChain.doFilter(request, response);
		} catch (JwtException e) {
			SecurityContextHolder.clearContext();

            authEntryPointJwt.commence(
                request,
                response,
                new BadCredentialsException(
                    "Invalid bearer token", e
                )
            );
            
            return;
		}

	}

}
