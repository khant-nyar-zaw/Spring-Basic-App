package org.customercrud.app.service;

import org.customercrud.app.dto.CustomerDTO;
import java.time.LocalDate;
import java.util.List;

public interface CustomerService {
    List<CustomerDTO> getAllCustomer();

    List<CustomerDTO> getCustomerByName(String name);

    CustomerDTO getCustomerById(Long id);

    List<CustomerDTO> getCustomerByMobile(String mobile);

    List<CustomerDTO> getCustomerByDate(LocalDate start, LocalDate end);

    CustomerDTO registerCustomer(CustomerDTO customerDTO);

    CustomerDTO updateCustomer(Long id, CustomerDTO dto);

    void deleteCustomer(Long id);
}