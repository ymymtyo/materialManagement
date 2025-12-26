package com.example.zairyoumager.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.zairyoumager.entity.WorkEntity;
import com.example.zairyoumager.mapper.WorkMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class WorkService {
	private final WorkMapper workMapper;

	
	 //指定されたWorkMapperに基づいて作業情報を検索し、取得する
	public List<WorkEntity> selectByDailyReport() {
		return workMapper.selectByDailyReport();
	}
	
	//作業日報日付検索
	public List<WorkEntity> selectByDailyReportWithDateFilter(String startDate, String endDate) {
		return workMapper.selectByDailyReportWithDateFilter(startDate, endDate);
	}
	
	//検索
	public List<WorkEntity> selectByWorkList(String materialId) {
		return workMapper.selectByWorkList(materialId);
	}
	
    // 入荷材料登録
    public int arrivalRegister(WorkEntity workEntity) {
        return workMapper.arrivalRegister(workEntity);
    }
    
  //入荷データ検索
    public List<WorkEntity> findArrivalByMaterialId(String materialId) {
        return workMapper.findArrivalByMaterialId(materialId);
    }
    
    //入荷/作業 編集の該当を検索
    public WorkEntity findById(Integer id) {
		return workMapper.findById(id);
	}
    
    // 入荷材料編集
    public int updateArrival(WorkEntity workEntity) {
        return workMapper.updateArrival(workEntity);
    }
    
  //入荷材料の削除
    public int deleteByWorkId(Integer id) {
		return workMapper.deleteByWorkId(id);
	}
    
    // 作業登録
    public int workRegister(WorkEntity workEntity) {
        return workMapper.workRegister(workEntity);
    }
    
    // 作業編集
    public int updateWork(WorkEntity workEntity) {
        return workMapper.updateWork(workEntity);
    }
 
    

}
