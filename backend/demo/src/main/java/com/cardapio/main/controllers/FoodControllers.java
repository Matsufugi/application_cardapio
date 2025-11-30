package com.cardapio.main.controllers;

import com.cardapio.main.modules.Food;
import com.cardapio.main.services.FoodServices;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("food")
@CrossOrigin(origins = "http://localhost:3300")
public class FoodControllers {

    @Autowired
    private FoodServices service;

    @GetMapping
    public ResponseEntity<List<Food>> getAll() {
        List<Food> allFoods = service.getAll();
        return ResponseEntity.ok(allFoods);
    }

    @PostMapping
    public ResponseEntity<Food> registerFood(@RequestBody @Valid Food food) {
        Food registerFood = service.register(food);
        return ResponseEntity.status(HttpStatus.CREATED).body(registerFood);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFood(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Food> updateFood(@PathVariable Long id, @RequestBody @Valid Food food) {
        Food updatedFood = service.update(id, food);
        return ResponseEntity.ok(updatedFood);
    }
}
