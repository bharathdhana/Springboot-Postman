package com.bharath.bootemployee.controller;


import com.bharath.bootemployee.dto.EmployeeDto;
import com.bharath.bootemployee.service.EmployeeService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@AllArgsConstructor
@RestController
@RequestMapping("/api/employee")
public class EmployeeController {

    private EmployeeService employeeService;

    //BUILD ADD EMPLOYEE REST API
    @PostMapping()
    public ResponseEntity<EmployeeDto> createEmployee(@RequestBody EmployeeDto employeeDto) {
        EmployeeDto savedEmployee = employeeService.createEmployee(employeeDto);
        return new ResponseEntity<>(savedEmployee, HttpStatus.CREATED);
    }

    //BUILD GET EMPLOYEE REST API
    @GetMapping("{id}")
    public ResponseEntity<EmployeeDto> getAllByIdEmployees(@PathVariable("id") Long empid) {
        EmployeeDto savedEmployee = employeeService.getEmployeeById(empid);
        return ResponseEntity.ok(savedEmployee);
    }

    //BUILD GET ALL ELEMENT REST API
    @GetMapping()
    public ResponseEntity<List<EmployeeDto>> getAllEmployees() {
        List<EmployeeDto> employees = employeeService.getAllEmployees();
        return ResponseEntity.ok(employees);
    }

    //BUILD EMPLOYEE UPDATE REST API
    @PutMapping("{id}")
    public ResponseEntity<EmployeeDto> updateEmployee(@PathVariable("id") Long id,
                                                      @RequestBody EmployeeDto updatedEmployee) {
        EmployeeDto savedEmployee = employeeService.updateEmployee(id, updatedEmployee);
        return ResponseEntity.ok(savedEmployee);
    }

    //BUILD DELETE EMPLOYEE REST API
    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable("id") Long id) {
        employeeService.deleteEmployee(id);
        return ResponseEntity.ok("Employee deleted Successfully!. ");
    }

}
