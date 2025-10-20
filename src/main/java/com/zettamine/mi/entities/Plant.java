package com.zettamine.mi.entities;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Plant {
	
	@Id
	@NotBlank(message = "* required")
	private String plantId;
	@NotBlank(message = "* required")
	private String  plantName;
	@NotBlank(message = "* required")
	private String  state;
	@NotBlank(message = "* required")
	private String  city;
	private String actions = "active";
	
	 @JsonIgnore
	 @OneToMany(cascade = CascadeType.ALL, mappedBy = "plantId")
	private List<InspectionLot> inspLot;
	 
	public Plant(String plantId) {
		
		this.plantId = plantId;
	}
}
