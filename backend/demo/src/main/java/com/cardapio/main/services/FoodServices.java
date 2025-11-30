package com.cardapio.main.services;

import com.cardapio.main.modules.Food;
import com.cardapio.main.repository.IFoodRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class FoodServices {

    @Autowired
    private IFoodRepository repository;

    public List<Food> getAll() {
        return repository.findAll();
    }
    public Food register(@Valid Food food) {
        return repository.save(food);
    }
    public void delete(@Valid Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException();
        }

        repository.deleteById(id);
    }

    public Food update(Long id, Food updatedFoodData) {

        Food existingFood = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Receita não encontrada com o ID: " + id
                )
        );

        existingFood.setName(updatedFoodData.getName());
        existingFood.setDescription(updatedFoodData.getDescription());
        existingFood.setImageUrl(updatedFoodData.getImageUrl());
        existingFood.setPrice(updatedFoodData.getPrice());

        return repository.save(existingFood);
    }

}
