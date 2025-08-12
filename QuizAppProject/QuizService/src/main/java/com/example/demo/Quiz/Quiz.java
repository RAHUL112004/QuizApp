package com.example.demo.Quiz;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Table;


@Entity
@Data
@Table(name="quizdb")
public class Quiz {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String title;
	
	@ElementCollection
	List<Integer> question;

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public List<Integer> getQuestion() {
		return question;
	}

	public void setQuestion(List<Integer> question) {
		this.question = question;
	}
     
}
