package kg.customer.control.service.impl;

import kg.customer.control.model.entity.Pet;
import kg.customer.control.repo.PetRepo;
import kg.customer.control.service.PetService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PetServiceImpl implements PetService {

    private final PetRepo petRepo;

    public PetServiceImpl(PetRepo petRepo) {
        this.petRepo = petRepo;
    }

    @Override
    public List<Pet> getAllPets() {
        return petRepo.findAll();
    }
}
