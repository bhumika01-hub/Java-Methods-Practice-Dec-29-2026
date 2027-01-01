package main;

public class Test {
	//Q5. Create a static non-void zero-parameter m1() method in Test class that creates and returns an Employee object, 
	//then call Test.m1() from Demo class's main() method, catch the returned object, and display its data.
	public static Employee m5() {
		Employee obj = new Employee(4,"Parth",4000);
		return obj;
	}


	//Q6. Create a non-static, non-void, zero-parameter m1() method in the Test class
	//that creates and returns an Employee object, 
	//then call Test.m1() from Demo class's main() method using a Test object, 
	//catch the returned Employee object, and display its data.
	public Employee m6() {
		Employee obj = new Employee(55,"Ziggi",5000);
		return obj;
	}
	
	//Q7. Create a static non-void zero-parameter m1() method in the Test class 
	//that creates and returns an Employee object; 
	//then create a non-static m2() method in the Demo class that calls Test.m1(),
	//catches the returned Employee object, and displays its data. 
	public static Employee m7() {
		Employee obj = new Employee(7,"Raj",10000);
		return obj;
	}
	
	//Q8. Create a non-static, non-void, zero-parameter m1() method in the Test class 
	//that creates and returns an Employee object, 
	//then create a non-static m2() method in the Demo class that calls the m1() method
	//using a Test object, catches the returned Employee object, and displays its data.
	public Employee m8() {
		Employee obj = new Employee(8, "Pavitra",8000);
		return obj;
	}
	
	//Q9. Create a static non-void zero-parameter m1() method in the Test class 
	//that creates and returns an Employee object, 
	//then create a static non-void m2() method in the Demo class that calls Test.m1(),
	//catches and returns the Employee object, and call Demo.m2() from main() 
	//to display the Employee data.
	public static Employee m9() {
		Employee obj = new Employee(9,"Swasti",9000);
		return obj;
	}
	
	//Q10. Create a non-static non-void zero-parameter m1() method in the Test class 
	//that creates and returns an Employee object, 
	//then create a non-static non-void m2() method in the Demo class that calls Test.m1()
	//using a Test object, catches and returns the Employee object, 
	//and call Demo.m2() from main() using a Demo object to display the Employee data.
	public Employee m10() {
		Employee obj = new Employee(10,"Siya",1000);
		return obj;
	}	
	
	//Q11. Create an Employee object and print its details using a method printEmployee(Employee e).
	public void printEmployee(Employee e) {
		e.setId(11);
		e.setName("Bhumi");
		e.setSalary(2000);
		System.out.println( e.getId()+" "+e.getName()+" "+e.getSalary());
				
	}
	
	//Q12. Write a method setEmployeeData(Employee e, int id, String name, double salary) 
	//that sets the employee's details. Call this method from the main() method.
	public void setEmployeeData(Employee e, int id, String name, int salary) {
		e.setId(id);
		e.setName(name);
		e.setSalary(salary);
		System.out.println(e.getId()+" "+e.getName()+" "+e.getSalary());
	}
	
	//Q13: Create a method isHighEarner(Employee e) that returns true 
	//if the employee's salary is greater than 50,000; otherwise, return false.
	public boolean isHighEarner(Employee e) {
		if(e.getSalary() > 50000) {
			return true;
		}else {
			return false;
		}
	}
	
	//Q14: Write a method compareSalary(Employee e1, Employee e2)
	//that returns the employee with the higher salary.
	public Employee compareSalary(Employee e1, Employee e2) {
		if(e1.getSalary() > e2.getSalary()) {
			return e1;
		}
		else {
			return e2;
		}
	}
	
	//Q15: Write a method getEmployeeCopy(Employee e)
	//that returns a new Employee object with the same data (copy).
	public Employee getEmployeeCopy(Employee e) {
		Employee e1 = new Employee(1,"sam",1000);
		e1.setId(e.getId());
		e1.setName(e.getName());
		e1.setSalary(e.getSalary());
		
		return e1;
		
	}

	//Q16. Swap Salaries
	//Write a method swapSalaries(Employee e1, Employee e2) that swaps the salaries of two Employee objects.
	//Call this method from the main() method and verify that the salary values have been swapped.
	public void swapSalaries(Employee e1, Employee e2) {
		System.out.println("Before Swap:");
		System.out.println("e1 Salary: "+e1.getSalary()+" "+"e2 Salary: "+e2.getSalary());
		int temp = e1.getSalary();
		e1.setSalary(e2.getSalary()); 
		e2.setSalary(temp);
		System.out.println("After Swap:");
		System.out.println("e1 Salary: "+e1.getSalary()+" "+"e2 Salary: "+e2.getSalary());
		
	}

	//Q17. Promote Employee
	//Write a method:
	//promoteEmployee(Employee e, double increment)
	//The method should:
	//1. Accept an Employee object and a salary increment.
	//2. Increase the employee's existing salary by the given increment.
	//3. Return the Employee object with the updated salary.
	public Employee promoteEmployee(Employee e, double increment) {
		Employee e1 = new Employee(e.getId(),e.getName(),e.getSalary());
		  e1.setSalary(e.getSalary()+(e.getSalary()*increment/100));
	
		  return e1;
	}
	
	// Q18. Change Employee Name
	// Write a method changeEmployeeName(Employee e, String newName)
	// that changes the employee's name inside the method.
	// Call this method from the main() method.
	// Verify that the employee's name has also changed
	// outside the method by printing the employee details
	// before and after the method call.
	public void changeEmployeeName(Employee e, String newName) {
		e.setName(newName);
		System.out.println("Id:"+e.getId()+" Name:"+e.getName()+" salary:"+e.getSalary());
	}
	

	// Q19. Calculate Annual Salary
	// Write a method getAnnualSalary(Employee e)
	// that accepts an Employee object.
	// Calculate the employee's annual salary
	// (monthly salary * 12).
	// Return the calculated annual salary.
	// Call this method from the main() method
	// and print the returned annual salary.
	public double getAnnualSalary(Employee e) {
		double annual = e.getSalary()*12;
		return annual;
	}
	
	// Q20. Calculate Employee Bonus
	// Write a method calculateBonus(Employee e)
	// that calculates the employee's bonus.
	// If the employee's salary is less than 40000,
	// calculate a 10% bonus.
	// Otherwise, calculate a 5% bonus.
	// Return the calculated bonus amount.
	// Call this method from the main() method
	// and print the bonus amount.
	public double calculateBonus(Employee e) {
		double bonus=0;
		if(e.getSalary()<40000) {
			bonus = (e.getSalary()*10/100);
		}else {
			bonus = (e.getSalary()*5/100);
		}
		return bonus;
	}
	
	// Q21. Validate Employee Salary
	// Write a method isSalaryValid(Employee e)
	// that accepts an Employee object.
	// Return true if the employee's salary
	// is between 15000 and 200000 (inclusive).
	// Otherwise, return false.
	// Call this method from main()
	// and print the result.
	public boolean isSalaryValid(Employee e) {
		if (e.getSalary() <= 200000 && e.getSalary()>=15000) {
			return true;
		}else {
			return false;
		}
	}
	
	
	// Q22. Temporary Raise
	// Write a method temporaryRaise(Employee e, double percent)
	// Temporarily increase the employee's salary
	// by the given percentage.
	// Print the updated salary.
	// Restore the original salary before the method finishes.
	// Call this method from main().
	// Verify that the employee's original salary
	// remains unchanged after the method call.
	public void temporaryRaise(Employee e, double percent) {

	    double originalSalary = e.getSalary();

	    double tempSalary = originalSalary + (originalSalary * percent / 100);

	    e.setSalaryd(tempSalary);

	    System.out.println("Temporary Salary: " + e.getSalaryd());


	    e.setSalary(originalSalary);
	}
	
	// Q23. Compare Employees by Name
	// Write a method compareByName(Employee e1, Employee e2)
	// Accept two Employee objects.
	// Compare their names alphabetically.
	// Print which employee's name comes first alphabetically.
	// Call this method from main().
	public void compareByName(Employee e1, Employee e2) {
		if(e1.getName().compareTo(e2.getName())<0) {
			System.out.println(e1.getName()+" comes first alphabetically");
		}else if(e1.getName().compareTo(e2.getName())>0){
			System.out.println(e2.getName()+" comes first alphabetically");
		}else {
			System.out.println("Both are same");
		}
	}
	
	
	// Q24. Calculate Employee Tax
	// Write a method getTax(Employee e)
	// Accept an Employee object.
	// If employee salary is greater than 50000,
	// calculate 10% tax.
	// Otherwise, return 0.
	// Return the calculated tax amount.
	// Call this method from main()
	// and print the tax amount.
	public int getTax(Employee e) {
		int tax =0;
		if(e.getSalary()>50000) {
			 tax = (e.getSalary()*10/100);
			return tax;
		}else {
			return 0;
		}
	}
	
	
	// Q25. Welcome Employee
	// Write a method welcome(Employee e)
	// Accept an Employee object.
	// Print the following message:
	// Welcome [name]! Your Employee ID is [id].
	// Call this method from main().
	public void welcome(Employee e) {
		System.out.println("Welcome "+e.getName()+"! Your Employee ID is "+e.getId()+".");
	}
	
	
	
	
	
	
}
