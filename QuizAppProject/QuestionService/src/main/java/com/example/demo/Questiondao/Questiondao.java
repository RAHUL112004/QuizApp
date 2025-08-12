package com.example.demo.Questiondao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.demo.Question.Question;

@Repository
public interface Questiondao extends JpaRepository<Question,Integer>{
 
	
	List<Question>findByCategory(String category);

	@Query(value="SELECT q.id FROM questions q WHERE q.category=:category ORDER BY RAND() LIMIT 5" ,nativeQuery=true)
	List<Integer> findRandomQuestionsByCategory(String category);
	
}
