package com.example.zairyoumager.controller;

import java.util.List;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.zairyoumager.entity.MaterialEntity;
import com.example.zairyoumager.entity.MaterialKindEntity;
import com.example.zairyoumager.form.MaterialDeleteForm;
import com.example.zairyoumager.form.MaterialInsertForm;
import com.example.zairyoumager.service.MaterialKindService;
import com.example.zairyoumager.service.MaterialService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class NewMaterialController {
	
	
	private final MaterialKindService materialKindService;
	private final MaterialService materialService;
	
	
	//材料登録画面表示用
	@GetMapping("/newMaterial")
	public ModelAndView showNewMaterialPage(HttpSession session, RedirectAttributes redirectAttributes, ModelAndView mv) {
		
	    // ログインチェック
	    if (session.getAttribute("user") == null) {
	        redirectAttributes.addFlashAttribute("message", "ログインしてください");
	        mv.setViewName("redirect:/login");
	        return mv;
	    }
	 
	    
	    try {
	        // 材質リストを取得
	        List<MaterialKindEntity> materialKindList = materialKindService.getMaterialKind();

	        // フォームオブジェクトを追加
	        mv.addObject("materialInsertForm", new MaterialInsertForm());
	        mv.addObject("materialDeleteForm", new MaterialDeleteForm());
	        mv.addObject("materialKindList", materialKindList);

	        // 表示するHTMLを指定
	        mv.setViewName("newMaterial");  // newMaterial.html に遷移
	        return mv;
	    } catch (Exception e) {
	        e.printStackTrace();
	        mv.addObject("errMsg", "エラーが発生しました");
	        mv.setViewName("errPage");
	        return mv;
	    }
	}	
	
	
	
	//新規材料登録ボタン押下後
	//(@ModelAttributeでフォーム全体をオブジェクトにまとめて受け取っているため@RequestParamが不要になっている)
	@PostMapping("/newMaterial")
	public ModelAndView registerMaterial(
	        @ModelAttribute @Validated MaterialInsertForm materialInsertForm,
	        BindingResult result,
	        HttpSession session,
	        ModelAndView mv
	) {
	    if (result.hasErrors()) {
	        //  材質リストを再取得
	        List<MaterialKindEntity> materialKindList = materialKindService.getMaterialKind();
	        mv.addObject("materialKindList", materialKindList);

	        // バリデーションチェック・エラーメッセージを設定
	        StringBuilder sb = new StringBuilder();
	        result.getAllErrors().forEach(error -> sb.append(error.getDefaultMessage()).append("<br>"));
	        mv.addObject("errMsg", sb.toString());

	        mv.addObject("materialForm", materialInsertForm);
	        mv.addObject("materialDeleteForm", new MaterialDeleteForm());
	        mv.setViewName("newMaterial");
	        return mv;
	    }

	    // 重複チェック
	    int count = materialService.selectByIdCheck(materialInsertForm.getMaterialId());
	    if (count > 0) {
	        // 🔹 材質リストを再取得（同様に必要）
	        List<MaterialKindEntity> materialKindList = materialKindService.getMaterialKind();
	        mv.addObject("materialKindList", materialKindList);

	        mv.addObject("errMsg", "材料IDが重複しているため登録できませんでした。");
	        mv.addObject("materialForm", new MaterialInsertForm());
	        mv.addObject("materialDeleteForm", new MaterialDeleteForm());
	        mv.setViewName("newMaterial");
	        return mv;
	    }

	    // 登録処理
	    MaterialEntity materialEntity = new MaterialEntity();
	    materialEntity.setMaterialId(materialInsertForm.getMaterialId());
	    materialEntity.setMaterialKindId(materialInsertForm.getMaterialKindId());
	    materialEntity.setMaterialName(materialInsertForm.getMaterialName());

	    materialService.insertNewMaterial(materialEntity);

	    // 登録完了後にもリストを再取得
	    List<MaterialKindEntity> materialKindList = materialKindService.getMaterialKind();
	    
	    mv.addObject("materialKindList", materialKindList);
	    mv.addObject("msg", "新規材料を登録しました。");
	    mv.addObject("materialInsertForm", new MaterialInsertForm()); // フォームリセット
	    mv.addObject("materialDeleteForm", new MaterialDeleteForm());

	    mv.setViewName("newMaterial");
	    return mv;
	}


	
	
	//材料削除ボタン押下後
	@PostMapping("/deleteMaterials")
	public ModelAndView deleteMaterial(
	        @ModelAttribute @Validated MaterialDeleteForm materialDeleteForm,
	        BindingResult result,
	        HttpSession session,
	        ModelAndView mv) {

	    // エラーメッセージ（バリデーションエラーがある場合）
	    if (result.hasErrors()) {
	        StringBuilder sb = new StringBuilder();
	        result.getAllErrors().forEach(error -> sb.append(error.getDefaultMessage()).append("<br>"));
	        mv.addObject("errMsg", sb.toString());
	        mv.addObject("materialInsertForm", new MaterialInsertForm());
	        mv.addObject("materialDeleteForm", new MaterialDeleteForm());
	        mv.setViewName("newMaterial");
	        return mv;
	    }

	    String materialId = materialDeleteForm.getMaterialId();

	    // --- DB存在チェック ---
	    MaterialEntity materialEntity = materialService.findByMaterialId(materialId);
	    if (materialEntity == null) {
	        mv.addObject("errMsg", "指定された材料IDは存在しません。");
	        mv.addObject("materialInsertForm", new MaterialInsertForm());
	        mv.addObject("materialDeleteForm", new MaterialDeleteForm());
	        mv.setViewName("newMaterial");
	        return mv;
	    }

	    // --- 削除処理 ---
	    materialService.deleteMaterial(materialId);

	    mv.addObject("msg", "材料を削除しました。");
	    mv.addObject("materialKindList", materialKindService.getMaterialKind());
	    mv.addObject("materialInsertForm", new MaterialInsertForm());
	    mv.addObject("materialDeleteForm", new MaterialDeleteForm());
	    mv.setViewName("newMaterial");
	    return mv;
	}

	}


	

