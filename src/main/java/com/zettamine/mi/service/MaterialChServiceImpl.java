package com.zettamine.mi.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.zettamine.mi.entities.Material;
import com.zettamine.mi.entities.MaterialCharacteristics;
import com.zettamine.mi.repository.MaterialChRepository;
import com.zettamine.mi.utils.StringUtil;

@Service
public class MaterialChServiceImpl implements MaterialChService {
	
	  MaterialChRepository chRepository;
	  
	  

	public MaterialChServiceImpl(MaterialChRepository chRepository) {
		super();
		this.chRepository = chRepository;
	}
 


	public boolean saveAll(List<MaterialCharacteristics> characteristicsList, Material material) {
		Boolean status = true;
		 for(MaterialCharacteristics characteristics : characteristicsList) {
			 MaterialCharacteristics savedChar = save(characteristics, material);
			 if(savedChar == null) {
				 status = false;
				 return status;
			 }
		 }
		 
		 return status;
//		chRepository.saveAll(characteristicsList);
		
		
	}


	@Override
	public MaterialCharacteristics findById(Integer matrChId) {
		
		Optional<MaterialCharacteristics> optMat =  chRepository.findById(matrChId);
		if(optMat.isEmpty()) {
			System.out.println("material is empty : " + matrChId);
			return null;
		}else {
			return optMat.get();
		}
		
	}


	@Override
	public MaterialCharacteristics save(MaterialCharacteristics matrCh, Material material) {
		
		MaterialCharacteristics matChars = null;
		
		
		try {
			List<MaterialCharacteristics> prev = chRepository.findByChDesc(matrCh.getChDesc());
			if(prev.size() == 0) {
				matrCh.setMaterial(material);
				matrCh.setUom(StringUtil.removeAllSpaces(matrCh.getUom().toLowerCase()));
				matrCh.setChDesc(StringUtil.removeExtraSpaces(matrCh.getChDesc().toLowerCase()));
			    matChars = chRepository.save(matrCh);
			  		
			  }else {
//				  System.out.println(matrCh.getMaterial().getMatrId());
				  for(MaterialCharacteristics chra : prev) {
					  if(chra.getMaterial().getMatrId().equals( material.getMatrId())){
						  throw new RuntimeException();
					  }
				  }
				  matrCh.setMaterial(material);
				  matrCh.setUom(StringUtil.removeAllSpaces(matrCh.getUom().toLowerCase()));
				  matrCh.setChDesc(StringUtil.removeExtraSpaces(matrCh.getChDesc().toLowerCase()));
				  matChars = chRepository.save(matrCh);
			  }
		}
		catch(Exception ex){
			ex.printStackTrace();
		}
		  return matChars;
		  
	}
				
	  
	
}
