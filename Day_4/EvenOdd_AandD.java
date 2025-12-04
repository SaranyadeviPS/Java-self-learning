package Day_4;

import java.util.Scanner;

public class EvenOdd_AandD {

	public static void main(String[] args) {
    Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter the number of element  :");
		int n = sc.nextInt();
		int[] arr = new int[n];
		System.out.println("Enter the element  :");
		for(int i=0;i<n;i++) {
		arr[i]=sc.nextInt();
		}
		 int evenCount = 0, oddCount = 0;
	        for (int num : arr) {
	            if (num % 2 == 0)
	                evenCount++;
	            else
	                oddCount++;
	        }
	        int[] even = new int[evenCount];
	        int[] odd = new int[oddCount];
	        int e=0,o=0;
	        for (int num : arr) {
	            if (num % 2 == 0)
	                even[e++] = num;
	            else
	                odd[o++] = num;
	        }
	        
		
		int temp1=0;
		for(int i=0;i<evenCount;i++) {
			for(int j=i+1;j<evenCount;j++) {
				if(even[i]>even[j]) {
					temp1 = even[i];
					even[i]=even[j];
					even[j]=temp1;
				}
			}
		}
		
		int temp2=0;
		for(int i=0;i<oddCount;i++) {
			for(int j=i+1;j<oddCount;j++) {
				if(odd[i]<odd[j]) {
					temp2 = odd[i];
					odd[i]=odd[j];
					odd[j]=temp2;
				}
			}
		}
		


		e=0;
		o=0;
		for(int i=0;i<n;i++) {
			if(i%2==0 && e<evenCount) {
				System.out.print(even[e]);
				e++;
			}
			else if(i%2==1&&o<oddCount)
			{
				System.out.print(odd[o]);
				o++;
				}
			else {
				if(e<evenCount) {
					System.out.print(even[e]);
					e++;
				}
				else {
					System.out.print(odd[o]);
					o++;
				}
			}
			}
			
			}
		}
	


