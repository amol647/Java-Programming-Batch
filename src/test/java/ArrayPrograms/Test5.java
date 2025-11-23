package ArrayPrograms;

import java.util.Arrays;
import java.util.Scanner;

public class Test5 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Size: ");
		
		int size = sc.nextInt();
		
		int[] a = new int[size];
		
		for(int i=0; i<a.length; i++)
		{
			System.out.println("Enter Value: ");
			a[i] = sc.nextInt();
		}
		
		System.out.println(Arrays.toString(a));
		
		sc.close();
	}
	
}
