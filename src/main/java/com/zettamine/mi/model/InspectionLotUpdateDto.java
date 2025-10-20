package com.zettamine.mi.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class InspectionLotUpdateDto {
		
	  @NotBlank(message = "* required")
	  private String result;
	  @NotBlank(message = "* required")
	  private String remarks;
	  @NotNull(message = "cannot be null")
	  private Integer userId;
}
