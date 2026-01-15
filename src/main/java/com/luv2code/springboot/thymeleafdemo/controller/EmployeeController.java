package com.luv2code.springboot.thymeleafdemo.controller;

import com.luv2code.springboot.thymeleafdemo.entity.Employee;
import com.luv2code.springboot.thymeleafdemo.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@Controller
@RequestMapping("/employees")
public class EmployeeController {

    private EmployeeService employeeService;

    @Autowired
    public EmployeeController(EmployeeService theEmployeeService) {
        employeeService = theEmployeeService;
    }

    @GetMapping("/list")
    public String listEmployees(Model theModel) {

        // get employees from db
        List<Employee> theEmployees = employeeService.findAll();
        // add to the spring model
         theModel.addAttribute("employees", theEmployees);
        return "employees/list-employees";
    }

    @GetMapping("/showFormForAdd")
    public String addEmployee(Model theModel) {
        theModel.addAttribute("employee", new Employee());
        return "employees/employee-form";
    }

    @PostMapping("/saveEmployee")
    public String saveEmployee(@ModelAttribute("employee") Employee theEmployee) {
        employeeService.save(theEmployee);
        // :redirect:/ to prevent duplicate submission
        return "redirect:/employees/list";
    }

    @GetMapping("/showFormForUpdate/{employeeId}")
    public String updateEmployee(Model theModel,
                                 @PathVariable("employeeId") int employeeId) {
        Employee updateEmployee = employeeService.findById(employeeId);
        theModel.addAttribute("employee", updateEmployee);
        return "employees/employee-update-form";
    }

//    RequestParam Version
//    @GetMapping("/showFormForUpdate")
//    public String updateEmployee(Model theModel,
//                                 @RequestParam("employeeId") int employeeId) {
//        Employee updateEmployee = employeeService.findById(employeeId);
//        theModel.addAttribute("employee", updateEmployee);
//        return "employees/employee-update-form";
//    }

    @GetMapping("/delete")
    public String deleteEmployee(@RequestParam int employeeId) {
        employeeService.deleteById(employeeId);
        return "redirect:/employees/list";
    }

}
