package ArrayPrograms;

import java.util.Arrays;

//by creating a new Array

public class ReverseArray {

	public static void main(String[] args) {
		
		int[] a = {1,2,3,4,5};
		
		int[] reversedArray = reverse(a);
		
		System.out.println(Arrays.toString(reversedArray));
	}
	
	public static int[] reverse(int[] arr)
	{
		int revArray[] = new int[arr.length];
		
		int l = revArray.length-1;
		
		int r=0;
		
		while(r < arr.length)
		{
			revArray[l] = arr[r];
			l--;
			r++;
		}
		
		return revArray;
	}
}
