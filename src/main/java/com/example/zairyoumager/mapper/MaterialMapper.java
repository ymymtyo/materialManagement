package com.example.zairyoumager.mapper;

import java.math.BigDecimal;
import java.util.List;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import com.example.zairyoumager.entity.MaterialEntity;

@Mapper
public interface MaterialMapper {

	
	// データベースから検索する
	@Select("""
			SELECT
			materialId,
			materialKindId,
			materialName
			FROM
			material
			WHERE
			materialKindId = #{kindId} 
			""")
	List<MaterialEntity> selectMaterial(Integer kindId);
	
	//材料登録時重複チェック
	@Select("""
		    SELECT COUNT(*)
		    FROM material
		    WHERE materialId = #{materialId}
		    """)
		int selectByIdCheck(String materialId);
	
	//新規材料登録
	@Insert("INSERT INTO material(materialId,materialKindId,materialName) VALUES (#{materialId}, #{materialKindId},#{materialName})" )
	int insertNewMaterial(MaterialEntity materialEntity);	
	
	//材料名で材料検索
	@Select("""
		    SELECT *
		    FROM material
		    WHERE materialId = #{materialId}
		    """)
		MaterialEntity findByMaterialId(String materialId);
	
	//材料削除　deleteMaterial
		@Delete("DELETE FROM material WHERE materialId = #{materialId}")
		int deleteMaterial(String materialId);
		

	//材料名編集　updateByMaterialId
		@Update("""
			    UPDATE material 
			    SET materialName = #{materialName}
			    WHERE materialId = #{materialId}
			""")
			int updateMaterialName(
			    @Param("materialId") String materialId,
			    @Param("materialName") String materialName
			);

	//在庫データ算出（詳細ページ用）
	    @Select("""
	            SELECT 
	                materialId, 
	                COALESCE(SUM(arrivalWeight), 0) AS totalArrivalWeight, 
	                COALESCE(SUM(useWeight), 0) AS totalUseWeight, 
	                COALESCE(SUM(arrivalWeight), 0) - COALESCE(SUM(useWeight), 0) AS totalStock 
	            FROM work 
	            WHERE materialId = #{materialId}
	            GROUP BY materialId
	            """)
	        List<MaterialEntity> selectByTotalStock(@Param("materialId") String materialId);
	    
	   //在庫データ算出（トップページ用）
	    @Select("""
	            SELECT 
	                COALESCE(SUM(arrivalWeight), 0) - COALESCE(SUM(useWeight), 0) AS totalStock
	            FROM work
	            WHERE materialId = #{materialId}
	        """)
	        BigDecimal getTotalStock(String materialId);
	    
	    
	
}
