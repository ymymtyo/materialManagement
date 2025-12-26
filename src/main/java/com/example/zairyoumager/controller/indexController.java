package com.example.zairyoumager.controller;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

import com.example.zairyoumager.entity.MaterialEntity;
import com.example.zairyoumager.service.MaterialKindService;
import com.example.zairyoumager.service.MaterialService;
import com.example.zairyoumager.service.OrderService;
import com.example.zairyoumager.service.WorkService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class indexController {

    private final WorkService workService;
    private final MaterialService materialService;
    private final MaterialKindService materialKindService;
    private final OrderService orderService;

    private static final Map<Integer, String> kindNames;
    static {
        kindNames = new LinkedHashMap<>();
        kindNames.put(1, "炭素鋼");
        kindNames.put(2, "ステンレス鋼");
        kindNames.put(3, "鋳鉄");
        kindNames.put(4, "アルミニウム");
        kindNames.put(5, "銅");
        kindNames.put(6, "真鍮/黄銅");
        kindNames.put(7, "青銅");
        kindNames.put(8, "チタン");
        kindNames.put(9, "ニッケル合金");
    }

    @GetMapping("/index")
    public ModelAndView index(ModelAndView mv) {

        // 材質ごとの材料リストを Map にまとめる
        Map<Integer, List<MaterialEntity>> materialMap = new HashMap<>();

        for (Integer kindId : kindNames.keySet()) {
            try {
                List<MaterialEntity> materialList = materialKindService.getMaterialsByKind(kindId);

                for (MaterialEntity material : materialList) {
                    // 在庫取得
                    BigDecimal totalStock = materialService.getTotalStock(material.getMaterialId());
                    material.setTotalStock(totalStock);

                    // 使用予測
                     BigDecimal forecast = orderService.getForecast(material.getMaterialName());
                     material.setForecast(forecast);
                }

                materialMap.put(kindId, materialList);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        // ビューに渡す
        mv.addObject("kindNames", kindNames);
        mv.addObject("materialMap", materialMap);
        mv.setViewName("top");
        return mv;
    }
}
