
package Project;

public class Main {
	public static void main(String[] args) {
		PayrollySystem payrollSystem = new PayrollySystem();

		FullTimeEmployee emp1 = new FullTimeEmployee("Prabhu", 1, 50000.0);
		FullTimeEmployee emp2 = new FullTimeEmployee("sunil",2,60000.0);
		PartTimeEmployee emp3 = new PartTimeEmployee("Ravi", 3, 80, 200.0);

		payrollSystem.addEmployee(emp1);
		payrollSystem.addEmployee(emp2);
		payrollSystem.addEmployee(emp3);
		payrollSystem.displayEmployee();
		System.out.println("Initial Emplloyee Details: ");
		payrollSystem.displayEmployee();
		System.out.println("Remove Employee");
		payrollSystem.removeEmployee(2);
		payrollSystem.removeEmployee(3);
		System.out.println("Remaing Employee Details: ");
		
		
		payrollSystem.displayEmployee();

	}
}
