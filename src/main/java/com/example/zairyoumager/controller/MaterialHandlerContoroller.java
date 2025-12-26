package com.example.zairyoumager.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.zairyoumager.entity.MaterialEntity;
import com.example.zairyoumager.entity.WorkEntity;
import com.example.zairyoumager.form.ArrivalForm;
import com.example.zairyoumager.service.MaterialService;
import com.example.zairyoumager.service.WorkService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class MaterialHandlerContoroller {
	
	private final WorkService workService;
	private final MaterialService materialService;
	
	@GetMapping("/materialHandler")
	public String handleMaterial(
	        @RequestParam(name = "materialId", required = false) String materialId,
	        Model model) {

	    if (materialId == null || materialId.isEmpty()) {
	        model.addAttribute("errMsg", "材料IDが指定されていません");
	        return "error"; 
	    }

	    try {
	        // 作業データのみ取得
	        List<WorkEntity> workList = workService.selectByWorkList(materialId);

	        // 入荷データのみ取得
	        List<WorkEntity> arrivalList = workService.findArrivalByMaterialId(materialId);

	        // 材料情報取得
	        MaterialEntity material = materialService.findByMaterialId(materialId);
	        String materialName = (material != null) ? material.getMaterialName() : null;
	        
	        //在庫データ取得
	        List<MaterialEntity> materialStockList = materialService.selectByTotalStock(materialId);

	        // Modelへ設定
	        model.addAttribute("workList", workList);        // 作業テーブル用
	        model.addAttribute("arrivalList", arrivalList);  // 入荷テーブル用
	        model.addAttribute("materialName", materialName);
	        model.addAttribute("materialId", materialId);
	        model.addAttribute("materialStockList", materialStockList);
	        model.addAttribute("arrivalForm", new ArrivalForm());

	        return "materialTop"; 

	    } catch (Exception e) {
	        e.printStackTrace();
	        model.addAttribute("errMsg", "システムエラーが発生しました");
	        return "error";
	    }
	}

}

