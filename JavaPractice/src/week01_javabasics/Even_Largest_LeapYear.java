package week01_javabasics;

public class Even_Largest_LeapYear {
	
	// Even or odd program
	
	public static void main(String[]args)
	{
		// Even or odd
		int n= 17;
		System.out.println("The number " + n + ", is "+ (n%2==0 ?"even":"odd"));
		
		// Largest among 3 numbers
		
		int x=12, y= 20, z = 16;
		
		int largest = x;
		
		if(y>largest) largest = y;
		if(z>largest) largest =z;
		
		System.out.println("Largest among "+ x + "," + y + ","+" and "+z + " are :" + largest);
		// Using math method
		System.out.println("Largest among "+ x + "," + y + ","+" and "+z + " are :" + Math.max(x, Math.max(y,z)));
		
		// LeapYear
		
		int[] years = {2026,2027,2028,2029};
		for(int year : years)
		{
			System.out.println(year + " is Leap Year? "+ isLeap(year));
		}
		
		
	}
	static boolean isLeap(int year)
	{
		return ( year %4 ==0 && year %100 !=0)|| year % 400 ==0;
	}
	
	
	
}
