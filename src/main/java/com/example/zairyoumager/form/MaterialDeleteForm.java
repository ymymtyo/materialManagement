package com.example.zairyoumager.form;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class MaterialDeleteForm {
	

	 @NotBlank(message = "材料IDを入力してください")
	 @Pattern(regexp = "^[a-zA-Z0-9]+$", message = "材料IDは半角英数字のみです")
	 private String materialId;
	}


