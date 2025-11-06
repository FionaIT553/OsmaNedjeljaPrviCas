package cas;

public class Employees {
	
	private String ID;
	private String FirstName;
	private String LastName;
	protected double HourlyWage;
	protected double totalNumOfHWorked;
	
	public Employees(String iD, String firstName, String lastName, double hourlyWage, double totalNumOfHWorked) {
		super();
		ID = iD;
		FirstName = firstName;
		LastName = lastName;
		HourlyWage = hourlyWage;
		this.totalNumOfHWorked = totalNumOfHWorked;
	}

	public String getID() {
		return ID;
	}

	public void setID(String iD) {
		ID = iD;
	}

	public String getFirstName() {
		return FirstName;
	}

	public void setFirstName(String firstName) {
		FirstName = firstName;
	}

	public String getLastName() {
		return LastName;
	}

	public void setLastName(String lastName) {
		LastName = lastName;
	}

	public double getHourlyWage() {
		return HourlyWage;
	}

	public void setHourlyWage(double hourlyWage) {
		HourlyWage = hourlyWage;
	}

	public double getTotalNumOfHWorked() {
		return totalNumOfHWorked;
	}

	public void setTotalNumOfHWorked(double totalNumOfHWorked) {
		this.totalNumOfHWorked = totalNumOfHWorked;
	}

	@Override
	public String toString() {
		return "Employees ID: " + getID() + ", FirstName: " + getFirstName() + ", LastName: "
				+ getLastName() + ", HourlyWage: " + getHourlyWage() + ", TotalNumOfHWorked:"
				+ getTotalNumOfHWorked() + "]";
	}
	
	

}
