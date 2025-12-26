package com.example.zairyoumager.form;

import jakarta.validation.constraints.NotBlank;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class UserLoginForm {
	
	// スタッフのID
	private String userId;
	
	// スタッフのログインネーム
	@NotBlank(message = "ログインネームを入力してください")
	private String userName;

	// スタッフのログインパスワード
	@NotBlank(message = "ログインパスワードを入力してください")
	private String password;


}
