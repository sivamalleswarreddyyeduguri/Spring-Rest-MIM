package com.zettamine.mi.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.zettamine.mi.entities.Vendor;
import com.zettamine.mi.repository.VendorRepository;
import com.zettamine.mi.utils.StringUtil;

@Service
public class VendorServiceImpl implements VendorService {

    private VendorRepository repository;

    public VendorServiceImpl(VendorRepository repository) {
        super();
        this.repository = repository;
    }

    @Override
    public boolean save(Vendor vendor) {
    	    vendor.setVendorName(StringUtil.removeExtraSpaces(vendor.getVendorName().toLowerCase()));
    	    vendor.setState(StringUtil.removeAllSpaces(vendor.getState().toLowerCase()));
    	    vendor.setCity(StringUtil.removeAllSpaces(vendor.getCity().toLowerCase()));
        repository.save(vendor);
        return true;
        
    }

	@Override
	public List<Vendor> findAll() {
		  
		return repository.findAll();
	}

	public Vendor findById(Integer vendorId) {
		
		return repository.findById(Integer.valueOf(vendorId)).orElse(null);
	}

 
	public boolean deleteById(Integer id) {
		
			 Optional<Vendor> vendor = repository.findById(Integer.valueOf(id));
			if(vendor.isPresent()) {
			     Vendor softDel = vendor.get();
				 softDel.setStatus("in active");
				repository.save(softDel);
				return true;
			}
		return false;
	}

	public Vendor getVendorById(Integer id) {
	
		Optional<Vendor> findById = repository.findById(Integer.valueOf(id));
		if (findById.isPresent()) {
			return findById.get();
		}
		return null;
	}

	 @Override
	public List<Vendor> findByStatus() {
		
		return repository.findByStatus("active");
	}

	public boolean existsById(Integer vendorId) {
		 
		 Optional<Vendor> vendor = repository.findById(vendorId);
		
		 if(vendor.isPresent()) return true;
		
		return false;
	}

	public boolean existsByVendorName(String vendorName) {
		
		  Optional<Vendor> vendor = repository.findByVendorName(vendorName);
		  
		    if(vendor.isPresent()) {
		    	return true;
		    }
		  
		  return false;
	}

  
	
}

