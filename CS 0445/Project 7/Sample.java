import java.io.*;
import java.util.*;

public class Sample{

     public static void main(String []args){
        String key = "JACOB";
		String newKey = "";
		
        for (int i = key.length() - 1; i >= 0; i-- )
		{newKey += key.substring(i,i+1); 
		}
		
		System.out.println("a" > "b");
		
     }
	 
	 public static int intReducer(int base, int power, int bucket)
	{
		
		if ( Math.pow(base,power) < bucket ) {return (int) Math.pow(base,power);}
		/////Improve here if needed
		
		if ( power == 4 ){return 531441;}
		
		else { return (27 * intReducer(base,power-1,bucket)) % bucket;}
	}
	
	public static int[] initializer(power,numBuckets)
	{
		
		int[] array = new int[power+1];
		array[0] = 1;
		
		for (int i = 1;i < array.length; i++)
		{
			array[i] = (array[i-1] * 27) % numBuckets
			
		}
		
		
		return array;
		
		
		
		
	}
	
}