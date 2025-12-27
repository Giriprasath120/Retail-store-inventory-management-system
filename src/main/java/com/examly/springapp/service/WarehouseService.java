package com.examly.springapp.service;
import com.examly.springapp.model.Warehouse;
import com.examly.springapp.repository.WarehouseRepo;
import java.util.*;

import org.springframework.stereotype.Service;
@Service
public class WarehouseService {
    private WarehouseRepo warehouseRepo;
    public WarehouseService(WarehouseRepo warehouseRepo){
        this.warehouseRepo=warehouseRepo;
    }
    public Warehouse addWarehouse(Warehouse warehouse){
        return warehouseRepo.save(warehouse);
    }
    public List<Warehouse>getAllWarehouse(){
        return warehouseRepo.findAll();
    }
    public Warehouse getWarehouseById(Long warehouseId){
        return warehouseRepo.findById(warehouseId).orElse(null);
    }
    public Warehouse updateWarehouseById(Long warehouseId,Warehouse updatedWarehouse){
        Warehouse existingWarehouse=warehouseRepo.findById(warehouseId).orElse(null);
        if(existingWarehouse== null){
            return null;
        }
        
        existingWarehouse.setName(updatedWarehouse.getName());
        existingWarehouse.setLocation(updatedWarehouse.getLocation());
        


        return warehouseRepo.save(existingWarehouse);
    
    }
    public List<Warehouse>getWarehouseByLocation(String location){
        return warehouseRepo.findByLocation(location);
    } 
    public List<Warehouse> getWarehousesByLocationAndName(
        String location, String name) {

    return warehouseRepo.findByLocationAndName(location, name);
}

  

}
