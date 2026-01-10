package org.customercrud.app.service;

import org.customercrud.app.customer.Customer;
import org.customercrud.app.dto.CustomerDTO;
import org.customercrud.app.exceptions.CustomerNotFoundException;
import org.customercrud.app.mapper.CustomerMapper;
import org.customercrud.app.repository.CustomerRepository;
import org.customercrud.app.repository.RoleRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class CustomerServiceImpl implements CustomerService {
    private static final Logger log =
            LoggerFactory.getLogger(CustomerServiceImpl.class);
    private final CustomerRepository repository;
    private final CustomerMapper mapper;

    public CustomerServiceImpl(CustomerRepository repository, CustomerMapper mapper, PasswordEncoder encoder, RoleRepository roleRepository) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public List<CustomerDTO> getAllCustomer() {
        List<Customer> customerList = repository.findAllByOrderByNameAsc();
        List<CustomerDTO> dtoList = new ArrayList<>();
        for (Customer customer : customerList) {
            CustomerDTO dto = mapper.entityToDTO(customer);
            dtoList.add(dto);
        }
        return dtoList;
    }

    public CustomerDTO getCustomerById(Long id) {
        Customer customer = repository.findById(id).orElseThrow(() -> new CustomerNotFoundException());
        return mapper.entityToDTO(customer);
    }

    @Override
    public List<CustomerDTO> getCustomerByName(String name) {
        List<Customer> customerList = repository.findByName(name);
        if (customerList == null || customerList.isEmpty()) {
            throw new CustomerNotFoundException();
        }
        List<CustomerDTO> dtoList = new ArrayList<>();
        for (Customer customer : customerList) {
            CustomerDTO dto = mapper.entityToDTO(customer);
            dtoList.add(dto);
        }
        return dtoList;
    }

    @Override
    public List<CustomerDTO> getCustomerByMobile(String mobile) {
        List<Customer> customerList = repository.findByMobile(mobile);
        if (customerList == null || customerList.isEmpty()) {
            throw new CustomerNotFoundException();
        }
        List<CustomerDTO> dtoList = new ArrayList<>();
        for (Customer customer : customerList) {
            CustomerDTO dto = mapper.entityToDTO(customer);
            dtoList.add(dto);
        }
        return dtoList;
    }

    @Override
    public List<CustomerDTO> getCustomerByDate(LocalDate start, LocalDate end) {
        List<Customer> customerList = repository.findByDate(start, end);
        if (customerList == null || customerList.isEmpty()) {
            throw new CustomerNotFoundException();
        }
        List<CustomerDTO> dtoList = new ArrayList<>();
        for (Customer customer : customerList) {
            CustomerDTO dto = mapper.entityToDTO(customer);
            dtoList.add(dto);
        }
        return dtoList;
    }

    public CustomerDTO registerCustomer(CustomerDTO customerDTO) {
        Customer customer = mapper.DtoToEntity(customerDTO);
        customer.setCreatedAt(LocalDateTime.now());
        repository.save(customer);
        log.info("Customer registered: customerId={}, name={}",
                customer.getId(), customer.getName());
        return mapper.entityToDTO(customer);
    }

    public CustomerDTO updateCustomer(Long id, CustomerDTO dto) {
        Customer customer = repository.findById(id).orElseThrow(() -> new CustomerNotFoundException());
        customer.setUpdatedAt(LocalDateTime.now());
        repository.save(mapper.updateMapper(customer, dto));
        return mapper.entityToDTO(customer);
    }

    public void deleteCustomer(Long id) {
        Customer customer = repository.findById(id).orElseThrow(() -> new CustomerNotFoundException());
        repository.delete(customer);
        log.info("Customer Deleted: customerId={}, name={}",
                customer.getId(), customer.getName());
    }
}
