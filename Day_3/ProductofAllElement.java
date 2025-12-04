package Day_3;

import java.util.Scanner;

public class ProductofAllElement {
	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter the number of element  :");
		int n = sc.nextInt();
		int[] arr = new int[n];
		System.out.println("Enter the element  :");
		for(int i=0;i<n;i++) {
			
			arr[i]=sc.nextInt();
		}
		int mul=1;
        for(int i=0;i<n;i++) {
			
			mul=mul*arr[i];
		}
        System.out.println("Product of all element  :"+mul);

	}
}
