package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Employee;
import com.example.demo.service.EmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/leave")
@Validated
public class EmployeeController {
	
	@Autowired
    EmployeeService service;
	
	  // Apply Leave
    @PostMapping("/apply")
    public String applyLeave(@Valid @RequestBody Employee leave) {
        return service.applyLeave(leave);
    }
    
 // View All Leaves
    @GetMapping("/all")
    public List<Employee> getAllLeaves() {
        return service.getAllLeaves();
    }
    
    
    // Find By Employee ID
    @GetMapping("/{id}")
    public Employee getLeaveById(@PathVariable int id) {
        return service.getLeaveById(id);
    }
    
    // Delete Leave
    @DeleteMapping("/{id}")
    public String deleteLeave(@PathVariable int id) {
        return service.deleteLeave(id);
    }


}
