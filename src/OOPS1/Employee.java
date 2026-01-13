package OOPS1;

public class Employee {
	int eid;
	String name;
	String job;
	int salary;
	
	void display() {
		System.out.println(eid);
		System.out.println(name);
		System.out.println(job);
		System.out.println(salary);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee emp=new Employee();
		emp.eid=100;
		emp.name="Pooja";
		emp.salary=50000;
		emp.job="analyst ";
		emp.display();
		
		
		Employee emp1=new Employee();
		emp1.eid=101;
		emp1.job="Manager";
		emp1.name="Master";
		emp1.salary=100000;
		emp1.display();

	}

}
