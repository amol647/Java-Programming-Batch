package ArrayPrograms;

public class MaxOfAnArray {

	public static int max(int arr[])
	{
		
		int maxEle= Integer.MIN_VALUE;
		
		for(int i=0; i<arr.length; i++)
		{
			if(arr[i] > maxEle)
			{
				maxEle = arr[i];
			}
		}
		
		return maxEle;
		
	}

	public static void main(String[] args) {
		
		int[] arr = {89,24,39,2930};
		
		int maxElement = max(arr);
		System.out.println(maxElement);
		
	}
	
}
