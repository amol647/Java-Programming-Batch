package ArrayPrograms;

import java.util.Arrays;

public class SecondMaxOfAnArray {

//	public static int secondMax(int arr[])
//	{
//		
//		int maxEle= Integer.MIN_VALUE;
//		
//		for(int i=0; i<arr.length; i++)
//		{
//			if(arr[i] > maxEle)
//			{
//				maxEle = arr[i];
//			}
//		}
//		
//		Arrays.sort(arr);
//		
//		return arr[];
//		
//	}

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
		
		Arrays.sort(arr);
		
	}		
	}
	


