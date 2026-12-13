package week01_javabasics;

public class Reverse_Palindrome_Sum {
	
	public static void main(String[] args)
	{
		int[] tests= {12345,1221,123};
		
		for(int val : tests)
		{
			int reversed = reverse(val);
			
			System.out.println( val + " Reversed :" + reversed + ", Palindrome : " + (val == reversed) + ", Sum of digits :"
			 + sumOfDigits(val));
		}
		
	}
	
	static int reverse(int n)
	{
		int rev =0;
		while( n !=0)
		{
			rev = rev * 10 + n % 10;  //number % 10 → extracts the last digit.
			n /=10;                   //number / 10 → removes the last digit (integer division).
		} 
		return rev;
		
		/*Suppose number = 1234.
			Iteration	     number % 10 (digit)	     reversed = reversed * 10 + digit	    number / 10
				1	                4	                          4	                               123
				2	                3                             43	                           12
                3	                2	                          432	                           1
                4	                1	                          4321	                           0
				*/
	}
	
	static int sumOfDigits(int n)
	{
		int sum =0;
		
		while(n>0)
		{
			sum +=n%10; // sum +last digit
			n/= 10;
		}
		return sum;
	}

}
