package com.example.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.example.demo.Question.*;
import com.example.demo.Questiondao.Questiondao;

import java.util.*;
@Service
public class QuestionService {

	   @Autowired
	   Questiondao questiondao;
	   
	public ResponseEntity<List<Question>> getallquestion(){
		  try {
	    	return new ResponseEntity<>(questiondao.findAll(),HttpStatus.OK);
		  }
		  catch(Exception e){
			  e.printStackTrace();
		  }
		  
		  return new ResponseEntity<>(new ArrayList<>(),HttpStatus.BAD_REQUEST);
	}

	public List<Question> getallquestionbyCategory(String category) {
	
		return questiondao.findByCategory(category);
	}

	public ResponseEntity<String> addQuestion(Question question) {
		 questiondao.save(question);
		 return new ResponseEntity<>("success",HttpStatus.CREATED);
	}

	public String deleteQuestion(int id) {
		 questiondao.deleteById(id);
		return "Success";
	}

	public ResponseEntity<List<Integer>> getQuestions(String category) {
		List<Integer>question =questiondao.findRandomQuestionsByCategory(category);
		return new ResponseEntity<>(question,HttpStatus.OK);
		
	}

	public ResponseEntity<List<QuestionWrapper>> getQuestionById(List<Integer> questionId) {
		List<QuestionWrapper> wrapper=new ArrayList<>();
		List<Question> questions =new ArrayList<>();
		
		for(Integer id:questionId) {
			questions.add(questiondao.findById(id).get());
		}
		for(Question question:questions) {
			QuestionWrapper wrappers =new QuestionWrapper();
			wrappers.setId(question.getId());
			wrappers.setQuestionTitle(question.getQuestion());
			wrappers.setOption1(question.getOption1());
			wrappers.setOption2(question.getOption2());
			wrappers.setOption3(question.getOption3());
			wrappers.setOption4(question.getOption4());
			wrapper.add(wrappers);
		}
		
		return new ResponseEntity<>(wrapper,HttpStatus.OK);
	}

	
  
	
	
}
