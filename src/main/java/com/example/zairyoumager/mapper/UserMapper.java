package com.example.zairyoumager.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import com.example.zairyoumager.entity.UserEntity;

@Mapper
public interface UserMapper {

	
	/**
	 * データベースから特定のスタッフ(user)を検索する
	 * 
	 * @param userEntity 検索に使用されるスタッフ情報を含むUserEntityオブジェクト
	 *
	 * @return 検索されたスタッフ情報を含むUSerEntityオブジェクト
	 *         該当するスタッフが存在しない場合はnullが返される
	 */
	@Select("""
			SELECT
			userId,
			userName,
			password
			FROM
			user
			WHERE
			userName = #{userName} AND password = #{password}
			""")
	UserEntity selectUser(UserEntity userEntity);
	
}
