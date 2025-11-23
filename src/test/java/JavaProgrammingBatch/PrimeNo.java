package JavaProgrammingBatch;

public class PrimeNo {
	
	public static boolean isPrime(int num)
	{
		for(int i=1; i<=num; i++)
		{
			if(num%i==0)
			{
				return false;
			}
		}
		
		return true;
	}

	
	public static void main(String[] args) {
		int n=15;
		
		for(int i=2; i<=n; i++)
		{
			if(isPrime(i))
			{
				System.out.println(i);
			}
		}
	}
	
}
