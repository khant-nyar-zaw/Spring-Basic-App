package org.customercrud.app.mapper;

import org.customercrud.app.customer.Customer;
import org.customercrud.app.customer.User;
import org.customercrud.app.dto.CustomerDTO;
import org.customercrud.app.dto.UserDTO;
import org.springframework.stereotype.Component;


@Component
public class CustomerMapper {

    public CustomerDTO entityToDTO(Customer customer) {
        CustomerDTO dto = new CustomerDTO();
        dto.setEmail(customer.getEmail());
        dto.setMobile(customer.getMobile());
        dto.setName(customer.getName());
        dto.setBankAccount(customer.getBankAccount());
        return dto;
    }

    public Customer DtoToEntity(CustomerDTO dto) {
        Customer customer = new Customer();
        customer.setEmail(dto.getEmail());
        customer.setName(dto.getName());
        customer.setMobile(dto.getMobile());
        customer.setBankAccount(dto.getBankAccount());
        return customer;
    }

    public Customer updateMapper(Customer customer, CustomerDTO dto) {
        if (dto.getEmail() != null) customer.setEmail(dto.getEmail());

        if (dto.getName() != null) customer.setName(dto.getName());

        if (dto.getMobile() != null) customer.setMobile(dto.getMobile());

        if (dto.getBankAccount() != null) customer.setBankAccount(dto.getBankAccount());
        return customer;

    }

    public User userDTOToEntity(UserDTO userDTO) {
        User user = new User();
        user.setName(userDTO.getName());
        user.setUsername(userDTO.getUsername());
        user.setPassword(userDTO.getPassword());
        return user;
    }
}
