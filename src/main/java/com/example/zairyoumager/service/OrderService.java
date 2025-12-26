package com.example.zairyoumager.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.zairyoumager.entity.OrderEntity;
import com.example.zairyoumager.mapper.OrderMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderService {
	private final OrderMapper orderMapper;

	
	 //指定されたorderMapperに基づいて受注情報を検索し、取得する
	public List<OrderEntity> selectByOrders() {
		return orderMapper.selectByOrders();
	}
	
	 //指定されたWorkMapperに基づいて作業情報を検索し、取得する
	public List<OrderEntity> selectByOrdersWithDateFilter(String startDate, String endDate) {
		return orderMapper.selectByOrdersWithDateFilter(startDate, endDate);
	}
	
	//受注番号から受注データを検索
	public OrderEntity findOrderByOrderNo(Integer oederNo) {
		return orderMapper.findOrderByOrderNo(oederNo);
	}
	
	//受注全データを検索（materialName）※使用予測用
	public List<OrderEntity> selectByMaterialSchedule(String materialName) {
		return orderMapper.selectByMaterialSchedule(materialName);
	}
	
	// 使用予測合計(トップページ用)
	public BigDecimal getForecast(String materialName) {
	    List<OrderEntity> orders = orderMapper.selectByMaterialSchedule(materialName);
	    BigDecimal total = BigDecimal.ZERO;

	    for (OrderEntity order : orders) {
	        if (order.getPce() == null) continue;

	        double weightG = order.getWeight();
	        int pce = order.getPce();

	        // g × 個数 → kg
	        double useKg = (weightG * pce) / 1000.0;

	        // 行ごとに小数点1位で丸め
	        BigDecimal bd = BigDecimal.valueOf(useKg).setScale(1, RoundingMode.HALF_UP);

	        total = total.add(bd);
	    }

	    return total;
	}




}
