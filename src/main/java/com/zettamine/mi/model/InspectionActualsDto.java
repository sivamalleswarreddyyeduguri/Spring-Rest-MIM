package com.zettamine.mi.model;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class InspectionActualsDto {
		
	@NotNull(message= "cannot be null")
	 private Float maxMeasure;
	@NotNull(message= "cannot be null")
	 private Float minMeasure;
	 
	@NotNull(message= "cannot be null")
	 private Integer matrChId;
	@NotNull(message= "cannot be null")
	 private Integer lotId;
	   
}
