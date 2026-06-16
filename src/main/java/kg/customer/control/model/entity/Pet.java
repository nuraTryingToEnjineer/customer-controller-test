package kg.customer.control.model.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter
@Setter
@ToString
@NoArgsConstructor
@Table(name = "pets")
public class Pet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String breed;
    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    public Pet(String name, String breed, Customer customer) {
        this.name = name;
        this.breed = breed;
        this.customer = customer;
    }

}
