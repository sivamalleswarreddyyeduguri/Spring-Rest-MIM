package com.zettamine.mi.entities;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "MAT_ISP_CH", uniqueConstraints = @UniqueConstraint(columnNames = {"matrChId", "chDesc"}))
public class MaterialCharacteristics {
	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "matrCh_generator")
	@SequenceGenerator(name = "matrCh_generator",sequenceName = "matrCh_sequence",initialValue = 101,allocationSize = 1)
	private Integer matrChId;
	@NotBlank(message = "* required")
	private String chDesc;
	@NotNull(message = "* required")
	private Float tolUl;
	@NotNull(message = "* required")
	private Float tolLl;
	@NotBlank(message = "* required")
	private String uom;
	
	@ManyToOne
	@JoinColumn(name =  "material_id")
	@JsonBackReference
//	@JsonIgnore
	private Material material;
	
	
	
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "characteristics")
    @JsonIgnore
    private List<InspectionActuals> inspActuals;

}
