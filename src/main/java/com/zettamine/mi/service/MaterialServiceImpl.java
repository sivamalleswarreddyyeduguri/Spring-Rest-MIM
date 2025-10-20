package com.zettamine.mi.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.zettamine.mi.entities.Material;
import com.zettamine.mi.entities.MaterialCharacteristics;
import com.zettamine.mi.entities.Plant;
import com.zettamine.mi.repository.MaterialRepository;

@Service
public class MaterialServiceImpl implements MaterialService {
	
	MaterialRepository repository;
	
	public MaterialServiceImpl(MaterialRepository repository) {
		super();
		this.repository = repository;
	}


	@Override
	public void save(Material material) {
	      
		  repository.save(material);
		
	}
	
	@Override
	public List<String> getAllMatrIds(){
		
		   List<Material> mtr = repository.findAll();
		   
		   List<String> ids = new ArrayList<>();
		   
		   for(Material matrs : mtr) {
			   ids.add(matrs.getMatrId());
		   }
		   
		   return ids;
	}


	@Override
	public Material findById(String id) {
	    
		  Optional<Material> optmat =  repository.findById(id.toUpperCase());
		  if(optmat.isEmpty()) {
			  System.out.println("material not available with id : " + id);
			  return null;
		  }
		  
		  return optmat.get();
		
	}


	@Override
	public List<Material> findAll() {
		
		return repository.findAll();
	}


	@Override
	public List<MaterialCharacteristics> materialCharacteristicsByMaterialId(String Id) {
		
		return repository.materialCharacteristicsByMaterialId(Id.toUpperCase());
	}


	@Override
	public boolean deleteById(String matrId) {
		
		Optional<Material> material = repository.findById(matrId);
		if(material.isPresent()) {
		     Material softDel = material.get();
			 softDel.setStatus("in-active");
			repository.save(softDel);
			return true;
		}
	return false;
		
	}


	@Override
	public List<Material> findByStatus() {
		
		return repository.findByStatus("active");
	}


	@Override
	public boolean existsById(String matrId) {
		
		Optional<Material> materialObj = repository.findById(matrId);
		
		  if(materialObj.isPresent()) {
			  return true;
		  }
		  
		  return false;
	}


	@Override
	public boolean existsByName(String matrDesc) {
		
		 Optional<Material> materialObj = repository.findByMatrDesc(matrDesc);
		  if(materialObj.isPresent()) return true;
		return false;
	}

	  

			
}
