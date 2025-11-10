package assignments;

public class EmpGroups {

	public static void main(String[] args) {
		EmployessClass EmployessClass = new EmployessClass();

		String[] employeeNames = { EmployessClass.empNameOne, EmployessClass.empNameTwo, EmployessClass.empNameThree };
		int[] employeeIds = { EmployessClass.empID, EmployessClass.empIDTwo, EmployessClass.emmIdThree };
		
		  
		System.out.println("Employyee Name: "+employeeNames[0]+", Employee ID: "+employeeIds[0] );
		System.out.println("Employyee Name: "+employeeNames[1]+", Employee ID: "+employeeIds[1]);
		System.out.println("Employyee Name: "+employeeNames[2]+",Employee ID: "+employeeIds[2]);

	}
}
