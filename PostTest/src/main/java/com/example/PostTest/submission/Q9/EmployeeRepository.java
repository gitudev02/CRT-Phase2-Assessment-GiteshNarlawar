package com.example.PostTest.submission.Q9;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    @Query("select max(e.salary) from Employee e where e.salary < (select max(e2.salary) from Employee e2)")
    Double findSecondHighestSalary();
}

