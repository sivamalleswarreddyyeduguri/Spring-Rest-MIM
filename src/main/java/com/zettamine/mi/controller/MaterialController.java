package com.zettamine.mi.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.zettamine.mi.constants.AppConstants;
import com.zettamine.mi.entities.Material;
import com.zettamine.mi.entities.MaterialCharacteristics;
import com.zettamine.mi.entities.Plant;
import com.zettamine.mi.service.MaterialService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/material")
public class MaterialController {
	
 private static final Logger LOGGER = LoggerFactory.getLogger(MaterialController.class);

		
	  private MaterialService materialService;
	
	   
	 public MaterialController(MaterialService materialService) {
		super();
		this.materialService = materialService;
	}


	 @PostMapping("/save")
	 public ResponseEntity<?> addMaterial(@Valid @RequestBody Material material) {
	        LOGGER.info("inside add material method()");
		 
	          boolean idExists = materialService.existsById(material.getMatrId());
	          boolean nameExists = materialService.existsByName(material.getMatrDesc());
	          if (nameExists) {
	              return new ResponseEntity<>("material with name " + material.getMatrDesc() + " already exists!", HttpStatus.CONFLICT);
	          } else if (idExists) {
	              return new ResponseEntity<>("material with id " + material.getMatrId() + " already exists!", HttpStatus.CONFLICT);
	          } else {
	              materialService.save(material);
	              return new ResponseEntity<>("material saved successfully", HttpStatus.CONFLICT);
	          }
		 
	 }

	 @GetMapping("/All")
	 public ResponseEntity<List<Material>> viewMaterials() {
		 
	        LOGGER.info("inside view material  method()");

		 	
		    List<Material> materials = materialService.findByStatus();
		    
		    
		    return new ResponseEntity<List<Material>>(materials, HttpStatus.OK);   
	 }
	 
	    @GetMapping("/characteristic/{matrId}")
	 	public ResponseEntity<?> materialCharacteristics(@PathVariable ("matrId") String matrId, Model model) {
	    	
	        LOGGER.info("inside material characteristics method()");

	 		  
		      List<MaterialCharacteristics> materialChar = materialService.materialCharacteristicsByMaterialId(matrId); 
		      
		      if(materialChar.isEmpty()) {
		    	  
		    	  return new ResponseEntity<>("material with id "+ matrId + "does not exists!", HttpStatus.BAD_REQUEST);
		      }
	 		  
	 		    return new ResponseEntity<>(materialChar, HttpStatus.OK);
	   	}
	    
	    
	    @PostMapping("/update/{matrId}")
	    public ResponseEntity<?> getMaterialById(@PathVariable String matrId) {
	        LOGGER.info("Inside getMaterialById method()");
	        
	        Material material = materialService.findById(matrId);
	        
	        if (material == null) {
	            LOGGER.error("Material with ID {} not found", matrId);
	            
	            return new ResponseEntity<>("Material with ID " + matrId + " not found", HttpStatus.NOT_FOUND);
	        }
	        
	        return new ResponseEntity<>(material, HttpStatus.OK);
	    }
	    
	    
  
//	   @GetMapping("/delete-material/{matrId}")
//	  public String softDeleting(@PathVariable ("matrId") String matrId, Model model) {
//	        LOGGER.info("inside delete method()");
//	        
//	 		 materialService.deleteById(matrId);
//	 		 List<Material> updatedMaterials = materialService.findByStatus();
//	 		 model.addAttribute("material", updatedMaterials);
//	 		return AppConstants.MATERIAL_VIEW;
//	 	}
	    
}
