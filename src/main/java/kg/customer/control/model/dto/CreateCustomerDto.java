package kg.customer.control.model.dto;

import java.util.List;

public record CreateCustomerDto(
        String name,
        Integer age,
        List<PetDto> petDtos
) {

    public record PetDto(
            String name,
            String breed
    ){
    }

}
