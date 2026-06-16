package kg.customer.control.model.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "customers")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long customerId;
    private String name;
    private Integer age;
    @OneToMany(mappedBy = "customer")
    List<Pet> pets;

    public Customer(String name, Integer age) {
        this.name = name;
        this.age = age;
    }

    public Customer(Long id, String name, Integer age, List<Pet> pets) {
        this.customerId = id;
        this.name = name;
        this.age = age;
        this.pets = pets;
    }

}
