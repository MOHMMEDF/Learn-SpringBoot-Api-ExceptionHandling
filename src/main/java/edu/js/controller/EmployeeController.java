package edu.js.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.graphql.GraphQlProperties.Http;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import edu.js.entity_classes.Employee;
import edu.js.entity_classes.EmployeeRepository;
import response_structure.ResponseStructure;

@RestController
public class EmployeeController {

	@Autowired//while creating the object of Employee class spring web container will inject value also
	EmployeeRepository repository;  //web conatiner will upcasted Employee object to this variable
	
	//all the methods required for crud operation present in the ' repository ' variable
	
	
	//now creating Api to insert record in the database
	
	@PostMapping("/employee")
	public String saveEmployee(@RequestBody  Employee emp) {
		repository.save(emp);//here we r saving Employee obj
		return "Employee Added successfully";
	}
	
	//now we r creating an Api it will going to save Multiple records in the database
	
	@PostMapping("/employees")
	public String saveAll(@RequestBody List<Employee> emp) {
		repository.saveAll(emp);
		return "Employees saved successfully";
	}
	
	//now create an Api to fetch employee record based upon the id
//	
//	@GetMapping("/employee/{id}")
//	public Employee findEmployeeById(@PathVariable int id) {
//		Optional<Employee>  opt=repository.findById(id);
//		if(opt.isPresent()) {
//			return opt.get();
//			
//		}
//		return null;
//	}
//	
	//now will create an Api will going to fetch multiple record
	
	@GetMapping("/employee")
	public List<Employee> findAllEmployee() {
		return repository.findAll();
		
	}
	
	//now will create an api will going to delete record from database by id
	@DeleteMapping("/employee/{id}")
	public String deleteEmployeeById(@PathVariable int id) {
		repository.deleteById(id);
		return "Employee with id:"+id+ " " +"is deleted successfully";
	}
	//now will going to creatae an api which delete all records in the database
	@DeleteMapping("/employees")
	public String deleteAllEmployee() {
		repository.deleteAll();
		return "All employees deleted successfully";
	}
	
	//now will create an Api it will update the records
	@PutMapping("/employee")
	public String updateEmployee(@RequestBody Employee emp) {
		repository.save(emp);
		return "Employee record Updated successfully";
	}
	
	//now will create an Api will upadte all ,and if record is not exist it will create a new record
	
	@PutMapping("/employees")
	public String updateAllEmployee(@RequestBody List<Employee> emp) {
		repository.saveAll(emp);
		return "Employees updated successfully";
	}
	
	//now will create an Api will going to return records based upon the name
	
	@GetMapping("/acq/employee/{name}")
	public List<Employee> getEmployeebyName(@PathVariable String name){
		return repository.findEmployeeByName(name);
	}
	
	//now 
	@GetMapping("/acq/employee/{id}")
	public List<Employee> getEmployeeBySalary(@PathVariable int id){
		return repository.findEmployeeBySalary(id);
		
	}
	
	@GetMapping("/acq/employee/")
	public List<Employee> getEmployeeByNameAndSal(@RequestParam String name,@RequestParam double salary){
		return repository.findEmployeeByNameAndSalary(name, salary);
	}
	//now will create an Api which going to return a employee records based on salary greater than
	
	@GetMapping("/acq/employees/{salary}")
	public List<Employee> getEmployeeBySalaryGreaterThan(@PathVariable double salary){
		return repository.findEmpolyeeBySalaryGreaterThan(salary);
	}
	
	//now will create an Api which going to fetch records based on salary ,as we created HQL query
	
	@GetMapping("/hql/employee")
	public List<Employee> getEmployeesBySalary(){
		return repository.getEmployeeBySalary();
	}
	//now will create an Api which going to return all employee names from database
	
	@GetMapping("/hql/employees")
	public List<String> getAllEmployeeNames(){
		return repository.getAllEmployeeNames();
	}
	
	//now will create an Api which going to return an Name and salary by using HQl
	
	@GetMapping("/hql/employee/name/salary")
	public List<Object> getEmployeeNameAndSalary(){
		return repository.getEmployeeNameAndSalary();
	}
	
	//now will create an Api which going to return a Employee name&sal based on request input
	@GetMapping("/dhql/name/sal/{name}/{salary}")
	public List<Employee> getEmployeeNameAndSal(@PathVariable String name,@PathVariable double salary){
		return repository.getAllEmployeeNameAndSal(name,salary);
	}
	
	//now will going to create an Api which return employee details based on salary range
	
	@GetMapping("/dhql/betweensal/{sal}/{sal2}")
	public List<Employee> getAllEmployeeBetweenSalary(@PathVariable double sal,@PathVariable double sal2){
		return repository.getAllEmployeeBetweenSal(sal,sal2);
	}
	
	
	//now here will create an Api in response structure
//	@GetMapping("/employee/{id}")
//	public ResponseStructure<Employee> findEmployeeById(@PathVariable int id){
//		Optional<Employee> opt=repository.findById(id);
//		
//		ResponseStructure<Employee> rs=new ResponseStructure<>();
//		
//		if(opt.isPresent()) {
//			rs.setStatus(HttpStatus.FOUND.value());
//			rs.setMessage("Employee found successfully");
//			rs.setData(opt.get());
//			return rs;
//		}
//		else {
//			rs.setStatus(HttpStatus.NOT_FOUND.value());
//			rs.setMessage("Employee with given id is not exists");
//			rs.setData(null);
//			
//			return rs;
//		}
//	}
	//now will create complete Api with response entity to control over response body and response header
	@GetMapping("/employee/{id}")
	public ResponseEntity<ResponseStructure<Employee>> findEmployeeById(@PathVariable int id){
		ResponseStructure<Employee> rs=new ResponseStructure<Employee>();
		Optional<Employee> opt=repository.findById(id);
		if(opt.isPresent()) {
			rs.setStatus(HttpStatus.FOUND.value());
			rs.setMessage("Employe found successfully");
			rs.setData(opt.get());
			//now will send response to response header also ,for this import 1 class
			HttpHeaders hh=new HttpHeaders();
			hh.add("message", "SUCCESS");
			return new ResponseEntity<ResponseStructure<Employee>> (rs,hh,HttpStatus.FOUND);
		}
		else {
			rs.setStatus(HttpStatus.NOT_FOUND.value());
			rs.setMessage("Employee does not exists");
			rs.setData(null);
			
			HttpHeaders hh=new HttpHeaders();
			hh.add("message", "FAILED");
			
			return new ResponseEntity<ResponseStructure<Employee>> (rs,hh,HttpStatus.NOT_FOUND);
		}
	}
	
	
}
