package com.example.demo.controller;

import com.example.demo.pojo.Employe;
import com.example.demo.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    EmployeeService employeeService;
    @GetMapping(value="/details")

    public Employe employe(){

        Employe emp= employeeService.getDetails();
        return emp;


        }



//    public List<Employe> getAllEmploye(){
//    List<Employe> temp= service.getString();

    }


