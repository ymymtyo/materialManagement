package com.example.zairyoumager.form;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import org.springframework.format.annotation.DateTimeFormat;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ArrivalForm {
	
	private Integer id;
	
	private String materialId;
	
	@NotNull(message = "日付を入力してください")
    @DateTimeFormat(pattern = "yyyy-MM-dd") 
    private LocalDate arrivalDay;
	
	@NotNull(message = "入荷重量を入力してください")
	@DecimalMin(value = "0.0", inclusive = false, message = "0より大きい値を入力してください")
	private BigDecimal arrivalWeight;
	
	@NotBlank(message = "LotNoを入力してください")
	private String lotNo;
}
