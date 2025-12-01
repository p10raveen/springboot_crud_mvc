package com.netligent.crudmvc.controller;

import com.netligent.crudmvc.model.Employee;
import com.netligent.crudmvc.service.EmployeeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/employee")
public class EmployeeController {

    private EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    //1. List
    @GetMapping
    public String listEmployee(Model model)
    {
        model.addAttribute("employees",employeeService.findAll());
        return "employee";
    }

    //2.1 save form
    @GetMapping("/new")
    public String showAddForm(Model model)
    {
        model.addAttribute("employee", new Employee());
        return "employee_form";
    }

    //2.2 save employee
    @PostMapping("/save")
    public String saveEmployee(@ModelAttribute("employee") Employee theEmployee)
    {
        employeeService.save(theEmployee);
        return "redirect:/employee";
    }

    // 3. delete
    @PostMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable int id)
    {
        employeeService.deleteById(id);
        return "redirect:/employee";
    }

    // 4.1 Update Form
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable int id, Model model)
    {
        Optional<Employee> optionalEmployee = employeeService.findById(id);

        if(optionalEmployee.isPresent())
        {
            Employee emp = optionalEmployee.get();
            model.addAttribute("employee",emp);
            return "employee_form_update";
        }
        else
        {
            return "redirect:/employee";
        }
    }

    @PostMapping("/update")
    public String updateEmployee(@ModelAttribute("employee") Employee employee,
                                 Model model,
                                 BindingResult bindingResult)
    {
        if(bindingResult.hasErrors())
        {
            return "employee_form_update";
        }
        Optional<Employee> optionalEmployee = employeeService.findById(employee.getId());

        if (optionalEmployee.isPresent()) {
            employeeService.save(employee);
        }
        return "redirect:/employee";
    }














}
