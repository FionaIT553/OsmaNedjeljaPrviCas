package cas;


public class TestClass {

	public static void main(String[] args) {
		Restaurant r = new Restaurant("Bistro Nova", "Main Street 12", "12345678");

		r.addEmployee(new Waiters("20113", "James", "Smith", 15.0, 40, 5));
		r.addEmployee(new Chef("32211", "Gordon", "Ramsey", 25.0, 45, 1500));
		r.addEmployee(new Managers("87776", "Marko", "Markovic", 20.0, 38, 200));

		r.printPayroll();
	}
}
		
		
		
	