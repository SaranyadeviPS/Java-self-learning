package Day_2;

import java.util.Scanner;

public class Task5 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		
		for(int i=1;i<=n;i++) {
			for(int k=1;k<=i-1;k++) {
				System.out.print(" ");
			}
			for(int j=1;j<=n-i+1;j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
		
		for(int u=2;u<=n;u++) {
			for(int k=1;k<=n-u;k++) {
				System.out.print(" ");
			}
			for(int j=1;j<=u;j++) {
				System.out.print("* ");
			}
			
			System.out.println();
		}
		sc.close();
	}

}
