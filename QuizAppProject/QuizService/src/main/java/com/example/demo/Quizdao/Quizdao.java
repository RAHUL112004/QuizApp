package com.example.demo.Quizdao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Quiz.Quiz;


public interface Quizdao extends JpaRepository<Quiz,Integer>{

}
