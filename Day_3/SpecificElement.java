package Day_3;

import java.util.Scanner;

public class SpecificElement {
	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter the number of element  :");
		int n = sc.nextInt();
		int[] arr = new int[n];
		System.out.println("Enter the element  :");
		for(int i=0;i<n;i++) {
			
			arr[i]=sc.nextInt();
		}
		System.out.println("Enter the specified element  :");
		int se = sc.nextInt();
		
		int count=0;
		
		for(int i=0;i<n;i++) {
			
			if(arr[i]==se) {
				count++;
			}
			
		}
        System.out.println("Count  :"+count);
		
		
	}
}
