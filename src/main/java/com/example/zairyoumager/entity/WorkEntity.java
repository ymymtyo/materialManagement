package com.example.zairyoumager.entity;

import java.math.BigDecimal;
import java.sql.Date;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class WorkEntity implements java.io.Serializable{

	private Integer id;
	private String materialId;
	private Date arrivalDay;
	private BigDecimal arrivalWeight;
	private String lotNo;
	private Integer orderNo;
	private String customerName;
	private String goodsName;
	private String materialName;
	private Date workingDay;
	private BigDecimal useWeight;
	private String useLotNo;
	private String userName;
	private String memo;
}
