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
		
		
		System.out.println("Q11");
		Test obj3 = new Test();
		Employee e4 = new Employee();
		obj3.printEmployee(e4);
		
		System.out.println("Q12");
		Test obj4 = new Test();
		Employee e5 = new Employee();
		obj4.setEmployeeData(e5, 21, "Varsha", 100000);
		
		System.out.println("Q13");
		System.out.println(obj4.isHighEarner(e5));
		
		
		System.out.println("Q14");
		Test obj5 = new Test();
		Employee e6 = new Employee(14,"Sam",10000);
		Employee e7 = new Employee(15,"Samual",100000);
		Employee e8= obj5.compareSalary(e6, e7);
		System.out.println(e8.getId()+" "+e8.getName()+" "+e8.getSalary());
		
		
		System.out.println("Q15");
		Test obj6 = new Test();
		Employee e9 = new Employee(12,"Rosh",12000);
		Employee e10 = obj6.getEmployeeCopy(e9);
		System.out.println(e10.getId()+" "+e10.getName()+" "+e10.getSalary());

		
		System.out.println("Q16");
		Test t = new Test();
		Employee emp1 = new Employee(116,"David",1000);
		Employee emp2 = new Employee(117,"Raj",2000);
		t.swapSalaries(emp1, emp2);
		
		
		System.out.println("Q17");
		Test t11 = new Test();
		Employee emp3 = new Employee(118,"Dante",1000);
		Employee e11= t11.promoteEmployee(emp3, 5);
		System.out.println("After Promotion:"+e11.getSalary()+" Name:"+e11.getName()+" Id:"+e11.getId());
		
		System.out.println("Q18");
		Test t12 = new Test();
		Employee e12 = new Employee(18,"Don",1000);
		t12.changeEmployeeName(e12, "Judge Don");
		
		
		System.out.println("Q19");
		Test t13 = new Test();
		Employee e13 = new Employee(111,"Mona",10000);
		double result = t13.getAnnualSalary(e13);
		System.out.println("Annual Salary: "+result);
		
		System.out.println("Q20");
		Test t14 = new Test();
		Employee e14 = new Employee(112,"Monika",5000);
		double bonus = t14.calculateBonus(e14);
		System.out.println("Annual Bonus: "+bonus);
		
		System.out.println("Q21");
		Test t15 = new Test();
		Employee e15 = new Employee(113,"Ram",50000);
		System.out.println(t15.isSalaryValid(e15));
		
		System.out.println("Q22");
		Test t16 = new Test();
		Employee e16 = new Employee(114,"Shyam",2000);
		t16.temporaryRaise(e16, 5);
		System.out.println("Salary after method call: " + e16.getSalary());
		
		
		System.out.println("Q23");
		Test t17 = new Test();
		Employee employee1 = new Employee(1,"Ram",1000);
		Employee employee2 = new Employee(2,"Eam",2000);
		t17.compareByName(employee1, employee2);
		
		System.out.println("Q24");
		Test t18 = new Test();
		Employee employee3 = new Employee(3,"Manish",100000);
		int tax =t18.getTax(employee3);
		System.out.println("Tax Amount: "+tax);
		
		System.out.println("Q25");
		Test t19 = new Test();
		Employee employee4 = new Employee(4,"Bhumi",50000);
		t19.welcome(employee4);
		
	}

}
