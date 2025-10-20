package com.zettamine.mi.entities;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Material {
		
	   @Id
	   @NotBlank(message = "* required")
	   private String matrId;
	   @NotBlank(message = "* required")
	   private String matrDesc;
	   @NotBlank(message = "* required")
	   private String matrType;
	   private String status="active";
	   
	  // @JsonManagedReference
	   @OneToMany(cascade = CascadeType.ALL, mappedBy = "matrId")
	   @JsonIgnore
	   private List<InspectionLot> inspLot;
	   
	   @JsonManagedReference
	   @OneToMany(cascade = CascadeType.ALL,mappedBy = "material")
//	   @JsonIgnore
	   private List<MaterialCharacteristics> matrCh;
	   
	   public Material(String matrId) {
		  
		    this.matrId = matrId;
	  }
	 
	   
}
