package com.example.Mjunction_Test.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.Mjunction_Test.entity.Menu;

@Repository
public interface MenuRepository extends JpaRepository<Menu, Integer>{
	
	@Query(value="select * from button_seq;",nativeQuery=true)
	public List<Menu> findAll(); 

}
