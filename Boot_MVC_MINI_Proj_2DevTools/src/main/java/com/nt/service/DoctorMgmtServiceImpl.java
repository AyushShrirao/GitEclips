package com.nt.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.DoctorEntity;
import com.nt.errors.DoctorNotFoundException;
import com.nt.repository.DoctorRepo;
import com.nt.vo.DoctorVO;
@Service
public class DoctorMgmtServiceImpl implements IDoctorMgmtService {

	@Autowired
	private DoctorRepo docRepo;
	@Override
	public List<DoctorVO> findAllDoctors() {
		// TODO Auto-generated method stub
		//use repo
		List<DoctorEntity> listEntities = docRepo.findAll();
		  System.out.println("Doctors from DB: " + listEntities);
//		cover List of entites to list of vo objects
		List<DoctorVO> listVO = new ArrayList<DoctorVO>();
		listEntities.forEach(entity -> {
			DoctorVO vo = new DoctorVO();
			BeanUtils.copyProperties(entity, vo);
			listVO.add(vo);
			
			
		});
		return listVO;
	}

	@Override
	public String registerDoctor(DoctorVO vo) {
		// TODO Auto-generated method stub
//	convert VO class obj to entity  class obj
		DoctorEntity entity = new DoctorEntity();
		BeanUtils.copyProperties(vo,entity);
		entity.setCreatedBy(System.getProperty("user.name"));//
//		use repo
		int idVal = docRepo.save(entity).getDid();//
		return "Doctor is registerd Successfully wiht ID ==> "+idVal;
		
	}

	@Override
	public DoctorVO showDoctorByID(int id) {
		// TODO Auto-generated method stub
//		use repo
		DoctorEntity entity = docRepo.findById(id).orElseThrow(()-> new IllegalArgumentException("invalid id"));
//		convert entity to vo obj
		DoctorVO vo = new DoctorVO();
		BeanUtils.copyProperties(entity, vo);
		
		return vo;
	}

	@Override
	public String editDoctor(DoctorVO vo) {
		// TODO Auto-generated method stub
//		convert VO obj to entity object
		DoctorEntity entity = docRepo.findById(vo.getDid()).orElseThrow(()-> new IllegalArgumentException("invalid id"));
		BeanUtils.copyProperties(vo, entity);
		entity.setUpdatedBy(System.getProperty("user.name"));
		
//		save the updated object
		docRepo.save(entity);
		
		return vo.getDid()+ " Doctor Details are updated by -> "+entity.getUpdatedBy();
	}

	@Override
	public String removeDoctor(int did) throws Exception {
		// TODO Auto-generated method stub
		DoctorEntity entity = docRepo.findById(did).orElseThrow(()-> new DoctorNotFoundException("Invalid ID"));
		docRepo.deleteById(did);
				return did+" id Doctor is deleted";
	}
	

}
