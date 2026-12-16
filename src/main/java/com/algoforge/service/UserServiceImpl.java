package com.algoforge.service;

import com.algoforge.dtos.AuthReq;
import com.algoforge.dtos.AuthResp;
import com.algoforge.dtos.RegisterReq;
import com.algoforge.entities.User;
import com.algoforge.repository.UserRespository;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.algoforge.security.CustomUserDetails;
import com.algoforge.security.JwtUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationCredentialsNotFoundException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final AuthenticationManager authenticationManager;
    private final JwtUtils jwtUtils;
    private final UserRespository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public void register(RegisterReq request) {
        String encodedPassword = passwordEncoder.encode(request.password());
        User user = new User();
        user.setUsername(request.username() == null ? request.email() : request.username());
        user.setFirstName(request.firstName());
        user.setLastName(request.lastName());
        user.setEmail(request.email());
        user.setPassword(encodedPassword);
        userRepository.save(user);
    }

    @Override
    @Transactional
    public AuthResp signIn(AuthReq request) {
        var credentials = UsernamePasswordAuthenticationToken.unauthenticated(request.email(), request.password());
        Authentication authentication = authenticationManager.authenticate(credentials);
        if (!(authentication.getPrincipal() instanceof CustomUserDetails principal)) {
            throw new AuthenticationCredentialsNotFoundException("Authenticated user details are unavailable");
        }
        return new AuthResp(jwtUtils.generateJwt(principal.getDetails()), "Successful authentication!");
    }
}
