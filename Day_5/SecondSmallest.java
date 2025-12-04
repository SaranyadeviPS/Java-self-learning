package Day_5;

import java.util.Scanner;

public class SecondSmallest {
	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
				
				System.out.println("Enter the number of element  :");
				int n = sc.nextInt();
				int[] arr = new int[n];
				System.out.println("Enter the element  :");
				for(int i=0;i<n;i++) {
					
					arr[i]=sc.nextInt();
				}
				int min=arr[0];
				int smin=arr[1];
				for(int i=0;i<n;i++) {
					if(arr[i]<min) {
						smin=min;
						min=arr[i];
					}
					else if(arr[i]<smin && arr[i]!=min) {
						smin=arr[i];
					}
					
				}
				System.out.println("Second Smallest :"+smin);
}
}
