package kg.customer.control.model.dto;

public record RenameCustomerDto(
        Long customerId,
        String newName
) {
}
