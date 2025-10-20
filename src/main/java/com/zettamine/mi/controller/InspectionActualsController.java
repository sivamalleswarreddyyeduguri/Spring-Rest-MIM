package com.zettamine.mi.controller;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.SessionAttribute;

import com.zettamine.mi.constants.AppConstants;
import com.zettamine.mi.entities.InspectionActuals;
import com.zettamine.mi.entities.InspectionLot;
import com.zettamine.mi.entities.MaterialCharacteristics;
import com.zettamine.mi.entities.User;
import com.zettamine.mi.model.InspectionActualsDto;
import com.zettamine.mi.service.InspectionActualsServiceImpl;
import com.zettamine.mi.service.InspectionLotService;
import com.zettamine.mi.service.MaterialChService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/inspectionactuals")
public class InspectionActualsController {
	
	private static final Logger LOGGER = LoggerFactory.getLogger(InspectionActualsController.class);
			
	   private InspectionLotService inspectionLotService;
	   
	   private InspectionActualsServiceImpl actualsService;
	
	   
	   private MaterialChService characteristics;

	public InspectionActualsController(@Autowired InspectionLotService inspectionLotService,
			@Autowired InspectionActualsServiceImpl actualsService,
			@Autowired MaterialChService characteristics ) {
		super();
		this.inspectionLotService = inspectionLotService;
		this.actualsService = actualsService;
		this.characteristics = characteristics;
	}

	  
	
	@PostMapping("/save")
	public ResponseEntity<?> saveActuals(@Valid @RequestBody InspectionActualsDto actuals) {
	    LOGGER.info("Inside saveActuals method");

	    LOGGER.info("matrId {} :", actuals.getMatrChId());
	    LOGGER.info("lotId {} :", actuals.getLotId());

	    MaterialCharacteristics materialChObj = characteristics.findById(actuals.getMatrChId());
	    if (materialChObj == null) {
	        return new ResponseEntity<>("Material Characteristics with ID " + actuals.getMatrChId() + " does not exist", HttpStatus.BAD_REQUEST);
	    }

	    List<InspectionActuals> existingActuals = actualsService.findByCharacteristics(materialChObj);
	    if (!existingActuals.isEmpty()) {
	        return new ResponseEntity<>("Duplicate Material Characteristics ID found", HttpStatus.BAD_REQUEST);
	    }

	    Optional<InspectionLot> inspLotObj = inspectionLotService.findById(actuals.getLotId());
	    if (inspLotObj == null) {
	        return new ResponseEntity<>("Inspection Lot with ID " + actuals.getLotId() + " does not exist", HttpStatus.BAD_REQUEST);
	    }
	    
	    InspectionActuals actual = new InspectionActuals();
	    actual.setCharacteristics(materialChObj);
	    actual.setInspLot(inspLotObj.get());

	    actualsService.save(actual);

	    inspectionLotService.measurementsValidations(inspLotObj.get());

	    return new ResponseEntity<>("Actuals saved successfully", HttpStatus.CREATED);
	}

	  
	 
	    @GetMapping("/view/{lotId}")
	    public ResponseEntity<?> viewActuals(@Valid @PathVariable("lotId") Integer lotId) {
	        LOGGER.info("Inside viewActuals method");

	        Optional<InspectionLot> inspectionLot = inspectionLotService.findById(lotId);
	        if (inspectionLot == null) {
	            return new ResponseEntity<>("Lot with ID " + lotId + " does not exist", HttpStatus.BAD_REQUEST);
	        }

	        List<InspectionActuals> actuals = actualsService.findActualsByLotId(lotId);
	        return new ResponseEntity<>(actuals, HttpStatus.OK);
	    }
	 
	 
     	 
	 
	 
	 
//	   @GetMapping("/edit-actuals/{lotId}")
//	 	public String PlantUpdating(@PathVariable ("plantId") Integer lotId, Model model) {
//	 		   InspectionActuals actuals = actualsService.;
//	 		    
//	 		    model.addAttribute("actuals", actuals);
//	 		    return "actuals";
//	 	}

		  
	    
	
}
