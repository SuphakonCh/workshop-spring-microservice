package com.example.worshop001.controller;

import java.util.Date; 
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.worshop001.model.AunModel;
import com.example.worshop001.service.AunService;

import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("Aun-controller")
public class AunController {
	
	@Autowired
	private AunService aunService;
	 
	//get
	@GetMapping("/get-data")
	public void getData() {
		System.out.println("gettoncontroller");
		aunService.getData();
	
	}
	//post
	@PostMapping("/save-data")
	public void saveData(){
		System.out.println("posttoncontroller");
	}
	
	@GetMapping("/get-name")
	public List<AunModel>  getName(@RequestParam String firstname) {
		List<AunModel> data =aunService.getName(firstname);
		 return data;
	}
	
	@GetMapping("get-fullname")
	public List<AunModel> getFullName(@RequestParam String firstname,String lastname) {
		List<AunModel> data = aunService.getFullName(firstname,lastname);
		return data;
	}
	
	/*
	 * @GetMapping("/save") public void saveData(@RequestBody AunModel aunmodel) {
	 * aunService.saveData(aunmodel);
	 * 
	 * }
	 */
	
	@PostMapping("/save")
	public void saveData(@RequestBody AunModel aunmodel) {
		
		aunService.saveData(aunmodel);
	}
	
	
	@GetMapping("/searchData")
	
	public List<AunModel> searchData(
			@RequestParam String name ,
			@RequestParam String lastname ,
			@RequestParam int age,
			@RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date birthday,
			@RequestParam String gender) 
	{
		List<AunModel> data = aunService.searchData(name, lastname, age, birthday, gender);
		
		return data;
		
	}
	
	@GetMapping("get-all")
	public List<AunModel> getDataJdbc(){
		List<AunModel> data = aunService.getDataJdbc();
		return data;
	}
	
	@GetMapping("get-name-lastname-jdbc")
	public List<AunModel> getNameAndLastname(@RequestParam String name,String lastname){
		List<AunModel> data = aunService.getNameAndLastname(name,lastname);
		return data;
	}
	@GetMapping("get-username-age-jdbc")
	public List<AunModel> getUsernameAndAge(@RequestParam String username,int age){
		List<AunModel> data = aunService.getUsernameAndAge(username,age);
		return data;
	}
	@GetMapping("get-name-lastname-age-jdbc")
	public List<AunModel> getNameAndLastnameAndAge(@RequestParam String name,String lastname,int age){
		List<AunModel> data = aunService.getNameAndLastnameAndAge(name,lastname,age);
		return data;
	}
	@GetMapping("get-name-lastname-age-birthdate-genderjdbc")
	public List<AunModel> getNameAndLastnameAndAgeAndBirthdateAndGenderParam(@RequestParam String name ,String lastname,int age,String birthdate,String gender){
		List<AunModel> data = aunService.getNameAndLastnameAndAgeAndBirthdateAndGenderParam(name,lastname,age,birthdate,gender);
		return data; 
	}
	
	@PostMapping("/save-jdbc")
	public void saveByJdbc(@RequestBody AunModel model) {
		aunService.saveByJdbc(model);
	}
	
	@DeleteMapping("/delete-jdbc")
	public void deleteJdbc(@RequestBody AunModel model) {
	    aunService.deleteJdbc(model);
	}
	
	@DeleteMapping("/delete-jpa")
	public void deleteJpa(@RequestBody AunModel model) {
		aunService.deleteJpa(model);

	}
	
}

