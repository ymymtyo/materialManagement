package com.example.zairyoumager.service;

import org.springframework.stereotype.Service;

import com.example.zairyoumager.entity.UserEntity;
import com.example.zairyoumager.mapper.UserMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
	private final UserMapper userMapper;

	/**
	 * 指定されたUserMapperに基づいてスタッフ情報を検索し、取得する
	 * 
	 * @param userEntity 検索条件となるスタッフ情報を含むUserEntityオブジェクト
	 * @return 検索されたスタッフ情報、該当するスタッフがいない場合はnull
	 */
	public UserEntity selectUser(UserEntity userEntity) {
		return userMapper.selectUser(userEntity);
	}

}
