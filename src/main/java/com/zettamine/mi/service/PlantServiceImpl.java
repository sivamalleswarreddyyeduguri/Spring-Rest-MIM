package com.zettamine.mi.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.zettamine.mi.entities.Plant;
import com.zettamine.mi.entities.Vendor;
import com.zettamine.mi.repository.PlantRepository;
import com.zettamine.mi.utils.StringUtil;

@Service
public class PlantServiceImpl implements PlantService {
	
	PlantRepository repository;

	public PlantServiceImpl(PlantRepository repository) {
		super();
		this.repository = repository;
	}



	@Override
	public void save(Plant plant) {
		
		 plant.setPlantName(StringUtil.removeExtraSpaces(plant.getPlantName().toUpperCase()));
		 plant.setCity(StringUtil.removeAllSpaces(plant.getCity().toUpperCase()));
		 plant.setState(StringUtil.removeAllSpaces(plant.getState().toUpperCase()));
		 plant.setPlantId(StringUtil.removeAllSpaces(plant.getPlantId().toUpperCase()));
		
		   repository.save(plant);
		
	}


	@Override
	public List<Plant> findByActions() {
		
	   return repository.findByActions("active");

	}
	
	@Override
	public boolean deleteById(String id) {
		
		 Optional<Plant> plant = repository.findById(id);
		if(plant.isPresent()) {
		     Plant softDel = plant.get();
			 softDel.setActions("in-active");
			repository.save(softDel);
			return true;
		}
	return false;
}



	@Override
	public Plant getPlantById(String plantId) {
		
		Optional<Plant> findById = repository.findById(plantId.toUpperCase());
		if (findById.isPresent()) {
			return findById.get();
		}
		return null;
	}



	@Override
	public List<Plant> findAll() {
		
		return repository.findAll();
	}



	@Override
	public boolean existsById(String plantId) {
		    
		Optional<Plant> plantObj = repository.findById(plantId);
		
		  if(plantObj.isPresent()) {
			  return true;
		  }
		  
		  return false;
	}



	@Override
	public boolean existsByName(String plantName) {
		  Optional<Plant> plantObj = repository.findByPlantName(plantName);
		  if(plantObj.isPresent()) return true;
		return false;
	}



	@Override
	public boolean findById(String plantId) {
		
		 Optional<Plant> plant = repository.findById(plantId);
		 
		  if(plant.isPresent())return true;
		  else return false;
	}
	
  }

