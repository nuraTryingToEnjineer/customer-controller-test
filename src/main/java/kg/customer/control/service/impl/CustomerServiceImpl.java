package kg.customer.control.service.impl;

import jakarta.transaction.Transactional;
import kg.customer.control.exeption.execptionType.NoCustomerException;
import kg.customer.control.model.dto.CreateCustomerDto;
import kg.customer.control.model.dto.RenameCustomerDto;
import kg.customer.control.model.entity.Customer;
import kg.customer.control.model.entity.Pet;
import kg.customer.control.repo.CustomerRepo;
import kg.customer.control.repo.PetRepo;
import kg.customer.control.service.CustomerService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepo customerRepo;
    private final PetRepo petRepo;

    public CustomerServiceImpl(CustomerRepo customerRepo, PetRepo petRepo) {
        this.customerRepo = customerRepo;
        this.petRepo = petRepo;
    }

    @Override
    @Transactional
    public Customer createCustomer(CreateCustomerDto dto) {
        Customer newCustomer = customerRepo.save(new Customer(dto.name(), dto.age()));
        List<Pet> pets = dto.petDtos().stream().map(petDto -> petRepo.save(new Pet(petDto.name(), petDto.breed(), newCustomer))).toList();
        return new Customer(newCustomer.getCustomerId(), newCustomer.getName(), newCustomer.getAge(), pets);
    }

    @Override
    public List<Customer> getAllCustomers() {
        return customerRepo.findAll();
    }

    @Override
    public Customer getCustomerById(Long customerId) {
        Optional<Customer> customer = customerRepo.findById(customerId);
        if (customer.isEmpty()) {
            throw new NoCustomerException("Customer with id: " + customerId + " wasn't found");
        } else {
            return customer.get();
        }
    }

    @Override
    public List<Customer> getFilteredCustomers(String name, Integer age) {
        return customerRepo.findByNameAndAge(name, age);
    }

    @Override
    public void renameCustomer(RenameCustomerDto renameCustomerDto) {
        customerRepo.renameCustomer(renameCustomerDto.customerId(), renameCustomerDto.newName());
    }

    @Override
    public void deleteCustomer(Long customerId) {
        customerRepo.deleteById(customerId);
    }

}
