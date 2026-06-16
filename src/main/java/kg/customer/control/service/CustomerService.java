package kg.customer.control.service;

import kg.customer.control.model.dto.CreateCustomerDto;
import kg.customer.control.model.dto.RenameCustomerDto;
import kg.customer.control.model.entity.Customer;

import java.util.List;

public interface CustomerService {

    Customer createCustomer(CreateCustomerDto dto);

    List<Customer> getAllCustomers();

    Customer getCustomerById(Long customerId);

    List<Customer> getFilteredCustomers(String name, Integer age);

    void renameCustomer(RenameCustomerDto renameCustomerDto);

    void deleteCustomer(Long customerId);

}
