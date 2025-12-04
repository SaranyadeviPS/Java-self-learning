package Day_2;

import java.util.Scanner;

public class Task10 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the value  :");
		int n=sc.nextInt();
		
		for (int i = 1; i <= n; i++) {           
            for (int j = 1; j <= n; j++) {       
                if (j == i || j == n - i + 1)    
                    System.out.print(j);
                else
                    System.out.print(" ");
            }
            System.out.println();                
        }
}
}