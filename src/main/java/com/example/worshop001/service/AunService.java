package com.example.worshop001.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import com.example.worshop001.entity.AunEntity;
import com.example.worshop001.model.AunModel;
import com.example.worshop001.repository.AunJdbcRepository;
import com.example.worshop001.repository.AunJpaRepository;
import com.example.worshop001.utils.DateUtil;

@Service
public class AunService {
	@Autowired
	private AunJpaRepository aunJpaRepository;
	
	@Autowired
	private AunJdbcRepository aunJdbcRepository;

	public void getData() {
		System.out.println("gettt");
	}
	
	public void postData() {
		System.out.println("posttt");
	}
	
	public List<AunModel> getName(String name) {
		
		List<AunEntity> data=aunJpaRepository.findAllByName(name);
		
		
		List<AunModel> dataModel = new ArrayList<>();
		for(AunEntity aunEntity:data) {
			AunModel model = new AunModel();
			model.setName(aunEntity.getName());
			dataModel.add(model);
		}
		
		return dataModel;
	}
	
	public List<AunModel> getFullName(String firstname,String lastName) {
		
		List<AunEntity> data = aunJpaRepository.findByNameAndLastname(firstname, lastName);
		
		List<AunModel> dataModel = new ArrayList<>();
		for(AunEntity aunEntity:data) {
			AunModel model = new AunModel();
			model.setName(aunEntity.getName());
			model.setLastname(aunEntity.getLastname());
			dataModel.add(model);
		}
		
		return dataModel;
		
	}
	
	public void saveData(AunModel data) {
		AunEntity aunEntity = new AunEntity();
		//if()data.getId() != null
		
		if(!ObjectUtils.isEmpty(data.getId()) && data.getId()> 0) {
			aunEntity.setId(data.getId());
			/*
			 * aunEntity.setName(data.getName()); aunEntity.setLastname(data.getLastname());
			 * aunEntity.setUsername(data.getUsername());
			 */
		}
			aunEntity.setName(data.getName());
			aunEntity.setLastname(data.getLastname()); 
			aunEntity.setUsername(data.getUsername());
			aunEntity.setAge(data.getAge());
			aunEntity.setBirthday(data.getBirthday());
			aunEntity.setGender(data.getGender());
			aunEntity.setCreateDate(new Date());
			aunEntity.setUpdateDate(new Date());
			aunEntity.setUpdateBy(data.getUsername());
			
			
		aunJpaRepository.save(aunEntity);
		
	}
	
	public List<AunModel> searchData(String name ,String lastname ,int age,Date birthday,String gender){
		
		List<AunEntity> data = aunJpaRepository.findAllByNameAndLastnameAndAgeAndBirthdayAndGender(name, lastname, age, birthday, gender);
		
		List<AunModel> dataModel = new ArrayList<>();
		
		for (AunEntity aunEntity : data) {
			AunModel model = new AunModel();
			
			model.setName(aunEntity.getName());
			model.setLastname(aunEntity.getLastname());
			model.setAge(aunEntity.getAge());
			model.setBirthday(aunEntity.getBirthday());
			model.setGender(aunEntity.getGender());
			dataModel.add(model);

		}
		
		return dataModel;
	}
	
	public List<AunModel> getDataJdbc() {
		List<AunModel> data = aunJdbcRepository.getDataJdbc();
		return data;
	}
	
	public List<AunModel> getNameAndLastname(String name ,String lastname) {
		List<AunModel> data = aunJdbcRepository.getNameAndLastname(name,lastname);
		return data;
	}
	
	public List<AunModel> getUsernameAndAge(String username,int age) {
		List<AunModel> data = aunJdbcRepository.getUsernameAndAge(username,age);
		return data;
	} 
	public List<AunModel> getNameAndLastnameAndAge(String name ,String lastname,int age) {
		List<AunModel> data = aunJdbcRepository.getNameAndLastnameParamAndAge(name,lastname,age);
		return data; 
	}
	public List<AunModel> getNameAndLastnameAndAgeAndBirthdateAndGenderParam(String name ,String lastname,int age,String birthdate,String gender) {
		
		String day = DateUtil.convertDDMMYYYYBuddhistYearToYYYYMMDDChristianYear(birthdate);

		List<AunModel> data = aunJdbcRepository.getNameAndLastnameAndAgeAndBirthdateAndGenderParam(name,lastname,age,day,gender);
		
		return data; 
	}
	
	public void saveByJdbc(AunModel data) {
		aunJdbcRepository.saveByJdbc(data);
				
	}
	public void deleteJdbc(AunModel data) {
	    aunJdbcRepository.deleteJdbc(data);
	}
	
	public void deleteJpa(AunModel data) {
		aunJpaRepository.deleteById(data.getId());
		
	}
}
 