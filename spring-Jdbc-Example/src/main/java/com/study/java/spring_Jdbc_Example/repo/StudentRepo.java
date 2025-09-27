package com.study.java.spring_Jdbc_Example.repo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
public class StudentRepo {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public void saveStudent()
    {
        String insertQuery = "INSERT INTO student (id,name,branch) VALUES (111,'John Doe', 'cse')";

        jdbcTemplate.update(insertQuery);


    }











    }
}
