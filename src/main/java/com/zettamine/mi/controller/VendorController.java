package com.zettamine.mi.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.zettamine.mi.constants.AppConstants;
import com.zettamine.mi.entities.Plant;
import com.zettamine.mi.entities.Vendor;
import com.zettamine.mi.service.VendorServiceImpl;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/vendor")

public class VendorController {

    private static final Logger LOGGER = LoggerFactory.getLogger(VendorController.class);

    private final VendorServiceImpl serviceImpl;

   
    public VendorController(VendorServiceImpl serviceImpl) {
        this.serviceImpl = serviceImpl;
    }
    
    
    @PostMapping("/save")
    public ResponseEntity<?> saveVendor(@Valid @RequestBody Vendor vendor) {
        LOGGER.info("Inside save vendor method()");
      
        try {
            serviceImpl.save(vendor);
            return new ResponseEntity<>("vendor added successfully!", HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("vendor with "+ vendor.getVendorName() + " already exists", HttpStatus.BAD_REQUEST);
        }
        
        
    }


    @GetMapping("/All")
    public ResponseEntity<List<Vendor>> getAllVendors() {
        LOGGER.info("Inside get all vendors method()");
        List<Vendor> vendors = serviceImpl.findByStatus();
        return new ResponseEntity<>(vendors, HttpStatus.OK);
    }
    

    @GetMapping("/{vendorId}")
    public ResponseEntity<?> getVendorById(@PathVariable("vendorId") Integer vendorId) {
        LOGGER.info("Inside get vendor by ID method()");
        Vendor vendor = serviceImpl.getVendorById(vendorId);
        if (vendor != null) {
            return new ResponseEntity<>(vendor, HttpStatus.OK);
        } else {
        	  return new ResponseEntity<>( "Vendor not found with ID: " + vendorId  , HttpStatus.NOT_FOUND);
        }
    }
    

    @PutMapping("/update")
    public ResponseEntity<?> updatePlant(@Valid @RequestBody Vendor vendor) {
        LOGGER.info("Inside update plant method()");

        Vendor value = serviceImpl.findById(vendor.getVendorId());

        if (value != null) {
            serviceImpl.save(vendor);
            return new ResponseEntity<>("vendor updated successfully", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("vendor with id"+ vendor.getVendorId()+ "is not exists", HttpStatus.NOT_FOUND);
        }
    }

    
    @DeleteMapping("delete/{vendorId}")
    public ResponseEntity<?> deleteVendor(@PathVariable("vendorId") Integer vendorId) {
        LOGGER.info("Inside delete vendor method()");
        
        boolean idExists = serviceImpl.existsById(vendorId);
        	
        if(!idExists) return new ResponseEntity<>("Invalid Vendor Id", HttpStatus.BAD_REQUEST);
        
        try {
            serviceImpl.deleteById(vendorId);
            return new ResponseEntity<>("Vendor deleted successfully!", HttpStatus.OK);
        } catch (Exception e) {
        	return new ResponseEntity<>(" Failed to delete vendor" + e.getMessage(), HttpStatus.BAD_REQUEST) ;
        }
    }
    
}
