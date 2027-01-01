package main;

public class Demo{
	//////7: then create a non-static m2() method in the Demo class that calls Test.m1(),
	//catches the returned Employee object, and displays its data. 
	public void m72() {
		Employee emp =Test.m7();
		System.out.println(emp.getId()+" "+emp.getName()+" "+emp.getSalary());

	}
	
	////8: then create a non-static m2() method in the Demo class that calls the m1() method
	//using a Test object, catches the returned Employee object, and displays its data.
	public void m82() {
		Test obj = new Test();
		Employee e =obj.m8();
		System.out.println(e.getId()+" "+e.getName()+" "+e.getSalary());
	}
	
	//9://then create a static non-void m2() method in the Demo class that calls Test.m1(),
	//catches and returns the Employee object, and call Demo.m2() from main() 
	//to display the Employee data.
	public static Employee m92() {
		Employee e = Test.m9();
		return e;
	}
	
	//10://then create a non-static non-void m2() method in the Demo class that calls Test.m1()
	//using a Test object, catches and returns the Employee object, 
	//and call Demo.m2() from main() using a Demo object to display the Employee data.
	public Employee m102() {
		Test t1 = new Test();
		Employee e = t1.m10();
		return e;
		
	}
	
	
	
	
	
	
	
	
	
	
}
