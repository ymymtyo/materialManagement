package com.example.zairyoumager.controller;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.zairyoumager.entity.MaterialEntity;
import com.example.zairyoumager.entity.OrderEntity;
import com.example.zairyoumager.service.MaterialService;
import com.example.zairyoumager.service.OrderService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class UseScheduleController {

    private final OrderService orderService;
    private final MaterialService materialService;

    @GetMapping("/UseSchedule")
    public ModelAndView UseSchedule(
            @RequestParam(name = "materialName", required = false) String materialName,
            @RequestParam(name = "materialId", required = false) String materialId,
            @RequestParam(name = "startDate", required = false) String startDateStr,
            @RequestParam(name = "endDate", required = false) String endDateStr,
            ModelAndView mv,
            RedirectAttributes redirectAttributes,
            HttpSession session) {

        // ログインチェック
        if (session.getAttribute("user") == null) {
            redirectAttributes.addFlashAttribute("message", "ログインしてください");
            mv.setViewName("redirect:/login");
            return mv;
        }

        if (materialName == null || materialName.isEmpty()) {
        		mv.addObject("errMsg", "材料名が指定されていません");
            mv.setViewName("errPage");
            return mv;
        }

        // 全データ取得
        List<OrderEntity> allOrderList = orderService.selectByMaterialSchedule(materialName);

        // 期間フィルタリング
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        LocalDate startDate = null;
        LocalDate endDate = null;

        try {
            if (startDateStr != null && !startDateStr.isEmpty()) {
                Date date = sdf.parse(startDateStr);
                startDate = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            }
            if (endDateStr != null && !endDateStr.isEmpty()) {
                Date date = sdf.parse(endDateStr);
                endDate = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            }
        } catch (Exception e) {
            mv.addObject("errMsg", "日付形式が不正です");
            mv.setViewName("errPage");
            return mv;
        }

        List<OrderEntity> orderlList = new ArrayList<>();
        List<Double> useWeightList = new ArrayList<>();
        double totalUseWeight = 0;

        for (OrderEntity item : allOrderList) {

            LocalDate dueDate = item.getDueDate();
            if (dueDate == null) continue;

            boolean inRange =
                    (startDate == null || !dueDate.isBefore(startDate)) &&
                    (endDate == null || !dueDate.isAfter(endDate));

            if (inRange) {
                orderlList.add(item);

                double weight = item.getWeight();
                int pce = item.getPce();

                // pce × weight
                double useWeight = (weight * pce) / 1000.0; // g → kg に変換

                // 四捨五入（小数点1位）
                BigDecimal bd = new BigDecimal(useWeight);
                bd = bd.setScale(1, RoundingMode.HALF_UP);
                useWeight = bd.doubleValue();

                useWeightList.add(useWeight);
                totalUseWeight += useWeight;
            }
        }

        // 累計重量を BigDecimal に変換して小数点1位で丸める
        BigDecimal totalUseWeightBD = BigDecimal.valueOf(totalUseWeight)
                                               .setScale(1, RoundingMode.HALF_UP);

        // 在庫データ取得
        List<MaterialEntity> materialStockList = materialService.selectByTotalStock(materialId);

        // modelへ保存
        mv.addObject("MaterialStockList", materialStockList);
        mv.addObject("orderlList", orderlList);
        mv.addObject("useWeightList", useWeightList);
        mv.addObject("totalUseWeight", totalUseWeightBD);
        mv.addObject("startDate", startDateStr);
        mv.addObject("endDate", endDateStr);
        mv.addObject("materialName", materialName);
        mv.addObject("materialId", materialId);
        mv.setViewName("UseSchedule");

        return mv;
    }
}
