import java.io.*;
import java.util.*;

// just generates all the strings & prints them as they are generated

public class BoggleStarter
{	
	static String[][] board;
	static long startTime,endTime; // for timing
	static final long MILLISEC_PER_SEC = 1000;
	static int numWordsFormed=0;
	static Set<String> dictionary;
	static TreeSet<String> actualWords = new TreeSet<String>();

	public static void main( String args[] ) throws Exception
	{	startTime= System.currentTimeMillis();
		board = loadBoard( args[1] );
		dictionary = loadDictionary( args[0] );
		
		for (int row = 0; row < board.length; row++)
			for (int col = 0; col < board[row].length; col++)
				dfs( row, col, ""  ); // FOR EACH [R][C] THE WORD STARTS EMPTY
		
	
		
		print();
		// EVENTUALLY YOU ADD HERE
		System.out.println(numWordsFormed);
		// PRINT OUT YOUR SORTED HITS CONTAINER ONE WORD PER LINE
		
		endTime =  System.currentTimeMillis(); // for timing
		System.out.println("GENERATION COMPLETED: runtime=" + (endTime-startTime)/MILLISEC_PER_SEC );
		
	} // END MAIN ----------------------------------------------------------------------------

	static void dfs( int r, int c, String word  )
	{
		
		word += board[r][c];
		
		// THIS IS THE FORM OF EACH OF YOUR N,NE,E,SE,S,SW,W,NW BLOCKS 
		
		// IM GIVING THE NORTH VERSION - YOU MUST WRITE 7 MORE BELOW IT
		// DO NOT ELSE THEM OFF GIVE EVERY BLOCK AN INDEPENDENT IF TEST
		// YOU WANT TO RESUME YOUR CLOCKWISE SWEEP OF NEIGHBORS
		
		// NORTH IS [r-1][c]
		
		if ( r-1 >= 0 && board[r-1][c] != null )   // THE r-1 WILL CHANGE FOR EVEY BLOCK BELOW
		{	String unMarked = board[r][c]; // SAVE TO RESTORE AFTER RET FROM RECURSION
			board[r][c] = null; // // null IS THE MARKER OF A VALUE AS IN USE ALREADY
			dfs( r-1, c, word ); // THE r-1,c WILL CHANGE WITH EVERY OTHER BLOCK BELOW
			board[r][c] = unMarked; // BACK. UNMARK IT
		}
		
		//NE
		if ( (r-1 >= 0 && c+1 < board[r-1].length) && board[r-1][c+1] != null )
		{
			String unMarked = board[r][c];
			board[r][c] = null;
			dfs( r-1, c+1, word );
			board[r][c] = unMarked;		
		}
		
		// E IS [r][c+1]
		if ( c+1 < board[r].length && board[r][c+1] != null )
		{
			String unMarked = board[r][c];
			board[r][c] = null;
			dfs( r, c+1, word );
			board[r][c] = unMarked;	
			
			
		}
		
		// SE IS ... r+1, c+1
		if ( (r+1 < board.length && c+1 < board[r].length) && board[r+1][c+1] != null)
		{
			String unMarked = board[r][c];
			board[r][c] = null;
			dfs( r+1, c+1, word );
			board[r][c] = unMarked;	
			
		}
		
		// S IS ... r+1,c
		if ( (r+1 < board.length && board[r+1][c] != null) )
		{
			String unMarked = board[r][c];
			board[r][c] = null;
			dfs( r+1, c, word );
			board[r][c] = unMarked;	
			
		}
		
		// SW IS ... r+1,c-1
		if ( (r+1 < board.length && c-1 >= 0) && board[r+1][c-1] != null)
		{
			String unMarked = board[r][c];
			board[r][c] = null;
			dfs( r+1, c-1, word );
			board[r][c] = unMarked;	
			
		
		}
		
		// W IS ... r,c-1
		if ( c-1 >= 0 && board[r][c-1] != null)
		{
			String unMarked = board[r][c];
			board[r][c] = null;
			dfs( r, c-1, word );
			board[r][c] = unMarked;	
			
		}
		
		// NW IS ... r-1,c-1
		if ( (r-1 >= 0 && c-1 >= 0) && board[r-1][c-1] != null )
		{
			String unMarked = board[r][c];
			board[r][c] = null;
			dfs( r-1, c-1, word );
			board[r][c] = unMarked;	
			
			
		}
		
		if (check(word)) 
		{
			actualWords.add(word);
			++numWordsFormed;
		}
		
		
	} // END DFS ----------------------------------------------------------------------------

	//=======================================================================================
	static String[][] loadBoard( String fileName ) throws Exception
	{	Scanner infile = new Scanner( new File(fileName) );
		int rows = infile.nextInt();
		int cols = rows;
		String[][] board = new String[rows][cols];
		for (int r=0; r<rows; r++)
			for (int c=0; c<cols; c++)
				board[r][c] = infile.next();
		infile.close();
		return board;
	} //END LOADBOARD 
	
	static Set<String> loadDictionary ( String fileName ) throws Exception
	{
		
		Set<String> d = new HashSet<String>();
		Scanner file = new Scanner(new File(fileName));
		
		while (file.hasNext())
		{
			d.add(file.nextLine());
		}

		return d;
		
	}
	
	static boolean check (String word)
	{
		
		if (word.length() >= 3 && dictionary.contains(word)) {return true;}
		return false;
		
	}
	
	static void print ()
	{
		for (String dict: actualWords)
		{
			System.out.println(dict);
		}
		
		
	}
	

	
	

} // END BOGGLE CLASS

