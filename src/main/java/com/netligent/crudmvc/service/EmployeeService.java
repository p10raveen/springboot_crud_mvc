package com.netligent.crudmvc.service;

import com.netligent.crudmvc.model.Employee;
import com.netligent.crudmvc.repository.EmployeeRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    private EmployeeRepo employeeRepo;

    public EmployeeService(EmployeeRepo employeeRepo) {
        this.employeeRepo = employeeRepo;
    }
    // Service-1: Get All Employees Detail
    public List<Employee> findAll()
    {
        return employeeRepo.findAll();
    }

    // Service-2: Save/Update Employee Detail
    public Employee save(Employee employee)
    {
        return employeeRepo.save(employee);
    }

    // Service-3: Get Employee Id
    public Optional<Employee> findById(int id)
    {
        return employeeRepo.findById(id);
    }

    // Service-4: Delete Employee
    public void deleteById(int id)
    {
        employeeRepo.deleteById(id);
    }









}
