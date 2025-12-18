package com.vetri.jobtracker.service;


import com.vetri.jobtracker.dto.RegisterRequestDTO;
import com.vetri.jobtracker.entity.User;

public interface UserService {

    void register(RegisterRequestDTO request);

}
