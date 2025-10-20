package com.zettamine.mi.model;

import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class InspectionLotDto {
	@NotNull(message = "* required")
	private LocalDate createdOn;
	@NotNull(message = "* required")
	private LocalDate inspStDate;
	private String matrId;
	private Integer vendor;
	private String plantId;
}
