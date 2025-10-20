package com.zettamine.mi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.zettamine.mi.entities.MaterialCharacteristics;

public interface MaterialChRepository extends JpaRepository<MaterialCharacteristics, Integer> {

	List<MaterialCharacteristics> findByChDesc(String chDesc);

	

}
