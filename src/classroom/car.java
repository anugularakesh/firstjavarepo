package classroom;

public class car {
	
	
	
	String brand;
	String model;
	double year;

	public car( String brand,String model,double year){
		this.brand=brand;
		this.model=model;
		this.year=year;
		
	
	}
	
	public car( String brand, String model ){
		
	this(brand, model,20098);
		this.brand=brand;
		this.model=model;
		
	}
	
	public static void main(String[] args) {

		car c=new car("tata","nexon",2026);
		
		c.display();
	}

		
		
		void display() {
			System.out.println("brand of the car:" +brand);
			System.out.println("model of the car:" +model);
			System.out.println("year of the car:" +year);
			
			
			
		}
		
		
}
 