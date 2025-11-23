package ArrayPrograms;

import java.util.Arrays;

//Without creating a new Array

public class ReverseArray2 {

	public static void main(String[] args) {
		
		int arr[] = {1, 2, 3, 4, 5};
		
		int left = 0;
		
		int right = arr.length-1;
		
		int temp=0;
		
		while(right > left)
		{
			temp = arr[left];
			arr[left] = arr[right];
			arr[right] = temp;
			left++;
			right--;
		}
		
		System.out.println(Arrays.toString(arr));
	}
	
}
