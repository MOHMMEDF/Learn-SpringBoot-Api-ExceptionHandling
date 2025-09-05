package edu.js.entity_classes;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface EmployeeRepository extends JpaRepository<Employee, Integer>{

public abstract List<Employee> findEmployeeByName(String name);
	
	public abstract List<Employee> findEmployeeBySalary(int salary);
	
	public abstract List<Employee> findEmployeeByNameAndSalary(String name,double salary);
	
	public abstract List<Employee> findEmpolyeeBySalaryGreaterThan(double salary);
	//=========================================================HQL QUERY=======================================================
	@Query("select e from Employee e where e.salary=1200000")
	public abstract List<Employee> getEmployeeBySalary();
	
	@Query("select e.name from Employee e")
	public abstract List<String> getAllEmployeeNames();
	
	@Query("select e.name,e.salary from Employee e")
	public abstract List<Object> getEmployeeNameAndSalary();
		
	//===============================DYNAMIC HQL QUERY===================================================================
	
	//find Employee Name and salary by positional parameter
	@Query("select e from Employee e where e.name=?1 and e.salary=?2")
	public abstract List<Employee > getAllEmployeeNameAndSal(String name,double salary);
	
	@Query("select e from Employee e where e.salary between:sal and :sal2")
	public abstract List<Employee> getAllEmployeeBetweenSal(double sal,double sal2);
}
