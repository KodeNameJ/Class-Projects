import java.io.*;
import java.util.*;

public class LinkedList<T>
{
	private Node<T> head;  // pointer to the front (first) element of the list

	public LinkedList()
	{
		head = null; // compiler does this anyway. just for emphasis
	}

	// LOAD LINKED LIST FROM INCOMING FILE
	@SuppressWarnings("unchecked")
	public LinkedList( String fileName, boolean orderedFlag )
	{	head = null;
		try
		{
			BufferedReader infile = new BufferedReader( new FileReader( fileName ) );
			while ( infile.ready() )
			{
				if (orderedFlag)
					insertInOrder( (T)infile.readLine() );  // WILL INSERT EACH ELEM INTO IT'S SORTED POSITION
				
				else
					insertAtTail( (T)infile.readLine() );  // TACK EVERY NEWELEM ONTO END OF LIST. ORIGINAL ORDER PRESERVED
			}

			infile.close();
		}
		catch( Exception e )
		{
			System.out.println( "FATAL ERROR CAUGHT IN C'TOR: " + e );
			System.exit(0);
		}
	}

	//-------------------------------------------------------------

	// inserts new elem at front of list - pushing old elements back one place

	public void insertAtFront(T data)
	{
		head = new Node<T>(data,head);
	}

	// we use toString as our print

	public String toString()
	{
		String toString = "";

		for (Node curr = head; curr != null; curr = curr.next)
		{
			toString += curr.data;		// WE ASSUME OUR T TYPE HAS toString() DEFINED
			if (curr.next != null)
				toString += " ";
		}

		return toString;
	}

	// ########################## Y O U   W R I T E    T H E S E    M E T H O D S ########################



	public int size() // OF COURSE MORE EFFICIENT to KEEP COUNTER BUT YOU  MUST WRITE LOOP
	{		
		if (empty()) {return 0;}
		
		int count = 0;
		
		for (Node<T> curr = head; curr.next != null; curr = curr.next) {count++;}
		
		return count + 1;
	}

	public boolean empty()
	{
		return head == null;
	}

	public boolean contains( T key )
	{
		return search(key) != null;
	}

	public Node<T> search( T key )
	{
		if (empty()) {return null;}
		
		Node<T> curr = head;

		for (curr = head; curr.next != null; curr = curr.next)
		{
			if (curr.data.equals(key)) {return curr;}
		}
		if (curr.data.equals(key)) {return curr;}
		
		return null;
	}

	// TACK A NEW NODE (CABOOSE) ONTO THE END OF THE LIST
	public void insertAtTail(T data)
	{
		
		if (empty()) 
		{
			
			insertAtFront(data);
			return;
		}
		
		
		Node<T> curr = head;
		
		while (curr.next != null)
		{
			curr = curr.next;
		}
		
		curr.next = new Node<T>(data,curr.next);		
		
		
	}

	@SuppressWarnings("unchecked")  //CAST TO COMPARABLE THROWS WARNING
	public void insertInOrder(T  data)
	{
		
		/*		
		if (empty() || ((Comparable)data).compareTo(head.data) < 0)
		{
			insertAtFront(data);
			return;
		}
		
		
		
		Node<T> curr = head;
		while (((Comparable)data).compareTo(curr.data) > 0 && curr.next != null)
		{
			curr = curr.next;
		}
		
		if (curr.next == null){insertAtTail(data);}
		else{
		curr.next = new Node<T>(data,curr.next);}
		*/
		
		if (empty() || ((Comparable) data).compareTo(head.data) < 1)
		{
			insertAtFront(data);
		}
		
		else
		{
			Node<T> curr = head;
			insertInOrder(curr,data);
		}
		
		
		
	}

	public boolean remove(T key)
	{
		if (empty() || contains(key) == false ) {return false;}
		
		if (head.data.equals(key)){ return removeAtFront();}///////

		Node<T> curr = head;

		while (curr.next.data.equals(key) == false)
		{
			curr = curr.next;
		}

		curr.next = curr.next.next;

		return true;	
		
		
	}

	public boolean removeAtTail()	// RETURNS TRUE IF THERE WAS NODE TO REMOVE
	{
		if (empty()) {return false;}
		
		if (size() == 1) {return removeAtFront();}
		
		Node<T> curr = head;
		
		while (curr.next.next != null) {curr = curr.next;}
		
		curr.next = null;
		
		return true;
		
		
	}

	public boolean removeAtFront() // RETURNS TRUE IF THERE WAS NODE TO REMOVE
	{
		if (empty()) {return false;}
		
		if (size() == 1)
		{
			head = null;
			return true;
		}
		
		head = head.next;
		
		return true;
	}

	public LinkedList<T> union( LinkedList<T> other )
	{
		LinkedList<T> union = new LinkedList<T>();
		
		Node<T> curr = this.head;

		for (int i = 0; i < this.size(); i++)
		{
			union.insertInOrder(curr.data);
			curr = curr.next;
		}
		
		curr = other.head;
		
		for (int i = 0; i < other.size(); i++)
		{
			if (union.contains(curr.data))
			{
				curr = curr.next;
				continue;				
			}
			
			union.insertInOrder(curr.data);
			curr = curr.next;
		}

		return union;
	}
	public LinkedList<T> inter( LinkedList<T> other )
	{
		LinkedList<T> inter = new LinkedList<T>();

		for (Node<T> curr = this.head; curr.next != null; curr = curr.next)
		{
			if (other.contains(curr.data))
			{
				inter.insertInOrder(curr.data);
			}
			
			if (other.contains(curr.next.data) && curr.next.next == null) {inter.insertInOrder(curr.next.data);}
		}

		return inter;
	}
	public LinkedList<T> diff( LinkedList<T> other )
	{
		LinkedList<T> diff = new LinkedList<T>();

		for (Node<T> curr = this.head; curr.next != null; curr = curr.next)
		{
			diff.insertInOrder(curr.data);
			
			if (curr.next.next == null) {diff.insertInOrder(curr.next.data);}
		}
		
		if (diff.contains(other.head.data)) {diff.remove(other.head.data);}
		
		for (Node<T> curr = other.head; curr.next != null; curr = curr.next)
		{
			if (diff.contains(curr.data)) {diff.remove(curr.data);}
		}
			

		return diff;
	}
	public LinkedList<T> xor( LinkedList<T> other )
	{
		
		return union(other).diff(this.inter(other));

	}
	
	@SuppressWarnings("unchecked")
	private void insertInOrder(Node<T> curr, T key)
	{
		if (curr.next == null) {insertAtTail(key);}
		
		else if (((Comparable)key).compareTo(curr.next.data) < 0) {curr.next = new Node(key,curr.next);}
		
		else {insertInOrder(curr.next,key);}
	}

} //END LINKEDLIST CLASS

// A D D   N O D E   C L A S S  D O W N   H E R E 
// R E M O V E  A L L  P U B L I C  &  P R I V A T E (except toString)
// R E M O V E  S E T T E R S  &  G E T T E R S 
// M A K E  T O  S T R I N G  P U B L I C
class Node<T>
{
  T  data;
  Node<T> next;

  Node()
  {
    this( null, null );
  }

  Node(T data)
  {
    this( data, null );
  }

  Node(T data, Node<T> next)
  {
    this.data = data;
	this.next = next;
  }
  
  public String toString()
  {
	  return ""+ data;
  } 
	 
} //EOF