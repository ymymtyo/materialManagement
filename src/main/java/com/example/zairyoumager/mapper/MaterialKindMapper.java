package com.example.zairyoumager.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import com.example.zairyoumager.entity.MaterialKindEntity;

@Mapper

public interface MaterialKindMapper {
	
	/**
	 * データベースから検索する
	 * 
	 * @param MaterialKindEntity 検索に使用される情報を含むMaterialKindEntityオブジェクト
	 *
	 * @return 検索されたスタッフ情報を含むMaterialKindEntityオブジェクト
	 *         該当するスタッフが存在しない場合はnullが返される
	 */
	@Select("""
			SELECT
			materialKindId,
			materialKindName
			FROM
			materialKind
			""")
	List<MaterialKindEntity> getMaterialKind();


}
