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
	














	
	
	
	
	
	
	
	
	
	
}
