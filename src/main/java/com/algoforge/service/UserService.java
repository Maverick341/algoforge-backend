package com.algoforge.service;

import com.algoforge.dtos.AuthReq;
import com.algoforge.dtos.AuthResp;
import com.algoforge.dtos.RegisterReq;

public interface UserService {
    void register(RegisterReq request);

    AuthResp signIn(AuthReq request);
}
