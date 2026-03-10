package com.choccata.microservices.customer_microservice.serviceImpl;

import java.util.Optional;
import java.util.UUID;

import jakarta.transaction.Transactional;

import org.springframework.stereotype.Service;

import com.choccata.microservices.customer_microservice.dto.CustomerRequest;
import com.choccata.microservices.customer_microservice.dto.CustomerResponse;
import com.choccata.microservices.customer_microservice.entity.Customer;
import com.choccata.microservices.customer_microservice.exception.BusinessException;
import com.choccata.microservices.customer_microservice.exception.enums.BusinessExceptionReason;
import com.choccata.microservices.customer_microservice.mapper.CustomerMapper;
import com.choccata.microservices.customer_microservice.repository.CustomerRepository;
import com.choccata.microservices.customer_microservice.service.CustomerService;

@Service
public class CustomerServiceImpl implements CustomerService {
    private  final CustomerRepository customerRepository;
    private  final CustomerMapper customerMapper;

    public CustomerServiceImpl(CustomerRepository customerRepository, CustomerMapper customerMapper) {
        this.customerRepository = customerRepository;
        this.customerMapper = customerMapper;
    }
    @Transactional
    @Override
    public CustomerResponse createCustomer(CustomerRequest customerRequest){
        if (this.customerRepository.existsByEmail(customerRequest.getMail())) {
            throw new BusinessException(BusinessExceptionReason.CLIENT_WITH_EMAIL_EXITS, customerRequest.getMail());
        }
        if (this.customerRepository.existsByDocumentNumber(customerRequest.getDocumentNumber())) {
            throw new BusinessException(BusinessExceptionReason.ENTITY_EXITS, "El cliente con el numero de documento " + customerRequest.getDocumentNumber());
        }
        Customer customer = this.customerRepository.save(this.customerMapper.toEntity(customerRequest));
        return this.customerMapper.toDto(customer);
    }
    @Override
    public CustomerResponse findByEmail(String email){
        Optional<Customer> customerOptional = this.customerRepository.findByEmail(email);
        if(!customerOptional.isPresent())
            throw new BusinessException( BusinessExceptionReason.ENTITY_NOT_FOUND,"El cliente" );
        return this.customerMapper.toDto(customerOptional.get());
    }
    @Override
    public boolean existsById( UUID customerId) {
        return this.customerRepository.existsById(customerId);
    }
    @Override
    public CustomerResponse getById( UUID id){
         Customer customer = this.customerRepository.findById(id)
                .orElseThrow(() -> new BusinessException(
                        BusinessExceptionReason.ENTITY_NOT_FOUND,
                        "el cliente con el id ".concat(id.toString())));
        return customerMapper.toDto(customer);
    }


}
