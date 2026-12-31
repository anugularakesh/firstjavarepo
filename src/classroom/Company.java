package classroom;

public class Company {

	String employeename;
	double salary;
	String companyname;
	
	Company(String employeename, double salary,String companyname){
		
		this.employeename=employeename;
		this.salary=salary;
		this.companyname=companyname;
		
	}
	
	
	public static void main(String[] args) {
		System.out.println("main methos started");
		
		
		Company aCompany = new Company("rakesh",10000000,"tata");
		aCompany.Companyinfo();
		

	}
	
	void Companyinfo() {
	System.out.println("name of employee:" + employeename);
	System.out.println("salary of  employee:" + salary);
	
	System.out.println("nmae of comapany:" + companyname);
	
		
	
	}
	
	
	
	
	
	
	

}
