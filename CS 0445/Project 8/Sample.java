import java.io.*;
import java.util.*;

public class Sample
{
	@SuppressWarnings("unchecked")
	public static void main(String[] args) 
	{
		
		Node[] array = new Node[1];
		int num = 0;
		
		add(array,"J");
		add(array,"A");
		add(array,"C");
		add(array,"O");
		add(array,"B");
		
	
		
		for (Node curr = array[num]; curr.next != null; curr = curr.next)
		{
			System.out.println(curr.data);
		}
		
		
		
		
	
		
		
		
		
		
		
		
		
		
	}
	
	public static boolean add(Node[] list, String key )// dupes must be rejected and return false
	{
		int num = 0;
		
		if ( contains (list, key , num ) != null ) {return false;}
		
		list[num] = new Node(key,list[num]);
		
		
		return true;	
	
	}
	
   

   
	public static boolean contains(Node[] list, String key ) // true if foound false if not
	{
		int num = 0;
		
		return contains( list, key, num ) != null;
	}
	
	private static Node contains(Node[] list, String key , int num )
	{
		if ( list[num] == null ) {return null;}
		
		if ( list[num].data.equals(key) ) {return list[num];}
		
		for (Node curr = list[num]; curr != null; curr = curr.next)
		{
			if ( curr.next != null && curr.next.data.equals(key)) {return curr;}
		}
		
		return null;
		
	}
	
		
		

  
	 
} //EOF

class Node
{
  String  data;
  Node next;
  Node tail;
  int count;

  Node()
  {
    this( null, null );
  }

  Node(String data)
  {
    this( data, null );
  }

  Node(String data, Node next)
  {
	this.data = data;
	this.next = next;
  }

	 
}