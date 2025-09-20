import java.io.*;
import java.util.*;

public class CDLL_List<T>
{
	private CDLL_Node<T> head;  // pointer to the front (first) element of the list
	private int count=0;
	
	public CDLL_List()
	{
		head = null; // compiler does this anyway. just for emphasis
	}

	// LOAD LINKED LIST FROM INCOMING FILE
	@SuppressWarnings("unchecked")
	public CDLL_List( String fileName, boolean orderedFlag )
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



	// ########################## Y O U   W R I T E    T H E S E    M E T H O D S ########################

	// inserts new elem at front of list - pushing old elements back one place
	@SuppressWarnings("unchecked")
	public void insertAtFront(T data)
	{
		// WRITE THE LINES OF CODE TO DO THE INSERT
		CDLL_Node<T> newNode = new CDLL_Node( data,null,null);
		if (head==null)
		{
			newNode.next = newNode;
			newNode.prev = newNode;
			head = newNode;
			return;
		}
		
		newNode.next = head;
		newNode.prev = head.prev;
		newNode.prev.next = newNode;
		head.prev = newNode;
		head = newNode;
	}
	
	public void insertAtTail(T data)
	{
		insertAtFront(data);
		head = head.next;
	}
	

	public boolean removeAtTail()	// RETURNS TRUE IF THERE WAS NODE TO REMOVE
	{
		
		if (empty()) {return false;}
		
		head = head.prev;
		removeAtFront();
		return true;
	}

	public boolean removeAtFront() // RETURNS TRUE IF THERE WAS NODE TO REMOVE
	{		
		if (empty()) {return false;}
		
		if (size() == 1) {head = null; return true;}
		
		head.next.prev = head.prev;
		head.prev.next = head.next;
		head = head.next;
		
		return true;
	}


	public String toString()
	{		
		if (size() == 0) {return "";}
		
		String toString = "";
		
		if (size() >= 1) {toString += head.data;}
		
		for (CDLL_Node<T> pointer = head.next; pointer != head; pointer = pointer.next)
		{
			toString += " ";
			toString += pointer.data;
		}
	
		return toString;
	}


	public int size() // OF COURSE MORE EFFICIENT to KEEP COUNTER BUT YOU  MUST WRITE LOOP
	{
		if (head == null) {return 0;}
		
		int count = 1;
		
		for(CDLL_Node<T> curr = head.next; curr != head; curr = curr.next) {count++;}
		
		return count;
	}


	public boolean empty()
	{
		return head == null;
	}

	public boolean contains( T key )
	{
		return search(key) != null;
	}


	public CDLL_Node<T> search( T key )
	{
		if (empty()) {return null;}
		
		if (head.data.equals(key)) {return head;}
		
		for (CDLL_Node<T> pointer = head.next; pointer != head; pointer = pointer.next)
		{
			if (pointer.data.equals(key)) {return pointer;}
		}
		
		return null;
	}

	

	@SuppressWarnings("unchecked")
	public boolean remove(T key)
	{
		if (empty() || contains(key) == false) {return false;}
		
		if (head.data.equals(key))
		{
			removeAtFront();
			return true;
		}
		
		for (CDLL_Node pointer = head.next; pointer != head; pointer = pointer.next)
		{
			if (pointer.data.equals(key))
			{
				pointer.prev.next = pointer.next;
				pointer.next.prev = pointer.prev;
				return true;
			}
		}
		
		return false;		
	}


	public CDLL_List<T> union( CDLL_List<T> other )
	{
		CDLL_List<T> union = new CDLL_List<T>();

		union.insertAtFront(this.head.data);
		for (CDLL_Node<T> curr = this.head.next; curr != this.head; curr = curr.next) {union.insertInOrder(curr.data);}
		
		if (union.contains(other.head.data) == false)
		{
			union.insertInOrder(other.head.data);
		}
		for (CDLL_Node<T> curr = other.head.next; curr != other.head; curr = curr.next) 
		{
			if (union.contains(curr.data) == false)
			{
				union.insertInOrder(curr.data);
			}
		}

		return union;
	}
	public CDLL_List<T> inter( CDLL_List<T> other )
	{
		CDLL_List<T> inter = new CDLL_List<T>();

		if (other.contains(this.head.data) && inter.contains(this.head.data) == false){inter.insertInOrder(this.head.data);}
		for (CDLL_Node<T> curr = this.head.next; curr != this.head; curr = curr.next) 
		{
			if (other.contains(curr.data) && inter.contains(curr.data) == false){inter.insertInOrder(curr.data);}
		}

		return inter;
	}
	public CDLL_List<T> diff( CDLL_List<T> other )
	{
		CDLL_List<T> diff = new CDLL_List<T>();

		if (other.contains(this.head.data) == false && diff.contains(this.head.data) == false){diff.insertInOrder(this.head.data);}
		for (CDLL_Node<T> curr = this.head.next; curr != this.head; curr = curr.next) 
		{
			if (other.contains(curr.data) == false && diff.contains(curr.data) == false){diff.insertInOrder(curr.data);}
		}

		return diff;
	}
	public CDLL_List<T> xor( CDLL_List<T> other )
	{
		return union(other).diff(this.inter(other));
	}
	
	@SuppressWarnings("unchecked")  //CAST TO COMPARABLE THROWS WARNING
	public void insertInOrder(T  data)
	{
		if (empty() || ((Comparable) data).compareTo(head.data) < 1)
		{
			insertAtFront(data);
		}
		
		else
		{
			CDLL_Node<T> curr = head;
			insertInOrder(curr,data);
		}
	}
	
	@SuppressWarnings("unchecked")
	private void insertInOrder(CDLL_Node<T> curr, T key)
	{
		if (curr.next == head) {insertAtTail(key);}
		
		else if (((Comparable)key).compareTo(curr.next.data) < 0) {curr.next = new CDLL_Node(key,curr,curr.next);}
		
		else {insertInOrder(curr.next,key);}
	}


} //END CDLL_LIST CLASS

// A D D   C D L L  N O D E   C L A S S  D O W N   H E R E 
// R E M O V E  A L L  P U B L I C  &  P R I V A T E (except toString)
// R E M O V E  S E T T E R S  &  G E T T E R S 
// M A K E  T O  S T R I N G  P U B L I C

class CDLL_Node<T>
{
  T data;
  CDLL_Node<T> prev, next; // EACH CDLL_Node PTS TO ITS PREV  & NEXT

  CDLL_Node()
  {
    this.data = null;
	this.prev = null;
	this.next = null;
  }

  CDLL_Node(T data)
  {
    this.data = data;
	this.prev = null;
	this.next = null;
  }

  CDLL_Node(T data, CDLL_Node<T> prev, CDLL_Node<T> next)
  {
	this.data = data;
	this.prev = prev;
	this.next = next;
  }

 
  public String toString()
  {
	  return ""+data;
  } 
	 
} //EOF