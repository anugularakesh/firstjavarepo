package classroom;

import java.util.Scanner;

public class Demo3 {
	

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println(" eneter number");

		int n = sc.nextInt();
		System.out.println(" even number");
		
		for (int i=1; i<=n;i++) {
			
			if ( i % 2==0) {
			
			System.out.println(i);
			
			
			}
		}
		
		
System.out.println(" odd number");
		
		for (int i=1; i<=n;i++) {
			
			if ( i % 2 != 0) {
			
			System.out.println(i);
			
			
			}
		}
		
		
	}

}
