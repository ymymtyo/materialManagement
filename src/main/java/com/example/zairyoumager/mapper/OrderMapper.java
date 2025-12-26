package com.example.zairyoumager.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import com.example.zairyoumager.entity.OrderEntity;


@Mapper
public interface OrderMapper {
	
	 //データベースから作業一覧を検索する
	@Select("SELECT * FROM orders ORDER BY orderNo ASC")
	List<OrderEntity> selectByOrders();
	
	//データベースから作業一覧を期間を選択して検索する
	@Select("SELECT * FROM orders WHERE dueDate BETWEEN #{startDate} AND #{endDate} ORDER BY dueDate ASC")
    List<OrderEntity> selectByOrdersWithDateFilter(@Param("startDate") String startDate,
                                                       @Param("endDate") String endDate);
	//受注番号から受注データを検索
	@Select("SELECT * FROM orders WHERE orderNo = #{orderNo}")
	OrderEntity findOrderByOrderNo(@Param("orderNo") Integer orderNo);
	
	//受注全データを検索（materialName）※使用予測用 
	@Select("SELECT * FROM orders WHERE materialName = #{materialName} ORDER BY dueDate ASC")
	List<OrderEntity> selectByMaterialSchedule(@Param("materialName") String materialName);

}
