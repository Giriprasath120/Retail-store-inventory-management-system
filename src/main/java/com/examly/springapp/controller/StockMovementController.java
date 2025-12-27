package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.StockMovement;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
@RestController
@RequestMapping("/api/stock-movements")
public class StockMovementController {
    @GetMapping("/{id}")
    public ResponseEntity<StockMovement>getStockMovements(@PathVariable StockMovement stockMovement){
        return ResponseEntity.notFound().build();
    }
}
