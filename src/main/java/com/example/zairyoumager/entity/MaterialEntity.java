package com.example.zairyoumager.entity;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class MaterialEntity implements java.io.Serializable{

	private String materialId ;
	
	private Integer materialKindId;
	
	private String materialName;
	
	private BigDecimal totalStock;

	private BigDecimal Forecast;
		
	
	
}
