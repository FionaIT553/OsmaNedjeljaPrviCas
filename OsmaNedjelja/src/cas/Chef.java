package cas;

public class Chef extends Employees {
private int FixedWage = 1500;

public Chef(String iD, String firstName, String lastName, double hourlyWage, double totalNumOfHWorked, int fixedWage) {
	super(iD, firstName, lastName, hourlyWage, totalNumOfHWorked);
	FixedWage = fixedWage;
}

public int getFixedWage() {
	return FixedWage;
}

public void setFixedWage(int fixedWage) {
	FixedWage = fixedWage;
}
public double Wage() {
double	Wage ;
return Wage  = 1500+4*totalNumOfHWorked*HourlyWage;	
}

@Override
public String toString() {
	return "Chef [FixedWage: " + FixedWage + ", Wage: " + Wage() + ", ID= " + getID() + ", FirstName= "
			+ getFirstName() + ", LastName= " + getLastName() + "]";
}





}
