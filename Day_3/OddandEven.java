package Day_3;

import java.util.Scanner;

public class OddandEven {
	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter the number of element  :");
		int n = sc.nextInt();
		int[] arr = new int[n];
		System.out.println("Enter the element  :");
		for(int i=0;i<n;i++) {
			
			arr[i]=sc.nextInt();
		}
		int odd=0;
		int even=0;
		
		
        for(int i=0;i<n;i++) {
			
			if(arr[i]%2==0) {
				even++;
			}
			else {
				odd++;
			}
		}
        System.out.println("no.of Even :"+even+"  no.of odd  :"+odd);
		
	}
}
