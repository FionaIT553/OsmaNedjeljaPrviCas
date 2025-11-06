package cas;

public class Managers extends Employees {
private int BaseAmount;

public Managers(String iD, String firstName, String lastName, double hourlyWage, double totalNumOfHWorked,
		int baseAmount) {
	super(iD, firstName, lastName, hourlyWage, totalNumOfHWorked);
	BaseAmount = baseAmount;
}

public int getBaseAmount() {
	return BaseAmount;
}

public void setBaseAmount(int baseAmount) {
	BaseAmount = baseAmount;
}
public double Wage() {
	double Wage;
	return Wage = 1300 + 4 * totalNumOfHWorked* HourlyWage + BaseAmount;
	
}

@Override
public String toString() {
	return "Managers [BaseAmount=" + BaseAmount + ", Wage= " + Wage() + ", ID= " + getID() + ", FirstName= "
			+ getFirstName() + "]";
}


}
