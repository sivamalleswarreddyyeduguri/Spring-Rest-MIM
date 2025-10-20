package com.zettamine.mi.controller;

import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.zettamine.mi.entities.InspectionLot;
import com.zettamine.mi.entities.Material;
import com.zettamine.mi.entities.Plant;
import com.zettamine.mi.entities.User;
import com.zettamine.mi.entities.Vendor;
import com.zettamine.mi.model.InspectionLotDto;
import com.zettamine.mi.model.InspectionLotUpdateDto;
import com.zettamine.mi.service.InspectionLotService;
import com.zettamine.mi.service.MaterialServiceImpl;
import com.zettamine.mi.service.PlantService;
import com.zettamine.mi.service.UserService;
import com.zettamine.mi.service.UserServiceImpl;
import com.zettamine.mi.service.VendorService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/inspectionlot")
public class InspectionLotController {
	

	 private static final Logger LOGGER = LoggerFactory.getLogger(InspectionLotController.class);

	
	 private InspectionLotService inspectionLotService;
	 
	 private MaterialServiceImpl materialService;
	 
	 private VendorService vendorService;
	 
	 private PlantService plantService;
	 
	 private UserService userService;
	 
	 
	 
	public InspectionLotController(InspectionLotService inspectionLotService, MaterialServiceImpl materialService,
			VendorService vendorService, PlantService plantService, UserService userService) {
		
		LOGGER.info("inside inspection lot controller :: args constructor");
		
		this.inspectionLotService = inspectionLotService;
		this.materialService = materialService;
		this.vendorService = vendorService;
		this.plantService = plantService;
		this.userService = userService;
	}
	
	
	
	@PostMapping("/save")
    public ResponseEntity<?> saveInspectionLot(@Valid @RequestBody InspectionLotDto inspLot) {
        LOGGER.info("Inside saveInspectionLot method");
        Material material = materialService.findById(inspLot.getMatrId());
        Vendor vendor = vendorService.getVendorById(inspLot.getVendor());
        Plant plant = plantService.getPlantById(inspLot.getPlantId());
        InspectionLot lot = new InspectionLot();
        lot.setMatrId(material);
        lot.setVendor(vendor);
        lot.setPlantId(plant);
        lot.setCreatedOn(inspLot.getCreatedOn());
        lot.setInspStDate(inspLot.getInspStDate());
        inspectionLotService.save(lot);
        return new ResponseEntity<>("lot saved successfully", HttpStatus.CREATED);
    }
	
	    
	    
	  
	@PutMapping("/updatelot/{lotId}")
	public ResponseEntity<String> saveUpdatedLot(@Valid @RequestBody InspectionLotUpdateDto lot,
	                                             @PathVariable("lotId") Integer lotId) {
	    LOGGER.info("Inside updateLot method()");
	    LOGGER.info("Received lotId: {}", lotId);

	    Optional<InspectionLot> existingLotOptional = inspectionLotService.findById(lotId);

	    if (existingLotOptional.isPresent()) {
	        InspectionLot existingLot = existingLotOptional.get();
	        
	        Optional<User> user = userService.FindByUserId(lot.getUserId());
	        if (user.isPresent()) {
	            existingLot.setResult(lot.getResult());
	            existingLot.setRemarks(lot.getRemarks());
	            existingLot.setUserId(user.get());

	            inspectionLotService.save(existingLot);

	            return ResponseEntity.status(HttpStatus.OK).body("Lot updated successfully");
	        } else {
	            LOGGER.error("User with ID {} not found", lot.getUserId());
	            return ResponseEntity.status(HttpStatus.NOT_FOUND)
	                                 .body("User with ID " + lot.getUserId() + " not found");
	        }
	    } else {
	        LOGGER.error("Lot with ID {} not found", lotId);
	        return ResponseEntity.status(HttpStatus.NOT_FOUND)
	                             .body("Lot with ID " + lotId + " not found");
	    }
	}




	    
	   
//	     @GetMapping("/isplot/search")
//	    public String findByLotId(@RequestParam Integer lotId, Model model) {
//	    	 
//	    	    try {
//	    	     
//	    	  InspectionLot inspObj = inspectionLotService.findById(lotId);
//	    	  
//	    	   model.addAttribute("inspLots",Arrays.asList(inspObj)); 
//	    	   return AppConstants.INSPECTION_LOTS_VIEW;
//	        }  catch (Exception e) {
//				 model.addAttribute("msg","please provide a valid lot Id");
//				 return AppConstants.INSPECTION_LOTS_VIEW;
//			}
//	    	    
//	    }
	     
	      
	     
//	     @PostMapping("/find/results")
//	    public String findLotByCriteria(LotSearchCriteria searchCriteria, Model model) {
//	    	 
//	    	   
//	   		LOGGER.info("search criteria {} :", searchCriteria);
//
//	    	   
//	    	 
//	    	    List<InspectionLot> results = inspectionLotService.searchLotByCriteria(searchCriteria);
//	    	    
//	    	    model.addAttribute("inspLots", results);
//	    	    
//	    	    return AppConstants.INSPECTION_LOTS_VIEW;
//	     }
	     
//	     
//		 @GetMapping("select/lotid")
//	     public String selectLotIdForActuals(Model model) {
//	    	       
//	    	 List<InspectionLot> all = inspectionLotService.findAll();
//	    	       
//	    	 model.addAttribute("inspLots", all);
//	    	        
//	    	   
//	    	       return AppConstants.ADD_INSPECTION_ACTUALS;
//	     }
	   
	  

   }
