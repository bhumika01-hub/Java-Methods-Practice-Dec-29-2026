package main;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Q1");
		Employee.m1();
		
		System.out.println("Q2");
		
		Employee obj = new Employee(111,"Sami",1000);
		obj.m2(obj);
		
		System.out.println("Q3");
		
		Employee obj1 = new Employee(1,"Bhumi",1000);
		Employee obj2 = new Employee(2,"Rosh",2000);
		obj1.m3(obj1, obj2);
		
		System.out.println("Q4");
		Employee e	= new Employee();
		e = e.m4();
		System.out.println(e.getId()+" "+e.getName()+" "+e.getSalary());
		
		System.out.println("Q5");
		Employee e1=Test.m5();
		System.out.println(e1.getId()+" "+e1.getName()+" "+e1.getSalary());
		
		
		System.out.println("Q6");
		Test t1	= new Test();
		Employee emp = t1.m6();
		System.out.println(emp.getId()+" "+emp.getName()+" "+emp.getSalary());

		System.out.println("Q7");
		Demo d = new Demo();
		d.m72();
		
		System.out.println("Q8");
		d.m82();
		
		System.out.println("Q9");
		Employee e2 = Demo.m92();
		System.out.println(e2.getId()+" "+e2.getName()+" "+e2.getSalary());
		
		
		System.out.println("Q10");
		Demo object = new Demo();
		Employee e3 = object.m102();
		System.out.println(e3.getId()+" "+e3.getName()+" "+e3.getSalary());
		
		
		
		
		
		
		
		
		
	}

}
