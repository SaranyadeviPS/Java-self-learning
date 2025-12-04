package Day_2;

import java.util.Scanner;

public class Ex2 {
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number of rows & cols  :");
		int n=sc.nextInt();
		for(int i=0;i<n;i++) {
			for(int k=i;k<n;k++) {
				System.out.print(" ");
			}
			for(int j=1;j<=i;j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
		sc.close();
	}
}
