package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;


import com.examly.springapp.model.Warehouse;

import com.examly.springapp.service.WarehouseService;
import java.util.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
@RestController
@RequestMapping("/api/warehouses")
public class WarehouseController {
   private WarehouseService warehouseService;
   public WarehouseController(WarehouseService warehouseService){
    this.warehouseService=warehouseService;
   }
    @GetMapping
    public ResponseEntity<List<Warehouse>>getAllWarehouse(){
      List<Warehouse> warehouse=warehouseService.getAllWarehouse();
      if(warehouse==null||warehouse.isEmpty()){
          return ResponseEntity.noContent().build();
      }
      return ResponseEntity.ok(warehouse);
  }
  @PostMapping
  public ResponseEntity<Warehouse> createWarehouse(
          @RequestBody(required = false) Warehouse warehouse) {

      if (warehouse == null) {
          return ResponseEntity.badRequest().build(); // 400
      }

      Warehouse savedWarehouse = warehouseService.addWarehouse(warehouse);
      return new ResponseEntity<>(savedWarehouse, HttpStatus.CREATED); // 201
  }
  @GetMapping("/{id}")
  public ResponseEntity<Warehouse> getWarehouseById(@PathVariable Long id) {
      Warehouse warehouse = warehouseService.getWarehouseById(id);
      if (warehouse == null) {
          return ResponseEntity.notFound().build();
      }
      return ResponseEntity.ok(warehouse);
  }
     @PutMapping("/{id}")
public ResponseEntity<Warehouse> updateWarehouse( @PathVariable("id") Long warehouseId, @RequestBody Warehouse warehouse) {
            Warehouse updatedWarehouse=warehouseService.updateWarehouseById(warehouseId, warehouse);
            if(updatedWarehouse==null){
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok(updatedWarehouse);


}

    @GetMapping("/location/{location}/name/{name}")
public ResponseEntity<?> getWarehousesByLocationAndName(
        @PathVariable String location,
        @PathVariable String name) {

    List<Warehouse> warehouses =
            warehouseService.getWarehousesByLocationAndName(location, name);

    if (warehouses == null || warehouses.isEmpty()) {
        return ResponseEntity.noContent().build();
    }

    return ResponseEntity.ok(warehouses);
}
    @GetMapping("/location/{location}")
public ResponseEntity<?> getWarehouseByLocation(@PathVariable String location) {

    List<Warehouse> warehouses =
            warehouseService.getWarehouseByLocation(location);

    if (warehouses == null || warehouses.isEmpty()) {
        return ResponseEntity
                .status(HttpStatus.NO_CONTENT)
                .body("No warehouses found at location: " + location);
    }

    return ResponseEntity.ok(warehouses);
}


}
