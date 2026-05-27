package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.Employee;

@Service
public class EmployeeService {
	
	 List<Employee> leaveList = new ArrayList<>();

	 
	// Apply Leave
	    public String applyLeave(Employee leave) {
	        leaveList.add(leave);
	        return "Leave Applied Successfully";
	    }
	    
	    // View All Leaves
	    public List<Employee> getAllLeaves() {
	        return leaveList;
	    }
	    
	 // Find Leave By Employee ID
	    public Employee getLeaveById(int id) {

	        for (Employee leave : leaveList) {
	            if (leave.getEmployeeId() == id) {
	                return leave;
	            }
	        }

	        return null;
	    }
	    
	    //Delete Leave
	    public String deleteLeave(int id) {
	    	Employee leaveFound = null;
	    	
	    	for(Employee leave : leaveList) {
	    		if(leave.getEmployeeId() == id) {
	    			leaveFound = leave;
	    		}
	    	}
	    	
	    	if(leaveFound != null) {
	    		leaveList.remove(leaveFound);
	    			return "Leave Deleted Successfully";
	    		}
	    		
	    		return "Employee Leave Not Found";
	    	}
	    }



