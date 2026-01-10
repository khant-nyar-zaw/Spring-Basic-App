package org.customercrud.app.service;

import org.customercrud.app.dto.UserDTO;
import org.springframework.stereotype.Service;

@Service
public interface UserService {
    void registerCustomer(UserDTO userDTO);
}
