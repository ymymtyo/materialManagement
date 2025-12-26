package com.example.zairyoumager.controller;

import java.util.List;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.zairyoumager.entity.OrderEntity;
import com.example.zairyoumager.service.OrderService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class OrderController {

	private final OrderService orderService;
	
@GetMapping("/orders")
public ModelAndView dailyReport(
		@RequestParam(required = false) String startDate,
        @RequestParam(required = false) String endDate,
        HttpSession session, RedirectAttributes redirectAttributes, ModelAndView mv) {

    // ログインチェック
    if (session.getAttribute("user") == null) {
        redirectAttributes.addFlashAttribute("message", "ログインしてください");
        mv.setViewName("redirect:/login");
        return mv;
    }
    
    try {
        List<OrderEntity> orderList;

        if (startDate != null && !startDate.isEmpty()
                && endDate != null && !endDate.isEmpty()) {
            // 開始日と終了日が指定されている場合
        	orderList = orderService.selectByOrdersWithDateFilter(startDate, endDate);
        } else {
            // 日付フィルタなし
        	orderList = orderService.selectByOrders();
        }

        if (orderList != null) {
            // セッションに保存
        	 	mv.addObject("OrderList", orderList);
        } else {
            mv.addObject("errMsg1", "データが取得できませんでした");
        }

        mv.setViewName("orders");
        return mv;
        
    } catch (Exception e) {
        e.printStackTrace();
        mv.addObject("errMsg", "エラーが発生しました");
        mv.setViewName("errPage");
        return mv;
    }

	
	
}
}


