package Day_4;

import java.util.Scanner;

public class LeetCode2 {
	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter the number of element  :");
		int n = sc.nextInt();
		
		int[] arr = new int[n];
		System.out.println("Enter array one the element  :");
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		
		int arr1[]=new int[n];
		System.out.println("Enter array two the element  :");
		for(int i=0;i<n;i++) {
			arr1[i]=sc.nextInt();
		}
		
		int sum=0;
		int carry=0;
		int add=0;
		
		for(int i=0;i<n;i++) {
			sum=arr[i]+arr1[i]+add;
			if((sum>10 || sum==10 && (i!=n-1) )) {
				carry=sum%10;
				sum=carry;
				System.out.print(sum);
				add=1;
				
			}
			
			else {
				System.out.print(sum);
				add=0;
			}
			if(i==n-1) {
				System.out.println("    Carry :"+(arr[i]+arr1[i]+add)/10);
			}
		}
	}
}
