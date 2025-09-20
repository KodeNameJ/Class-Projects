import java.io.*;
import java.util.*;

public class Tower<T>
{
	private Disk<T> base;  // pointer to first disk at BASE of the tower (i.e. the old head pointer)
	private Disk<T> top;   // pointer to last disk at TOP of the tower   (i.e. the old tail pointer)

	public Tower()
	{	base = null; // compiler does this anyway. just for emphasis
	}

	public boolean empty()
	{
		return (base==null);
	}

	// i.e. the old insertAtTail or now insertAtTop we call it a PUSH
	@SuppressWarnings("unchecked")
	public void push(T label)
	{
		if (empty())
		{
			base = new Disk(label);
			
			top = base;
			
			return;
		}
		
		while (top.next != null)
		{
			top = top.next;
		}
		
		top.next = new Disk(label);
		top = top.next;
		
		
	}

	// i.e. the old removeAtTail or now removeAtTop we call it a POP

	public Disk<T> pop() throws Exception
	{
		
		if (empty()) {throw new Exception("EMPTY");}
		
		Disk<T> pointer = base;
		
		if (base == top)
		{
			base = null;
			top = null;
			return pointer;
		}
		
		
		
		while (pointer.next.next != null)
		{
			pointer = pointer.next;
		}
		
		top = pointer;
		pointer = pointer.next;
		top.next = null;
		
		return pointer;
		
		

		// YOU WRITE THIS METHOD
		// MUST THROW FATAL EXCEPTION IF TOWER IS EMPTY
	}

	// prints the tower base to top, left to right,  respectively //
	public String toString()
	{	if (base == null ) 	return "EMPTY\t";
		String toString = "";
		for ( Disk<T> curr = base; curr != null ; curr=curr.next )
			toString += curr.label + " ";

		return toString;
	}
} // END TOWER CLASS

/*###############################################################################*/

class Disk<T>
{
	T label;
	Disk<T> next;

	Disk(T data)
	{	this( data, null );
	}

	Disk(T label, Disk<T> next)
	{	this.label = label;
		this.next = next;
	}

} // END DISK CLASS