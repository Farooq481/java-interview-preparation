package week01_javabasics;

public class PrimeNumber {
	
	public static void main(String[]args)
	{
		int tests [] = {2,5,8,45,56,97,100};
		
		for(int val : tests)
		{
			System.out.println("The number " + val + " is : " + (isPrime(val)?"Prime" : "Not Prime"));
		}
	}
	
	static boolean isPrime(int n)
	{
		if(n<2)return false;
		
		for(int i=2;(long) i*i<=n;i++)
		{
			if(n%i == 0) return false;
		}
		return true;
	}

}
