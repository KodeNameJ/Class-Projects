import java.io.*;
import java.util.*;

public class Knapsack
{
	
	public static void main( String[] args ) throws Exception
	{
		
		int[] array = new int[16];
		int count = 0;
		int target = 0;
		
		
		Scanner scanner = new Scanner(new File (args[0]) );
		
		while (scanner.hasNextInt())
		{
			if (count == 16)
			{
				System.out.println();
				target = scanner.nextInt();
				System.out.println(target);
				break;
			}
			array[count++] = scanner.nextInt();
			System.out.print(array[count-1] + " ");
	
		}

		

		for (int bitmap = 0; bitmap <= 0xFFFF; bitmap++)
		{
			
			int sum = 0;
			String list = "";
			
			for (int i = 15; i >= 0; i--)
			{
				if ((bitmap >> i) % 2 == 1)
				{
					list += array[i] + " ";
					sum += array[i];				
				}
				
			}			
			
			if (sum == target) {System.out.println(list);}
			
		}

		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
}