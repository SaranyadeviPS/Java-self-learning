package Day_2;

import java.util.Scanner;

public class Task4 {
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the value  :");
		int n=sc.nextInt();
		
		for(int i=1;i<=n;i++) {
			for(int k=1;k<=n-i;k++) {
				System.out.print(" ");
			}
			for(int j=1;j<=i;j++) {
				System.out.print("* ");
			}
			System.out.println();
			
		}
		
		for(int i=2;i<=n;i++) {
			for(int k=1;k<=i-1;k++) {
				System.out.print(" ");
			}
			for(int j=1;j<=n-i+1;j++) {
				System.out.print("* ");
			}
			
			System.out.println();
		}
		
		
		
//		again
		
//		for(int i=1;i<=n;i++) {
//			for(int k=1;k<=n-i;k++) {
//				" "
//			}
//			for(int j=1;j<=i;j++) {
//				"* "
//			}
//		}
//		
//		for(int i=2;i<=n;i++) {
//			for(int k=1;k<=i-1;k++) {
//				" "
//			}
//			for(int j=1;j<=n-i+1;j++) {
//				" *"
//			}
//		}
		
		
		
		
		
		
		

	}
}
