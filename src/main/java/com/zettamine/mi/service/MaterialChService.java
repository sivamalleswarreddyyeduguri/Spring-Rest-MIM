package com.zettamine.mi.service;

import com.zettamine.mi.entities.Material;
import com.zettamine.mi.entities.MaterialCharacteristics;

public interface MaterialChService {

	MaterialCharacteristics findById(Integer matrChId);

	MaterialCharacteristics save(MaterialCharacteristics matrCh, Material matid);

}
