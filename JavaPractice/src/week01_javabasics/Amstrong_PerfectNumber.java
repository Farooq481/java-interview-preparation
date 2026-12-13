package week01_javabasics;

public class Amstrong_PerfectNumber {
	
	public static void main (String[] args)
	{
		System.out.println(" Amstong numbers below 1000 are : ");
		
		for(int i=0; i<1000 ; i++)
		{
			if(isAmstrong(i))
			{
				System.out.println(i+ " ");
			}
		}
		
		System.out.println("\n\nPerfect numbers below 10000:");
		
		for(int i=1;i<10000;i++)
		{
			if(isPerfect(i))
			{
				System.out.println(i+ " ");
			}
		}
		
	}
	
	static boolean isAmstrong(int n)
	{
		int orginal = n; //Because n keeps changing inside the loop. We need the original number for the final comparison.
		int sum =0;
		int digits = String.valueOf(n).length(); // String.valueOf(n)Converts the integer into a String.
		                                               //.length()Counts the number of characters in that String)
		
		while(n>0)
		{
			int digit = n % 10;
			sum += (int)Math.pow(digit, digits); //Math.pow() calculates the power.
			
			n /=10;
		}
		return sum == orginal;
		
	}
	
	static boolean isPerfect(int n)// A perfect number is a number whose sum of proper divisors (excluding itself)
	                                 // equals the original number.
	{
		int sum =0;
		for(int i=1;i<= n/2;i++) //No proper divisor of a positive integer can be greater than half of that integer. 
			                     // This avoids unnecessary iterations.
		{
			if(n %i == 0)
			{
				sum +=i;
			}
		}
		
		return sum == n;
	}

}
