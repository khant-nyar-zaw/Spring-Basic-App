package org.customercrud.app.service;

import org.customercrud.app.customer.Role;
import org.customercrud.app.customer.User;
import org.customercrud.app.dto.UserDTO;
import org.customercrud.app.mapper.CustomerMapper;
import org.customercrud.app.repository.RoleRepository;
import org.customercrud.app.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    private final CustomerMapper mapper;
    private final UserRepository repository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder encoder;

    public UserServiceImpl(CustomerMapper mapper, UserRepository repository, RoleRepository roleRepository, PasswordEncoder encoder) {
        this.mapper = mapper;
        this.repository = repository;
        this.roleRepository = roleRepository;
        this.encoder = encoder;
    }

    public void registerCustomer(UserDTO userDTO) {
        User user = mapper.userDTOToEntity(userDTO);
        user.setPassword(encoder.encode(userDTO.getPassword()));
        for (String roleName : userDTO.getRoles()) {
            Role role = roleRepository.findByName(roleName)
                    .orElseThrow(() -> new RuntimeException("Role not found: " + roleName));

            user.getRoles().add(role);
        }
        repository.save(user);
    }
}
