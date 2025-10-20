package com.zettamine.mi.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.zettamine.mi.entities.Material;
import com.zettamine.mi.entities.MaterialCharacteristics;
import com.zettamine.mi.service.MaterialChServiceImpl;
import com.zettamine.mi.service.MaterialService;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/characteristics")
public class MaterialChController {


	private static final Logger LOGGER = LoggerFactory.getLogger(MaterialChController.class);

		
	   
	   private MaterialService materialService;
	   
	   private MaterialChServiceImpl chServiceImpl;
	   
	 
	public MaterialChController(MaterialService materialService, MaterialChServiceImpl chServiceImpl) {
		super();
		this.materialService = materialService;
		this.chServiceImpl = chServiceImpl;
	}
	
	
	@PostMapping("/save/{materialId}")
    public ResponseEntity<?> saveMaterialCharacteristics(@Valid @PathVariable String materialId, @RequestBody List<MaterialCharacteristics> characteristicsList) {
        Material existingMaterial = materialService.findById(materialId);
        if (existingMaterial == null) {
            return new ResponseEntity<>("Material with "+ materialId + " does not exists",HttpStatus.NOT_FOUND);
        }
        boolean status = chServiceImpl.saveAll(characteristicsList, existingMaterial);
        if (status) {
            return new ResponseEntity<>("Characteristic saved successfully",HttpStatus.CREATED);
        } else {
            return new ResponseEntity<>("Duplicate Characteristic",HttpStatus.BAD_REQUEST);
        }
    }

	
	
	
	 
//	@GetMapping("/edit-characteristics/{matrChId}")
// 	public String materialCharacteristicsUpdating(@PathVariable ("matrChId") Integer matrChId, Model model) {
//		
//		LOGGER.info("inside update material characteristics method()");
//
//		
// 		   MaterialCharacteristics matrChar = chServiceImpl.findById(matrChId);
// 		    
// 		    model.addAttribute("material", matrChar);
// 		    model.addAttribute("editMode", true);
// 		    return "material-ch-update";
// 	}
	
	
//	  @GetMapping("/delete-materialCharacteristics/{matrChId}")
//	  public String softDeleting(@PathVariable ("matrChId") String matrChId, Model model) {
//	 		 chServiceImpl.deleteById(matrChId);
//	 		 List<> updatedMaterials = materialService.findByStatus();
//	 		 model.addAttribute("material", updatedMaterials);
//	 		return "Material-view";
//	 	}
	
	
//	@PostMapping("/saveMaterialCharData")
//	public String saveUpdatedMatrChar(MaterialCharacteristics matrCh, Model model) {
//		
//		LOGGER.info("inside save updated material characteristics method()");
//
//		  
//		chServiceImpl.save(matrCh, null);
//		model.addAttribute("success", "updated Successfully!!!!");
//		model.addAttribute("material", new MaterialCharacteristics());
//		return"material-search";
//	}
	
	
                                 

}
	
	

