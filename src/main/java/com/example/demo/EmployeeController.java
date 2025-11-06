package com.example.demo;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeRepository repo;

    // ✅ ADD EMPLOYEE
    @PostMapping
    public Employee add(@RequestBody Employee emp) {
        return repo.save(emp);
    }

    // ✅ GET ALL EMPLOYEES
    @GetMapping
    public List<Employee> getAll() {
        return repo.findAll();
    }

    // ✅ GET EMPLOYEE BY ID
    @GetMapping("/{id}")
    public Employee getById(@PathVariable Long id) {
        return repo.findById(id).orElse(null);
    }

    // ✅ UPDATE EMPLOYEE
    @PutMapping("/{id}")
    public Employee update(@PathVariable Long id, @RequestBody Employee newData) {
        return repo.findById(id).map(existing -> {
            existing.setName(newData.getName());
            existing.setEmail(newData.getEmail());
            existing.setDepartment(newData.getDepartment());
            existing.setSalary(newData.getSalary());
            return repo.save(existing);
        }).orElse(null);
    }

    // ✅ DELETE EMPLOYEE
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        repo.deleteById(id);
        return "Employee Deleted Successfully!";
    }
}
