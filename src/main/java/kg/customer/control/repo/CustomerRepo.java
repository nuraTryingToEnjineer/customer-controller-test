package kg.customer.control.repo;

import jakarta.transaction.Transactional;
import kg.customer.control.model.dto.RenameCustomerDto;
import kg.customer.control.model.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CustomerRepo extends JpaRepository<Customer, Long> {

    List<Customer> findByNameAndAge(String name, Integer age);

    @Modifying
    @Transactional
    @Query(value = """
            update customers set name = :newName 
            where customer_id = :customerId;
            """, nativeQuery = true)
    void renameCustomer(Long customerId, String newName);

}
