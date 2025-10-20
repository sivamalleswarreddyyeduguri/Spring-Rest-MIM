package com.zettamine.mi.entities;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.zettamine.mi.constants.AppConstants;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Vendor {
	
	  @Id
	  @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "vendor_generator")
	  @SequenceGenerator(name = "vendor_generator",sequenceName = "vendor_sequence",initialValue = 5001,allocationSize = 1)
	  private Integer vendorId;
	  @Column(unique = true)
	  
	  @NotBlank(message = "not empty")
	  private String vendorName;
	  
	  @Pattern(regexp = AppConstants.PHONE_NUMBER_VAlIDATION, message = "Invalid phone number")
	  private String phoneNumber;
	  
//	  @Pattern(regexp = "\\S.*\\S|\\S")
	  @NotBlank
	  private String state;
	  @NotBlank
	  private String city;
	 
	  @Email(message = "email is not valid")
	  private String email;
	  private String status = "active";
	  
	  
	  @JsonIgnore
	  @OneToMany(cascade = CascadeType.ALL, mappedBy = "vendor")
	  private List<InspectionLot> inspLot;

	  public Vendor(Integer vendorId) {
		  this.vendorId = vendorId;
	  }
	  
	 
}
