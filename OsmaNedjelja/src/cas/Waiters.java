package cas;

public class Waiters extends Employees {
	private int overtime;

	public Waiters(String iD, String firstName, String lastName, double hourlyWage, double totalNumOfHWorked,
			int overtime) {
		super(iD, firstName, lastName, hourlyWage, totalNumOfHWorked);
		this.overtime = overtime;
	}

	public int getOvertime() {
		return overtime;
	}

	public void setOvertime(int overtime) {
		this.overtime = overtime;
	}

	public double Wage() {
		double base = 4 * totalNumOfHWorked * HourlyWage;
		double overtimePay = overtime * HourlyWage * 1.2 * 4;
		return base + overtimePay;
	}

	@Override
	public String toString() {
		return "Waiter [Overtime: " + overtime + ", Wage: " + Wage() + ", ID: " + getID() + "]";
	}
}
