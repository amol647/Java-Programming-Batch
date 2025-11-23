package ArrayPrograms;

import java.util.Arrays;

public class Test8 {

	//Method which accepts an array
	
	public static int[] copy(int[] arr)
	{
		int[] newArr = new int[arr.length];
		
		for(int i=0; i<arr.length; i++)
		{
			newArr[i] = arr[i];
		}
		
		return newArr;

	}
	
	public static void main(String[] args) {
		
		int[] a = {50, 65, 85};
		
		int[] copyArray = copy(a);
		
		System.out.println(Arrays.toString(a));
		System.out.println(Arrays.toString(copyArray));
	}
	
}
