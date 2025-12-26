package com.example.zairyoumager.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import com.example.zairyoumager.entity.WorkEntity;

@Mapper
public interface WorkMapper {
	
	/**
	 * データベースから作業一覧を検索する
	 * 
	 * @param workEntity 検索に使用される情報を含むWorkEntityオブジェクト
	 *
	 * @return 検索された作業情報を含むWorkEntityオブジェクト
	 *         該当する情報が存在しない場合はnullが返される
	 */
	@Select("SELECT * FROM work ORDER BY arrivalDay ASC, workingDay ASC")
	List<WorkEntity> selectByDailyReport();
	
	
	/**
	 * データベースから作業一覧を期間を選択して検索する
	 * 
	 * @param workEntity 検索に使用される日付情報を含むWorkEntityオブジェクト
	 *
	 * @return 検索された作業情報を含むWorkEntityオブジェクト
	 *         該当する情報が存在しない場合はnullが返される
	 */
	@Select("SELECT * FROM work WHERE workingDay BETWEEN #{startDate} AND #{endDate} ORDER BY workingDay ASC")
    List<WorkEntity> selectByDailyReportWithDateFilter(@Param("startDate") String startDate,
                                                       @Param("endDate") String endDate);
	
	//作業データを取得する
	@Select("""
		    SELECT *
		    FROM work
		    WHERE materialId = #{materialId}
		    ORDER BY arrivalDay ASC, workingDay ASC
		""")
		List<WorkEntity> selectByWorkList(@Param("materialId") String materialId);
	
	//材料入荷登録
	@Insert("INSERT INTO work(materialId,arrivalDay,arrivalWeight,lotNo) VALUES (#{materialId}, #{arrivalDay},#{arrivalWeight},#{lotNo})" )
	int arrivalRegister(WorkEntity workEntity);	
	
	// 入荷データ取得（作業データは除外）
	@Select("""
	        SELECT *
	        FROM work
	        WHERE materialId = #{materialId}
	          AND orderNo IS NULL
	          AND arrivalDay IS NOT NULL
	          AND arrivalWeight IS NOT NULL
	          AND lotNo IS NOT NULL
	        ORDER BY arrivalDay DESC
	        """)
	List<WorkEntity> findArrivalByMaterialId(String materialId);
	
	
	//入荷データ取得（入荷編集用）
	@Select("""
	        SELECT *
	        FROM work
	        WHERE id = #{id}
	        """)
	    WorkEntity findById(Integer id);
	
	// 材料入荷更新
	@Update("""
	    UPDATE work
	    SET 
	        arrivalDay = #{arrivalDay},
	        arrivalWeight = #{arrivalWeight},
	        lotNo = #{lotNo}
	    WHERE id = #{id}
	""")
	int updateArrival(WorkEntity workEntity);
	
	// 材料入荷削除
	@Delete("""
	    DELETE FROM work
	    WHERE id = #{id}
	""")
	int deleteByWorkId(@Param("id") Integer id);
	
	//作業データ登録
	 @Insert("""
		        INSERT INTO work(
		            materialId, orderNo, customerName, goodsName, materialName,
		            workingDay, useWeight, useLotNo, userName, memo
		        ) VALUES(
		            #{materialId}, #{orderNo}, #{customerName}, #{goodsName}, #{materialName},
		            #{workingDay}, #{useWeight}, #{useLotNo}, #{userName}, #{memo}
		        )
		    """)
		    int workRegister(WorkEntity workEntity);
	 
	 //作業データ更新
	 @Update("""
			    UPDATE work
			    SET
			        materialId = #{materialId},
			        orderNo = #{orderNo},
			        customerName = #{customerName},
			        goodsName = #{goodsName},
			        materialName = #{materialName},
			        workingDay = #{workingDay},
			        useWeight = #{useWeight},
			        useLotNo = #{useLotNo},
			        userName = #{userName},
			        memo = #{memo}
			    WHERE id = #{id}
			""")
			int updateWork(WorkEntity workEntity);
		
	
	}








	


