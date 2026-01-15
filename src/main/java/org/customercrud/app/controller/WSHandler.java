package org.customercrud.app.controller;

import com.customer.customer.GetCustomerByIdRequest;
import com.customer.customer.GetCustomerByIdResponse;
import jakarta.xml.bind.Element;
import org.customercrud.app.dto.CustomerDTO;
import org.customercrud.app.service.CustomerService;
import org.springframework.ws.config.annotation.EnableWs;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

@Endpoint
public class WSHandler {
        private final CustomerService service;

    public WSHandler(CustomerService service) {
        this.service = service;
    }

    @PayloadRoot(namespace = "http://customer.com/customer",localPart = "getCustomerByIdRequest")
        @ResponsePayload
        public GetCustomerByIdResponse getCustomerById(@RequestPayload GetCustomerByIdRequest request){
        CustomerDTO dto =
                service.getCustomerById(request.getId());

        GetCustomerByIdResponse response =
                new GetCustomerByIdResponse();

        response.setName(dto.getName());
        response.setMobile(dto.getMobile());
        response.setBankAccount(dto.getBankAccount());
        response.setEmail(dto.getEmail());

        return response;

        }
}
