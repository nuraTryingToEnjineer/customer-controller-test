package kg.customer.control.controller;

import kg.customer.control.model.dto.CreateCustomerDto;
import kg.customer.control.model.dto.RenameCustomerDto;
import kg.customer.control.model.entity.Customer;
import kg.customer.control.service.CustomerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/customer")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping("/all")
    public ResponseEntity<List<Customer>> getAllCustomer() {
        return ResponseEntity.ok(customerService.getAllCustomers());
    }

    @PostMapping("/register")
    public ResponseEntity<Customer> createCustomer(@RequestBody CreateCustomerDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(customerService.createCustomer(dto));
    }

    @GetMapping("/one-customer/{customerId}")
    public ResponseEntity<Customer> getOneCustomer(@PathVariable Long customerId) {
        return ResponseEntity.ok(customerService.getCustomerById(customerId));
    }

    @GetMapping("/filtered")
    public ResponseEntity<List<Customer>> getFilteredCustomers(@RequestParam String name,
                                                                        @RequestParam Integer age) {
        return ResponseEntity.ok(customerService.getFilteredCustomers(name, age));
    }

    @PutMapping("/rename")
    public ResponseEntity<String> renameCustomer(@RequestBody RenameCustomerDto renameCustomerDto){
        customerService.renameCustomer(renameCustomerDto);
        return ResponseEntity.ok("Customer renamed successfully");
    }

    @DeleteMapping("/delete-one-customer/{customerId}")
    public ResponseEntity<String> deleteOneCustomer(@PathVariable Long customerId){
        customerService.deleteCustomer(customerId);
        return ResponseEntity.ok("Customer was deleted successfully");
    }

}
