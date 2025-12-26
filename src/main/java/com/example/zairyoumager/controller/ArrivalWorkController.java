package com.example.zairyoumager.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.zairyoumager.entity.MaterialEntity;
import com.example.zairyoumager.entity.OrderEntity;
import com.example.zairyoumager.entity.WorkEntity;
import com.example.zairyoumager.form.ArrivalForm;
import com.example.zairyoumager.form.WorkForm;
import com.example.zairyoumager.service.MaterialService;
import com.example.zairyoumager.service.OrderService;
import com.example.zairyoumager.service.WorkService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class ArrivalWorkController {
	
	private final WorkService workService; 
	private final OrderService orderService; 
	private final MaterialService materialService;
	
	//材料入荷ボタン押下後
	//(@ModelAttributeでフォーム全体をオブジェクトにまとめて受け取っているため@RequestParamが不要になっている)
	@PostMapping("/arrivalRegister")
	public String registerMaterial(
	        @ModelAttribute @Validated ArrivalForm arrivalForm,
	        BindingResult result,
	        RedirectAttributes redirectAttributes
	) {
	    if (result.hasErrors()) {
	        StringBuilder sb = new StringBuilder();
	        result.getAllErrors().forEach(error -> sb.append(error.getDefaultMessage()).append("<br>"));
	        redirectAttributes.addFlashAttribute("errMsg", sb.toString());
	        return "redirect:/materialHandler?materialId=" + arrivalForm.getMaterialId();
	    }

	    // DB登録
	    WorkEntity workEntity = new WorkEntity();
	    workEntity.setMaterialId(arrivalForm.getMaterialId());
	    workEntity.setArrivalDay(java.sql.Date.valueOf(arrivalForm.getArrivalDay()));
	    workEntity.setArrivalWeight(arrivalForm.getArrivalWeight());
	    workEntity.setLotNo(arrivalForm.getLotNo());

	    workService.arrivalRegister(workEntity);

	    // フラッシュスコープにメッセージを保存（リダイレクト後も表示される）
	    redirectAttributes.addFlashAttribute("msg", "入荷情報を登録しました。");

	    // materialHandlerにリダイレクト
	    return "redirect:/materialHandler?materialId=" + arrivalForm.getMaterialId();
	}
	
	
    
	// 入荷編集ページ表示（idで1件取得）
	@GetMapping("/arrival/update")
	public String showUpdatePage(@RequestParam("id") Integer id, Model model) {

	    WorkEntity work = workService.findById(id); // idで1件取得するサービスを呼ぶ

	    if (work == null) {
	        model.addAttribute("errMsg", "該当する入荷データが見つかりません。");
	        return "arrival/arrivalList";
	    }

	    ArrivalForm form = new ArrivalForm();
	    form.setMaterialId(work.getMaterialId()); // materialIdはフォームに残す
	    form.setArrivalDay(work.getArrivalDay().toLocalDate());
	    form.setArrivalWeight(work.getArrivalWeight());
	    form.setLotNo(work.getLotNo());
	    // 必要ならidもフォームに入れる（更新時に使うなら）
	    form.setId(work.getId()); // ArrivalForm に id フィールドがある前提

	    model.addAttribute("arrivalForm", form);
	  // モデルにセットしてThymeleafに渡す
	    model.addAttribute("workEntity", work);


	    return "arrivalUpdate";
	}
	
	   // 入荷情報更新し、一覧を表示するメソッド
	@PostMapping("/arrivalUpdate")
	public String arrivalUpdate(
	        @ModelAttribute @Validated ArrivalForm arrivalForm,
	        BindingResult result,
	        RedirectAttributes redirectAttributes,
	        Model model
	) {
	    if (result.hasErrors()) {
	        // 入力値を workEntity にコピーして Model に渡す
	        WorkEntity workEntity = new WorkEntity();
	        workEntity.setId(arrivalForm.getId());
	        workEntity.setMaterialId(arrivalForm.getMaterialId());
	        workEntity.setArrivalDay(java.sql.Date.valueOf(arrivalForm.getArrivalDay()));
	        workEntity.setArrivalWeight(arrivalForm.getArrivalWeight());
	        workEntity.setLotNo(arrivalForm.getLotNo());

	        model.addAttribute("workEntity", workEntity);

	        // エラーメッセージを表示
	        StringBuilder sb = new StringBuilder();
	        result.getAllErrors().forEach(error -> sb.append(error.getDefaultMessage()).append("<br>"));
	        model.addAttribute("errMsg", sb.toString());

	        return "arrivalUpdate"; 
	    }

	    // 入荷更新処理
	    WorkEntity workEntity = new WorkEntity();
	    workEntity.setId(arrivalForm.getId());
	    workEntity.setArrivalDay(java.sql.Date.valueOf(arrivalForm.getArrivalDay())); 
	    workEntity.setArrivalWeight(arrivalForm.getArrivalWeight());
	    workEntity.setLotNo(arrivalForm.getLotNo());

	    workService.updateArrival(workEntity);
	    
        // フラッシュメッセージ
        redirectAttributes.addFlashAttribute("msg", "入荷情報を更新しました。");

	    // 一覧画面へリダイレクト
	    return "redirect:/materialHandler?materialId=" + arrivalForm.getMaterialId();
	}
	

	// 入荷削除処理（idで削除）
	@GetMapping("/arrival/delete")
	public String deleteArrival(@RequestParam("id") Integer id,
								@RequestParam("materialId") String materialId,
	                            RedirectAttributes redirectAttributes) {

	    workService.deleteByWorkId(id);

	    redirectAttributes.addFlashAttribute("msg", "入荷データを削除しました。");
	    return "redirect:/materialHandler?materialId=" + materialId;
	}
	
	//作業登録
	@PostMapping("/workRegister")
	public String registerWork(
	        @ModelAttribute @Validated WorkForm workForm,
	        BindingResult result,
	        RedirectAttributes redirectAttributes,
	        Model model
	) {
	    if (result.hasErrors()) {
	        StringBuilder sb = new StringBuilder();
	        result.getAllErrors().forEach(error -> sb.append(error.getDefaultMessage()).append("<br>"));
	        redirectAttributes.addFlashAttribute("errMsg", sb.toString());
	        return "redirect:/materialHandler?materialId=" + workForm.getMaterialId();
	    }

	    try {
	        // materialIdからmaterialNameを取得
	        MaterialEntity material = materialService.findByMaterialId(workForm.getMaterialId());
	        if (material == null) {
	            redirectAttributes.addFlashAttribute("errMsg", "材料ID " + workForm.getMaterialId() + " は存在しません");
	            return "redirect:/materialHandler?materialId=" + workForm.getMaterialId();
	        }

	        // 受注番号から orders テーブル情報を取得
	        OrderEntity orderEntity = orderService.findOrderByOrderNo(workForm.getOrderNo());
	        if (orderEntity == null) {
	            redirectAttributes.addFlashAttribute("errMsg", "受注番号 " + workForm.getOrderNo() + " は存在しません");
	            return "redirect:/materialHandler?materialId=" + workForm.getMaterialId();
	        }

	        // work テーブル用のエンティティ作成
	        WorkEntity workEntity = new WorkEntity();
	        workEntity.setMaterialId(workForm.getMaterialId());
	        workEntity.setOrderNo(workForm.getOrderNo());
	        workEntity.setCustomerName(orderEntity.getCustomerName());
	        workEntity.setGoodsName(orderEntity.getGoodsName());
	        workEntity.setMaterialName(material.getMaterialName()); // materialNameをセット
	        workEntity.setUseWeight(workForm.getUseWeight());
	        workEntity.setWorkingDay(java.sql.Date.valueOf(workForm.getWorkingDay()));
	        workEntity.setUseLotNo(workForm.getUseLotNo());
	        workEntity.setUserName(workForm.getUserName());
	        workEntity.setMemo(workForm.getMemo());

	        // work テーブルに登録
	        workService.workRegister(workEntity);
	        
		    // フラッシュスコープにメッセージを保存（リダイレクト後も表示される）
		    redirectAttributes.addFlashAttribute("msg", "作業情報を登録しました。");

	        // 登録後は元の画面にリダイレクト
	        return "redirect:/materialHandler?materialId=" + workForm.getMaterialId();

	    } catch (Exception e) {
	        e.printStackTrace();
	        model.addAttribute("errMsg", "作業登録中にエラーが発生しました");
	        return "error";
	    }
	}
	
	
	// 作業編集ページ表示（idで1件取得）
	@GetMapping("/work/update")
	public String showUpdateWorkPage(@RequestParam("id") Integer id, Model model) {

	    WorkEntity work = workService.findById(id); // idで1件取得するサービスを呼ぶ

	    if (work == null) {
	        model.addAttribute("errMsg", "該当する入荷データが見つかりません。");
	        return "arrival/arrivalList";
	    }

	    WorkForm form = new WorkForm();
	    form.setMaterialId(work.getMaterialId()); // materialIdはフォームに残す
	    form.setOrderNo(work.getOrderNo()); 
	    form.setWorkingDay(work.getWorkingDay().toLocalDate());
	    form.setUseWeight(work.getUseWeight());
	    form.setUseLotNo(work.getUseLotNo());
	    form.setUserName(work.getUserName());
	    form.setMemo(work.getMemo());
	    form.setId(work.getId()); // ArrivalForm に id フィールドがある前提

	    model.addAttribute("workForm", form);
	  // モデルにセットしてThymeleafに渡す
	    model.addAttribute("workEntity", work);


	    return "workUpdate";
	}
	
	// 作業情報更新し、一覧を表示するメソッド
	@PostMapping("/workUpdate")
	public String workUpdate(
	        @ModelAttribute @Validated WorkForm workForm,
	        BindingResult result,
	        RedirectAttributes redirectAttributes,
	        Model model
	) {
	    if (result.hasErrors()) {
	        // 入力値を workEntity にコピーして Model に渡す
	        WorkEntity workEntity = new WorkEntity();
	        workEntity.setId(workForm.getId());
	        workEntity.setMaterialId(workForm.getMaterialId());
	        workEntity.setOrderNo(workForm.getOrderNo());
	        workEntity.setWorkingDay(java.sql.Date.valueOf(workForm.getWorkingDay()));
	        workEntity.setUseWeight(workForm.getUseWeight());
	        workEntity.setUseLotNo(workForm.getUseLotNo());
	        workEntity.setUserName(workForm.getUserName());
	        workEntity.setMemo(workForm.getMemo());

	        model.addAttribute("workEntity", workEntity);

	        // エラーメッセージを表示
	        StringBuilder sb = new StringBuilder();
	        result.getAllErrors().forEach(error -> sb.append(error.getDefaultMessage()).append("<br>"));
	        model.addAttribute("errMsg", sb.toString());

	        return "workUpdate"; 
	    }

	    try {
	        // materialIdの存在確認
	        MaterialEntity material = materialService.findByMaterialId(workForm.getMaterialId());
	        if (material == null) {
	            redirectAttributes.addFlashAttribute("errMsg", "材料ID " + workForm.getMaterialId() + " は存在しません");
	            return "redirect:/materialHandler?materialId=" + workForm.getMaterialId();
	        }

	        // orderNoから orders 情報を取得して連動
	        OrderEntity orderEntity = orderService.findOrderByOrderNo(workForm.getOrderNo());
	        if (orderEntity == null) {
	            // 入力値をフォームとしてモデルに戻す
	            WorkEntity workEntity = new WorkEntity();
	            workEntity.setId(workForm.getId());
	            workEntity.setMaterialId(workForm.getMaterialId());
	            workEntity.setOrderNo(workForm.getOrderNo());
	            workEntity.setWorkingDay(java.sql.Date.valueOf(workForm.getWorkingDay()));
	            workEntity.setUseWeight(workForm.getUseWeight());
	            workEntity.setUseLotNo(workForm.getUseLotNo());
	            workEntity.setUserName(workForm.getUserName());
	            workEntity.setMemo(workForm.getMemo());

	            model.addAttribute("workForm", workForm);
	            model.addAttribute("workEntity", workEntity);
	            model.addAttribute("errMsg", "受注番号 " + workForm.getOrderNo() + " は存在しません");

	            return "workUpdate";
	        }

	        // 更新用 WorkEntity 作成
	        WorkEntity workEntity = new WorkEntity();
	        workEntity.setId(workForm.getId());
	        workEntity.setMaterialId(workForm.getMaterialId());
	        workEntity.setOrderNo(workForm.getOrderNo());
	        workEntity.setCustomerName(orderEntity.getCustomerName()); // 連動
	        workEntity.setGoodsName(orderEntity.getGoodsName());       // 連動
	        workEntity.setMaterialName(material.getMaterialName());    // materialName もセット
	        workEntity.setUseWeight(workForm.getUseWeight());
	        workEntity.setWorkingDay(java.sql.Date.valueOf(workForm.getWorkingDay()));
	        workEntity.setUseLotNo(workForm.getUseLotNo());
	        workEntity.setUserName(workForm.getUserName());
	        workEntity.setMemo(workForm.getMemo());

	        // 更新処理
	        workService.updateWork(workEntity);

	        // フラッシュメッセージ
	        redirectAttributes.addFlashAttribute("msg", "作業情報を更新しました。");

	        // 一覧画面へリダイレクト
	        return "redirect:/materialHandler?materialId=" + workForm.getMaterialId();

	    } catch (Exception e) {
	        e.printStackTrace();
	        model.addAttribute("errMsg", "作業更新中にエラーが発生しました");
	        return "error";
	    }
	}


	
	
	// 作業削除処理（idで削除）
	@GetMapping("/work/delete")
	public String delet1Work(@RequestParam("id") Integer id,
								@RequestParam("materialId") String materialId,
	                            RedirectAttributes redirectAttributes) {

	    workService.deleteByWorkId(id);

	    redirectAttributes.addFlashAttribute("msg", "作業データを削除しました。");
	    return "redirect:/materialHandler?materialId=" + materialId;
	}
	
}

