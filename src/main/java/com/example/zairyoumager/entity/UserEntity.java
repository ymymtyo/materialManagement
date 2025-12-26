package com.example.zairyoumager.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class UserEntity implements java.io.Serializable{
	
    // スタッフの一意識別子
    private Integer userId;
    
    // スタッフの氏名
    private String userName;
    
    // スタッフのログインパスワード
    private String password;

}
