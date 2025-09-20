import java.io.*;
import java.util.*;
import java.lang.*;

public class MyHashSet
{
	private int numBuckets;
	// private Bucket[] buckets; // YOU MUST DESIGN THIS CLASS FOR PROJECT
	private int[] bucketSizes;
	private int idealBucketSize;
	private int size; // # keys stored in set
	private static int[] powers = {1 , 27 , 729 , 19683 , 531441 , 4348907 , 2420489 , 353203 , 4536481 , 2484987 , 2094649 , 1555523 , 1999121 , 3976267 , 2359209 , 3698643};

	public MyHashSet( int numBuckets, int idealBucketSize )
	{	size=0;
		this.numBuckets = numBuckets;
		this.idealBucketSize = idealBucketSize;
		bucketSizes = new int[numBuckets]; // OF KEYS IN EACH [i] BUCKET
	}
	// KEYS ARE -NOT- REALLY BEING ADDED IN THIS LAB. JUST HASHED, AND BUCKET COUNTER INCREMENTED
	public boolean add( String key )
	{
		int h = hashOf( key, numBuckets ); // h MUST BE IN [0..numBuckets-1]
		++bucketSizes[h];
		++size;
		return true;
	}
	// RETURNS INT IN RANGE [0..numBuckets-1]
	private int hashOf( String key, int numBuckets ) // h MUST BE IN [0..numBuckets-1]
	{
		
		StringBuilder s = new StringBuilder(key);
		String newKey = s.reverse().toString();

		
		int sum = 0;//0.231

		
		
		for (int i = 0; i < newKey.length(); i++) //8.753
		{
			char letter = newKey.charAt(i);
			if (letter >= 'a' && letter <= 'z')
				sum += (intReducer(27,i,numBuckets) * ( ( (int) (letter)) - 96)) % numBuckets;

		}

		
		return sum % numBuckets; //4.285
		
		//return 1;
	}
	
	 public static int intReducer(int base, int power, int bucket)
	{
		
		if ( power <= 15) {return powers[power];}
		
		else { return (27 * intReducer(base,power-1,bucket)) % bucket;}

	}
	
	public void printStats()
	{
		System.out.format("#OfBucket: %d idealBucketSize: %d #OfKeysHashed: %d\n", bucketSizes.length, idealBucketSize, size() );
		
		if (bucketSizes.length < 100 )  System.out.println("Bucket  Size   +/- ");
		if (bucketSizes.length < 100 ) System.out.println("-------------------");
		int minBucketSize=bucketSizes[0], maxBucketSize=bucketSizes[0];
		
		for (int i=0 ; i<numBuckets ; ++i)
		{
			if (bucketSizes.length < 100 ) System.out.format("%5d %5d  %5d\n",i,bucketSizes[i],bucketSizes[i]-idealBucketSize );
			if ( bucketSizes[i] > maxBucketSize )
				maxBucketSize=bucketSizes[i];
			else if ( bucketSizes[i] < minBucketSize )
				minBucketSize=bucketSizes[i];
		}
		if (bucketSizes.length < 100 )  System.out.println("-------------------");
		System.out.format("minBucketSize %d  maxBucketSize %d\n",minBucketSize,maxBucketSize);
		System.out.format("stdDev %4.2f  var %4.2f\n",stdDev(bucketSizes),variance(bucketSizes) );
		
		
		
		
	}
  
	// Function for calculating variance 
	double variance(int a[]) 
	{ 

		int sum = 0; 
		for (int i = 0; i < a.length; i++) 
			sum += a[i]; 
		double mean = (double)sum / (double)a.length; 
  
		double sqDiff = 0.0; 
		for (int i = 0; i < a.length; i++)  
			sqDiff += (a[i] - mean) * (a[i] - mean); 
		return sqDiff / a.length; 
	} 
  
	double stdDev(int a[]) 
	{ 
		return Math.sqrt(variance(a)); 
	} 
	public int size()
	{
		return size;
	}
} //END MYGRAPH CLASS


