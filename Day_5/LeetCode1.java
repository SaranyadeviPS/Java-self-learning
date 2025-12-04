package Day_5;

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
                int arr1[]=new int[n];
				int an =0;
				for(int i=0;i<n;i++) {
					for(int j=i+1;j<n;j++) {
						if(arr[i]!=arr[j]) {
							arr1[i]=arr[j];
							an++;
						}
					}
				}
				for(int i=0;i<an;i++) {
					
						System.out.println("Max  :"+arr1[i]);
					}
				
				int temp=0;
				for(int i=0;i<an;i++) {
					for(int j=i+1;j<an;j++) {
						if(arr1[i]>arr1[j]) {
							temp = arr1[i];
							arr1[i]=arr1[j];
							arr1[j]=temp;
						}
					}
				}
				
				for(int i=0;i<an;i++) {
					if(i==tg) {
						System.out.println("Min  :"+arr1[i-1]);
					}
				}
				
				int temp2=0;
				for(int i=0;i<an;i++) {
					for(int j=i+1;j<n;j++) {
						if(arr1[i]<arr1[j]) {
							temp2 = arr1[i];
							arr1[i]=arr1[j];
							arr1[j]=temp2;
						}
					}
				}
				
				for(int i=0;i<an;i++) {
					if(i==tg) {
						System.out.println("Max  :"+arr1[i-1]);
					}
				}
				

	}
}
