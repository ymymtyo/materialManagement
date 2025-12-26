package com.example.zairyoumager.form;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class WorkForm {
	
	private String materialId;
	private String customerName;
	private String goodsName;
	
	
	private Integer Id;
	
	@NotNull(message = "受注番号を入力してください")
	@Min(value = 1, message = "受注番号は1以上で入力してください")
	private Integer orderNo;
	
	@NotNull(message = "作業日を入力してください")
	private LocalDate workingDay;
	
	@NotNull(message = "使用重量を入力してください")
	@DecimalMin(value = "0.0", inclusive = false, message = "使用重量は0より大きい数値で入力してください")
	private BigDecimal useWeight;

	
	@NotBlank(message = "使用LotNoを入力してください")
	private String useLotNo;
	
	@NotBlank(message = "作業者を入力してください")
	private String userName;
	
	private String memo;
	

}
