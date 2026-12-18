package com.example.worshop001.repository;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.stereotype.Repository;

import com.example.worshop001.model.AunModel;

@Repository
public class AunJdbcRepository {
	@Autowired
	private JdbcTemplate jdbcTemplate;
	
	@Autowired
	private NamedParameterJdbcTemplate namedParameterJdbcTemplate;
	
	public List<AunModel> getDataJdbc() {
		String sql ="""
				SELECT * 
				FROM workshop.aundb 
				""";
		List<AunModel> data = jdbcTemplate.query(sql, new BeanPropertyRowMapper(AunModel.class));
		return data;
	}
	
	public List<AunModel> getNameAndLastname(String name,String lastname){
		String sql = """
				SELECT *
		FROM workshop.aundb
		WHERE name = ? and lastname = ?
				"""; 
		List<AunModel> data = jdbcTemplate.query(sql, new Object[] {name,lastname},new BeanPropertyRowMapper(AunModel.class) );
		return data;
	}
	
	public List<AunModel> getUsernameAndAge(String username,int age){
		String sql = """
				SELECT *
		FROM workshop.aundb
		WHERE username = ? and age = ?
				""";
		List<AunModel> data = jdbcTemplate.query(sql, new Object[] {username,age},new BeanPropertyRowMapper(AunModel.class) );
		return data;
	}
	
	public List<AunModel> getNameAndLastnameParamAndAge(String name,String lastname,int age){
		String sql = """
				SELECT *
		FROM workshop.aundb
		WHERE name = :name and lastname = :lastname
		AND :age age= :age
				""";
		SqlParameterSource param = new MapSqlParameterSource()
				.addValue("name", name)
				.addValue("lastname", lastname)
				.addValue("age", age);		
		
		List<AunModel> data = namedParameterJdbcTemplate.query(sql, param,new BeanPropertyRowMapper(AunModel.class) );
		return data;
	}
	
	public List<AunModel> getNameAndLastnameAndAgeAndBirthdateAndGenderParam(String name,String lastname,int age,String birthdate,String gender){
		String sql = """
				SELECT *
		FROM workshop.aundb
		WHERE name = :name 
		AND lastname = :lastname
		AND age= :age
		AND birthday = :birthdate
		AND gender = :gender
				""";
		SqlParameterSource param = new MapSqlParameterSource()
				.addValue("name", name)
				.addValue("lastname", lastname)
				.addValue("age", age)
				.addValue("birthdate",birthdate)
				.addValue("gender", gender);	
		
		
		List<AunModel> data = namedParameterJdbcTemplate.query(sql, param,new BeanPropertyRowMapper(AunModel.class) );
		return data;
	}
	
	public void saveByJdbc(AunModel model) {
		
		if(model.getId() == null || model.getId() == 0) {
			String sql = """
					INSERT INTO	workshop.aundb(username,name,lastname,age,birthday,gender)
					VALUE(?,?,?,?,?,?)	
					""";
			jdbcTemplate.update(sql, 
					model.getUsername(),
					model.getName(), 
					model.getLastname(),
					model.getAge(),
					model.getBirthday(),
					model.getGender()); 
			
		}else if(model.getId() >0) {
			String sql = """
					UPDATE workshop.aundb
					SET username = ?,
						name = ?,
						lastname = ?,
						age = ?,
						birthday = ?,
						gender = ?
					WHERE id = ?
					""";
			
			jdbcTemplate.update(sql, 
					model.getUsername(),
					model.getName(), 
					model.getLastname(),
					model.getAge(),
					model.getBirthday(),
					model.getGender(),
					model.getId());
		}
		
				
	}
	
	public void  deleteJdbc(AunModel model) {
		String sql = """
				DELETE FROM workshop.aundb
				WHERE id = ?
				""";
		jdbcTemplate.update(sql,model.getId());
	}
	

}
