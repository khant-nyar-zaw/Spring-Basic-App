package org.customercrud.app.controller;

import org.customercrud.app.dto.CustomerDTO;
import org.customercrud.app.service.CustomerService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api")
public class CustomerController {

    private final CustomerService service;

    public CustomerController(CustomerService service) {
        this.service = service;
    }

    @GetMapping("/customer")
    public ResponseEntity<List<CustomerDTO>> getAllCustomers() {
        return ResponseEntity.status(HttpStatus.OK).body(service.getAllCustomer());
    }

    @GetMapping("customer/id/{id}")
    public ResponseEntity<CustomerDTO> getCustomerById(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK).body(service.getCustomerById(id));
    }

    @GetMapping("/customer/name/{name}")
    public ResponseEntity<List<CustomerDTO>> getCustomerByName(@PathVariable String name) {
        return ResponseEntity.status(HttpStatus.OK).body(service.getCustomerByName(name));
    }

    @GetMapping("/customer/mobile/{mobile}")
    public ResponseEntity<List<CustomerDTO>> getCustomerByMobile(@PathVariable String mobile) {
        return ResponseEntity.status(HttpStatus.OK).body(service.getCustomerByMobile(mobile));
    }

    @GetMapping("/customer/date")
    public ResponseEntity<List<CustomerDTO>> getCustomerByDate(@RequestParam("start") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,

                                                               @RequestParam("end") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end) {
        return ResponseEntity.ok(service.getCustomerByDate(start, end));
    }


    @PostMapping("/register")
    public ResponseEntity registerCustomer(@RequestBody CustomerDTO customerDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.registerCustomer(customerDTO));
    }

    @PutMapping("update/{id}")
    public ResponseEntity<CustomerDTO> updateCustomer(@PathVariable Long id, @RequestBody CustomerDTO newCustomerInfo) {
        return ResponseEntity.status(HttpStatus.OK).body(service.updateCustomer(id, newCustomerInfo));
    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable Long id) {

        service.deleteCustomer(id);
        return ResponseEntity.ok().build();
    }
}


