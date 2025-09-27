package com.study.java.spring_Jdbc_Example;

import com.study.java.spring_Jdbc_Example.repo.StudentRepo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringJdbcExampleApplication {

	public static void main(String[] args) {

	ApplicationContext context= SpringApplication.run(SpringJdbcExampleApplication.class, args);


		StudentRepo studentRepo= context.getBean(StudentRepo.class);

		studentRepo.saveStudent();

		//studentRepo.getAllStudents();
	}

}
