package com.interviewprep.problems;

import com.practice.dao.impl.ProjectDAOImpl;
import com.practice.dao.interfaces.ProjectDAO;
import com.practice.model.Employee;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

public class EmployeeSalary {

    private static final ProjectDAO projectDAO = new ProjectDAOImpl();

    public static void main(String[] args) {

        List<Employee> employeeList = projectDAO.getEmployees();



        Map<String, BigDecimal> salaryMap = new HashMap<>();
        Map<String, String> resultMap = new HashMap<>();

        for (Employee e : employeeList) {
            String name = e.getEmpName();
            String dept = e.getDept();
            BigDecimal salary = e.getSalary();

            if (!salaryMap.containsKey(dept) || salary.compareTo(salaryMap.get(dept)) > 0) {
                salaryMap.put(dept, salary);
                resultMap.put(dept, name);
            }
        }

        System.out.println(resultMap);


    }
}
