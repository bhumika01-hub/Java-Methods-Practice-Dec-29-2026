package main;

public class Employee{
	
	private int id;
	private String name;
	private int salary;
	private double salaryd;
	
	
	public Employee(int id, String name, int salary) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
	}


	public Employee() {
		super();
	}


	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public int getSalary() {
		return salary;
	}
	
	public double getSalaryd() {
		return salaryd;
	}


	public void setSalary(int salary) {
		this.salary = salary;
	}
	
	public void setSalary(double salaryd) {
		// TODO Auto-generated method stub
		this.salaryd=salaryd;
	}
	
	
	
	//Q1. Write a static void and zero param m1 method in which 
	//we will create an object of Employee class
	//and display data in the same method.
	public static void m1() {
		Employee obj = new Employee();
		obj.id= 1;
		obj.name= "Sam";
		obj.salary = 1000;
		
		System.out.println("Id:"+obj.id+" "+"Name:"+obj.name+" "+"Salary:"+obj.salary);
	}
	
	
	//Q2. Write a main method in which you create an object of an Employee class with some data.
	//Display data of that object in m1 method.
	public void m2(Employee e) {
			System.out.println(e.id+" "+e.name+" "+e.salary);
		}

	//Q3. Write a main method in which you create two Employee objects with some data.
	//Display those two objects' data in m1 method.
	public void m3(Employee e1, Employee e2) {
		System.out.println(e1.id+" "+e1.name+" "+e1.salary);
		System.out.println(e2.id+" "+e2.name+" "+e2.salary);
	}
	
	//Q4. Write an m1() method in which you create an Employee object with some data and return that object. 
	//Catch the returned object in main() and display its data in main().
	public Employee m4() {
		Employee obj = new Employee(3,"Rose",3000);
		return obj;
	}


	
	public void setSalaryd(double salaryd) {
	    this.salaryd = salaryd;
	}


	
	

}
