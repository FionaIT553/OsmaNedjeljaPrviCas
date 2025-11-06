package cas;
import java.util.ArrayList;

public class Restaurant {

	private String name;
	private String address;
	private String PIB;
	private ArrayList<Employees> employees;

	public Restaurant(String name, String address, String PIB) {
		this.name = name;
		this.address = address;
		this.PIB = PIB;
		this.employees = new ArrayList<Employees>();
	}

	public void addEmployee(Employees e) {
		employees.add(e);
	}

	public void removeEmployee(String ID) {
		for (int i = 0; i < employees.size(); i++) {
			if (employees.get(i).getID().equals(ID)) {
				employees.remove(i);
				break;
			}
		}
	}

	public Employees findEmployeeByID(String ID) {
		for (Employees e : employees) {
			if (e.getID().equals(ID)) {
				return e;
			}
		}
		return null;
	}

	public void printPayroll() {
		System.out.println("-------------------------------------------------------------");
		System.out.println("ID\tName\t\tType\t\tHours\tSalary(EUR)");
		System.out.println("-------------------------------------------------------------");
		for (Employees e : employees) {
			double salary = 0;
			String type = "";

			if (e instanceof Waiters) {
				salary = ((Waiters) e).Wage();
				type = "Waiter";
			} else if (e instanceof Chef) {
				salary = ((Chef) e).Wage();
				type = "Chef";
			} else if (e instanceof Managers) {
				salary = ((Managers) e).Wage();
				type = "Manager";
			}

			System.out.println(e.getID() + "\t" + e.getFirstName() + " " + e.getLastName() +
					"\t" + type + "\t" + e.getTotalNumOfHWorked() + "\t" + salary);
		}
		System.out.println("-------------------------------------------------------------");
		System.out.println("Total salary cost: " + totalSalary() + " EUR");
		System.out.println("-------------------------------------------------------------");
	}

	public double totalSalary() {
		double total = 0;
		for (Employees e : employees) {
			if (e instanceof Waiters) total += ((Waiters) e).Wage();
			if (e instanceof Chef) total += ((Chef) e).Wage();
			if (e instanceof Managers) total += ((Managers) e).Wage();
		}
		return total;
	}
}

