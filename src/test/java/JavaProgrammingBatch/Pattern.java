package JavaProgrammingBatch;

public class Pattern {

	public static void DownPyramid() {
		
		int n = 4;

		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <= n * 2 - 1; j++) {
				if (i <= j && i + j <= n * 2)
					System.out.print("* ");
				else
					System.out.print("  ");
			}

			System.out.println();
		}
	}
	
	
	
public static void Diamond() {
		
		int n = 4;

		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <= n * 2 - 1; j++) {
				if (i <= j && i + j <= n * 2)
					System.out.print("* ");
				else
					System.out.print("  ");
			}

			System.out.println();
		}
		
		System.out.println();
		
		int k=5;
		
		for (int i = 1; i <= k; i++) {
			for (int j = 1; j <= n * 2 - 1; j++) {
				if (i <= j && i + j <= n * 2)
					System.out.print("* ");
				else
					System.out.print("  ");
			}

			System.out.println();
		}
	}
	
	

public static void Name() {
	
	int n = 7;
	
	for (int i = 0; i < n; i++) {
        // Letter A
        for (int j = 0; j < n; j++) {
            if ((j == 0 || j == n - 1) && i != 0 || (i == 0 && j > 0 && j < n - 1) || i == n / 2)
                System.out.print("*");
            else
                System.out.print(" ");
        }
        
        System.out.println();
        
        
        for (int j = 0; j < n; j++) {
            if (j == 0 || j == n - 1 || (i == j && i <= n / 2) || (i + j == n - 1 && i <= n / 2))
                System.out.print("*");
            else
                System.out.print(" ");
        }
        
        
        System.out.print("   "); 

        for (int j = 0; j < n; j++) {
            if ((i == 0 || i == n - 1) && j > 0 && j < n - 1 ||
                (j == 0 || j == n - 1) && i > 0 && i < n - 1)
                System.out.print("*");
            else
                System.out.print(" ");
        }
	}
	
	System.out.println();
	
	
}

	public static void main(String[] args) {
//		DownPyramid();
		
//		Diamond();
		
		Name();
		
	}

}
