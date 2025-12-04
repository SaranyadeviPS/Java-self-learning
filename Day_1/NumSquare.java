package Day_1;

import java.util.Scanner;

public class NumSquare {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number of col & row :");
		int num=sc.nextInt();
		int n=1;
		for(int i=1;i<=num;i++) {
			for(int j=1;j<=num;j++) {
				System.out.print(n+" ");
				n++;
			
			}
			System.out.println();
		
		}
		sc.close();


	}

}
