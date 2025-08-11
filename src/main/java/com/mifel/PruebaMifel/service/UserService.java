package com.mifel.PruebaMifel.service;

import com.mifel.PruebaMifel.dto.UserRegister;
import com.mifel.PruebaMifel.dto.UserResponse;

public interface UserService {

    UserResponse registrar(UserRegister user);
}
