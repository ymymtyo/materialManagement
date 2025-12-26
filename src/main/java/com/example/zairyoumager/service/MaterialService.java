package com.example.zairyoumager.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.zairyoumager.entity.MaterialEntity;
import com.example.zairyoumager.mapper.MaterialMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MaterialService {
	private final MaterialMapper materialMapper;
	
	 // 材料IDの重複チェック
    public int selectByIdCheck(String materialId) {
        return materialMapper.selectByIdCheck(materialId);
    }

    // 材料登録
    public int insertNewMaterial(MaterialEntity materialEntity) {
        return materialMapper.insertNewMaterial(materialEntity);
    }
    
    // 材料検索（材料ID）
    public MaterialEntity findByMaterialId(String materialId) {
        return materialMapper.findByMaterialId(materialId);
    }
    
    //材料削除　
    public int deleteMaterial(String materialId) {
        return materialMapper.deleteMaterial(materialId);
    }
    
    // 材料編集（材料名編集用）
    public int updateMaterialName(String materialId, String materialName) {
        return materialMapper.updateMaterialName(materialId, materialName);
    }
    
    //在庫データ取得(詳細ページ用)
    public List<MaterialEntity> selectByTotalStock(String materialId) {
        return materialMapper.selectByTotalStock(materialId);
    }
    
    // 材料IDから在庫量を取得(トップページ用)
    public BigDecimal getTotalStock(String materialId) {
        BigDecimal stock = materialMapper.getTotalStock(materialId);
        return stock != null ? stock : BigDecimal.ZERO;
    }

}
