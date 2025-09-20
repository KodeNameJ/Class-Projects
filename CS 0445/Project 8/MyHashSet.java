import java.io.*;
import java.util.*;

public class MyHashSet implements HS_Interface
{
	
	int bucket;
	int[] count;
	Node[] newList;
	int[] array = {1,36,1296,46656,1679616,60466176,176782336,364164096,109907456,956668416,440062976,842267136,321616896,578208256,815497216,357899776,884391936};
	Node[] list;
	final int MAX = 10;
	
	public MyHashSet( int numBuckets )
	{
		bucket = numBuckets;
		list = new Node[bucket];
		count = new int[bucket];
		
	}
	
	private int hash( String key )
	{
		
		int sum = 0;
		
		for (int i = 0; i < key.length(); i++)
		{
			if (i <= 16)
			{
				sum += ( ( (int) key.charAt(key.length() - i - 1) ) * ( array[i] % bucket) ) % bucket;
			}
			else
			{
				sum += ( ( (int) key.charAt(key.length() - i - 1) ) *  power(i) ) % bucket;
			}
			
		}
		
		return sum % bucket;

	}
	
	private int power(int number)
	{
		
		int num = 884391936;
		
		for (int i = 0; i < number - 16; i++)
		{
			num = ( num * 36 ) % bucket;
		}
		
		return num;		
	}
	

	
	public boolean add( String key )// dupes must be rejected and return false
	{
		int num = hash( key );
		
		if ( contains ( key , num ) != null ) {return false;}
		
		list[num] = new Node(key,list[num]);
		count[num]++;
		
		if (count[num] >= MAX){upHash();}
		
		return true;	
	
	}
	
	private void upAdd( String key)
	{
		int num = hash(key);
		newList[num] = new Node(key,newList[num]);
		count[num]++;
	}
	
   
	public boolean remove( String key ) // if not found return false else remove & return true
	{
		int num = hash(key);
		
		if (list[num] == null) {return false;}
		
		if (list[num].data.equals(key))
		{
			if (list[num].next == null) {list[num] = null;}
			else {list[num] = list[num].next;}
			count[num]--;
			return true;			
		}
		
		for (Node curr = list[num]; curr.next != null; curr = curr.next)
		{
			if (curr.next.data.equals(key))
			{
				curr.next = curr.next.next;
				count[num]--;
				return true;
			}
		}
		
		return false;

	}
   
	public boolean contains( String key ) // true if foound false if not
	{
		int num = hash( key );
		
		return contains( key, num ) != null;
	}
	
	private Node contains( String key , int num )
	{
		if ( list[num] == null ) {return null;}
		
		if ( list[num].data.equals(key) ) {return list[num];}
		
		for (Node curr = list[num]; curr != null; curr = curr.next)
		{
			if ( curr.next != null && curr.next.data.equals(key)) {return curr;}
		}
		
		return null;
		
	}
   
	public boolean isEmpty() // use the call to size
	{
		return size() == 0;
	}
	
	private void upHash()
	{
		bucket = bucket * 2;
		
		newList = new Node[bucket];
		count = new int[bucket];
		
		for (int i = 0; i < list.length; i++)
		{
			if (list[i] == null) {continue;}
			
			for (Node curr = list[i]; curr != null; curr = curr.next)
			{
				upAdd(curr.data);	
			}
		}
		
		list = newList;
		
		
	}
   
	public int size() // number of keys currently stored in the container
	{
		int sum = 0;
		
		for (int x : count)
		{
			sum += x;
		}
		
		return sum;
	}
	
	public void clear()
	{
		list = new Node[bucket];	
	}
   
	
	
	
	
	
	
	

	}


class Node
{
  String  data;
  Node next;

  public Node()
  {
    this( null, null );
  }

  public Node(String data)
  {
    this( data, null );
  }

  public Node(String data, Node next)
  {
	this.data = data;
	this.next = next;
  }

	 
}
