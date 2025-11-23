package ArrayPrograms;

public class Test6 {

	public static void main(String[] args) {
		
		int[] a = {1, 20, 2};
		
		//shallow copy
		//we'll copy address of one array to another
		int [] b = a;
		
		a[1] = 2000;
		
		System.out.println(a[1]);
		
	}
	
}
