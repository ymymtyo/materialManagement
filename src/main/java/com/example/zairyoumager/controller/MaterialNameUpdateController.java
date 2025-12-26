package com.example.zairyoumager.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.example.zairyoumager.entity.MaterialEntity;
import com.example.zairyoumager.service.MaterialService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class MaterialNameUpdateController {
	
	private final MaterialService materialService;
	
	@GetMapping("/materialNameUpdate/{materialId}")
	public ModelAndView materialNameUpdate(
			@PathVariable("materialId") String materialId, 
			ModelAndView mv) {
		
		// 指定材料IDを取得し、編集用のビューに渡す
				MaterialEntity materialEntity = materialService.findByMaterialId(materialId);
				mv.addObject("materialEntity", materialEntity);
				mv.setViewName("materialNameUpdate");
				return mv;
	}
	
	
    // 材料情報を更新し、一覧を表示するメソッド
	@PostMapping("/materialNameUpdate")
	public String updateItem(
			@RequestParam("materialId") String materialId, 
			@RequestParam("materialName") String materialName) {

		
		// 更新内容をデータベースに保存
		materialService.updateMaterialName(materialId, materialName);
		// 一覧表示にリダイレクト
		return "redirect:/materialHandler?materialId=" + materialId;
	}

}
