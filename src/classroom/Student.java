package classroom;

public class Student {
	
  static int add (int a, int b) {
		return a+b;
	}
	
	 static int sub( int a , int b) {
		return   a-b;
		
	}
	
static int  mult(int a, int b) {
	return a+b;
		
	}
	
	 static double div( int a,int b ) {
		 return  a+b;	
		
	}

	public static void main(String[] args) {
		int result1=add(99,22);
		
     int result2=sub(result1,98);
		

	int result3=mult(result2,72);
		

		double result4=div(result3,22);
		
System.out.println(result4);
	}

}
