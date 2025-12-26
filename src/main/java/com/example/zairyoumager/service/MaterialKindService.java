package com.example.zairyoumager.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.zairyoumager.entity.MaterialEntity;
import com.example.zairyoumager.entity.MaterialKindEntity;
import com.example.zairyoumager.mapper.MaterialKindMapper;
import com.example.zairyoumager.mapper.MaterialMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MaterialKindService {
	private final MaterialMapper materialMapper;
	private final MaterialKindMapper materialKindMapper;
	
	//TOPページ表示用
	public List<MaterialEntity> getMaterialsByKind(Integer kindId) {
		return materialMapper.selectMaterial(kindId);
	}
	

	//新規材料登録表示用
	public List<MaterialKindEntity> getMaterialKind() {
		return materialKindMapper.getMaterialKind();
	}

	
	
}
