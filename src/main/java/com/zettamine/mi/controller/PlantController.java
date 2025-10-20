package com.zettamine.mi.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.zettamine.mi.constants.AppConstants;
import com.zettamine.mi.entities.Plant;
import com.zettamine.mi.entities.Vendor;
import com.zettamine.mi.service.PlantService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/plant")
public class PlantController {
	
	private static final Logger LOGGER = LoggerFactory.getLogger(PlantController.class);
	 
	  private PlantService plantService;
	
	  public PlantController(PlantService plantService) {
		  
		this.plantService = plantService;
	}
	  
	                
	  
	    @PostMapping("/save")
	    public ResponseEntity<?> savePlant(@Valid @RequestBody Plant plant) {
	        boolean idExists = plantService.existsById(plant.getPlantId());
	        boolean nameExists = plantService.existsByName(plant.getPlantName());

	        if (nameExists) {
	        	return new ResponseEntity<>("Plant with name " + plant.getPlantName() + " already exists!", HttpStatus.CONFLICT);
	        } else if (idExists) {
	        	return new ResponseEntity<>("Plant with id " + plant.getPlantId() + " already exists!", HttpStatus.CONFLICT);	        } 
	        else {
	            plantService.save(plant);
	            return new ResponseEntity<>("Plant saved successfully!!", HttpStatus.OK);
	        }
	    }
	  
	     
	     @GetMapping("/All")
	 	public ResponseEntity<List<Plant>> viewPlants() {
	 		LOGGER.info("inside view plants  method");

	 		  List<Plant> plant = plantService.findByActions();   
	 		  
	 		  return new ResponseEntity<>(plant, HttpStatus.OK);
	 		  
	 	}
	     
	     
	     @GetMapping("/{plantId}")
	     public ResponseEntity<?> getVendorById(@PathVariable("plantId") String plantId) {
	         LOGGER.info("Inside get vendor by ID method()");
	         Plant plant = plantService.getPlantById(plantId);
	         if (plant != null) {
	             return new ResponseEntity<>(plant, HttpStatus.OK);
	         } else {
	         	  return new ResponseEntity<>( "plant not found with ID: " + plantId  , HttpStatus.NOT_FOUND);
	         }
	     }
	     
	     
	     @PutMapping("/update")
	     public ResponseEntity<?> updatePlant(@Valid @RequestBody Plant plant) {
	         LOGGER.info("Inside update plant method()");

	         boolean value = plantService.findById(plant.getPlantId());

	         if (value) {
	            
	             plantService.save(plant);
	             return ResponseEntity.ok("Plant updated successfully!");
	         } else {
	             return new ResponseEntity<>("plant with id"+ plant.getPlantId()+ "is not exists", HttpStatus.NOT_FOUND);
	         }
	     }
	    
	    
	    
	    @DeleteMapping("/delete/{plantId}")
	 	public ResponseEntity<?> softDeleting(@PathVariable ("plantId") String id) {
	 		LOGGER.info("inside delete method()");
	 		
	         boolean idExists = plantService.existsById(id);
	        
	         if(!idExists) return new ResponseEntity<>("Invalid Plant Id", HttpStatus.BAD_REQUEST);
	 		
	 		try {
	            plantService.deleteById(id);
	            return new ResponseEntity<>("plant deleted successfully!", HttpStatus.OK);
	        } catch (Exception e) {
	        	return new ResponseEntity<>("Invalid plant id " + e.getMessage(), HttpStatus.BAD_REQUEST) ;
	        }
	 	}
	     
	     
	     
	
}
