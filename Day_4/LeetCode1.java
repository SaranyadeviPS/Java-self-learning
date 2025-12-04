package Day_4;

import java.util.Scanner;

public class LeetCode1 {

	public static void main(String[] args) {
Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter the number of element  :");
		int n = sc.nextInt();
		int[] arr = new int[n];
		System.out.println("Enter the element  :");
		for(int i=0;i<n;i++) {
			
			arr[i]=sc.nextInt();
		}
		System.out.println("Enter the Target  :");
		int tg = sc.nextInt();
		
		int sum=0;
		
		for(int i=0;i<n;i++) {
			for(int j=0;j<n;j++) {
			if(arr[i]!=arr[j]) {
			sum=arr[i]+arr[j];
			if(sum==tg) {
				System.out.print(i+" ");
				//System.out.print(j);
				}
			}
			
		}
			//System.out.println();
			
		}
	}
}


