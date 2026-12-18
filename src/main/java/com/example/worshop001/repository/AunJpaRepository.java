package com.example.worshop001.repository;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.worshop001.entity.AunEntity;

@Repository
public interface AunJpaRepository extends JpaRepository<AunEntity, Integer> {

	List<AunEntity> findAllByName(String name);
	
	List<AunEntity> findByNameAndLastname(String firstname,String lastname);
	
	List<AunEntity> findAllByNameAndLastnameAndAgeAndBirthdayAndGender(String name ,String lastname ,int age,Date birthday,String gender);
}
