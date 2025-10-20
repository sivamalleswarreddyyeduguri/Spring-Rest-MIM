package com.zettamine.mi.service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.zettamine.mi.entities.InspectionActuals;
import com.zettamine.mi.entities.InspectionLot;
import com.zettamine.mi.entities.MaterialCharacteristics;
import com.zettamine.mi.entities.User;
import com.zettamine.mi.model.DateValidationException;
import com.zettamine.mi.model.LotSearchCriteria;
import com.zettamine.mi.repository.InspectionLotRepository;

@Service
public class inspectionLotServiceImpl implements InspectionLotService {
	
	InspectionLotRepository lotRepository;
		
	
	
	public inspectionLotServiceImpl(InspectionLotRepository lotRepository) {
		super();
		this.lotRepository = lotRepository;
	}



	@Override
	public void save(InspectionLot inspLot) {
		
		 lotRepository.save(inspLot);

	}
	
	@Override
	public List<InspectionLot> findAll(){
		
		    return lotRepository.findAll();
	}



	@Override
	public Optional<InspectionLot> findById(Integer lotId) {
		
		return lotRepository.findById(lotId);
	}
	
	
	@Override
	public void measurementsValidations(InspectionLot lot) {
		
		if(lot.getInspActuals().size() == lot.getMatrId().getMatrCh().size()) {

	    List<MaterialCharacteristics> matrCh = lot.getMatrId().getMatrCh();
	    List<InspectionActuals> inspActuals = lot.getInspActuals();

	    for (int i = 0; i < lot.getMatrId().getMatrCh().size(); i++) {
	        String matrDesc = matrCh.get(i).getMaterial().getMatrDesc();
	        String chDesc = matrCh.get(i).getChDesc();

	        if (inspActuals.get(i).getMaxMeasure() <= matrCh.get(i).getTolUl()
	                && inspActuals.get(i).getMinMeasure() >= matrCh.get(i).getTolLl()) {
	                     continue;
	        } 
	        else {
	            lot.setResult("Inspection completed".toUpperCase());
	            lot.setRemarks(matrDesc + " " + chDesc + " measurements failed");
	            lot.setInspEndDate(LocalDate.now());
//	            lot.setUserId(user);
	            lotRepository.save(lot);
	            return;
	        }
	    }

	    lot.setResult("PASS");
	    lot.setRemarks("no remarks");
	    lot.setInspEndDate(LocalDate.now());
//	    lot.setUserId(user);
	    lotRepository.save(lot);
	}

	}
	
	
	
	@Override
	public List<InspectionLot> searchLotByCriteria(LotSearchCriteria criteria) {
	    List<InspectionLot> criteriaList;

	    LocalDate startDate = criteria.getStartDate();
	    LocalDate endDate = criteria.getEndDate();

	    if (startDate != null && endDate != null) {
	        long daysBetween = ChronoUnit.DAYS.between(startDate, endDate);
	        if (daysBetween > 90) {
	            throw new DateValidationException("End date must be within 90 days of the start date");
	        }
	    }

	    criteriaList = lotRepository
	            .findAllByCreatedOnBetween(criteria.getStartDate(), criteria.getEndDate())
	            .stream()
	            .filter(lot -> {
	                if (criteria.getMaterialNo().isEmpty()) {
	                    return true;
	                }
	                return lot.getMatrId().getMatrId().equals(criteria.getMaterialNo());
	            })
	            .filter(lot -> {
	                if (criteria.getPlantId().length() == 0) {
//	                	System.out.println(lot.getPlantId().getPlantId());
//		                System.out.println(criteria.getPlantId());
	                    return true;
	                }
	                System.out.println(lot.getPlantId().getPlantId());
	                System.out.println(criteria.getPlantId());
	                return lot.getPlantId().getPlantId().equals(criteria.getPlantId());
	            })
	            .filter(lot -> {
	                if (criteria.getResult() != null) {
	                	
	                	System.out.println(criteria.getResult());
	                
	                	return lot.getResult() != null && lot.getResult().equals(criteria.getResult());
	                }
	                return true;
	                
	            })
	            .collect(Collectors.toList());

	    return criteriaList;
	}
	
    

}
