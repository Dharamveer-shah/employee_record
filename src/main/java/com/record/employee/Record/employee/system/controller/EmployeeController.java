package com.record.employee.Record.employee.system.controller;

import com.record.employee.Record.employee.system.model.Employee;
import com.record.employee.Record.employee.system.service.DepartmentService;
import com.record.employee.Record.employee.system.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/employees")  // ✅ ADD THIS LINE - VERY IMPORTANT!
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private DepartmentService departmentService;

    // Homepage redirect
    @GetMapping("/")
    public String home() {

        System.out.println("**************Inside home****************");
        return "redirect:/employees";
    }

    // Display all employees - FIX THE MAPPING
    @GetMapping
    public String getAllEmployees(Model model) {
        System.out.println("**************Inside getAllEmployees****************");
        List<Employee> employees = employeeService.getAllEmployee();
        model.addAttribute("employees", employees);
        return "employee-list";
    }

    // Show add employee form
    @GetMapping("/add")
    public String showAddEmployeeForm(Model model) {
        model.addAttribute("employee", new Employee());
        model.addAttribute("departments", departmentService.getAllDepartment());
        return "employee-form";
    }

    // Show edit employee form - FIX PATH VARIABLE
    @GetMapping("/edit/{id}")
    public String showEditEmployeeForm(@PathVariable Long id, Model model) {
        Optional<Employee> employee = employeeService.getEmployeeById(id);
        if (employee.isPresent()) {
            model.addAttribute("employee", employee.get());
            model.addAttribute("departments", departmentService.getAllDepartment());
            return "employee-form";
        } else {
            return "redirect:/employees";
        }
    }

    // Save or update employee
    @PostMapping("/save")
    public String saveEmployee(@ModelAttribute("employee") Employee employee) {
        employeeService.saveEmployee(employee);
        return "redirect:/employees";
    }

    // Delete employee by ID - FIX PATH VARIABLE
    @GetMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return "redirect:/employees";
    }
}
