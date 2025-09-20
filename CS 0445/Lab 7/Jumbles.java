import java.io.*;
import java.util.*;

public class Jumbles
{
	
	
	public static void main( String args[] ) throws Exception
	{
		
		BufferedReader file1 = new BufferedReader(new FileReader( args[0] )); ///dicti0onary
		BufferedReader file2 = new BufferedReader(new FileReader( args[1] )); //jumbled txtx
		HashMap<String,String> canonicalDict = new HashMap<String,String>();
		
		while ( file1.ready() )
		{
			String word = file1.readLine();
			String wordC = toCanonical(word);
			
			
			if ( !canonicalDict.containsKey(wordC) )
				canonicalDict.put(wordC,word);
			else
				canonicalDict.put(wordC, canonicalDict.get(wordC) + " " + word);
			
		}
		
		
		ArrayList<String> jumbles = new ArrayList<String>();
		
		while ( file2.ready() )
		{
			String word = file2.readLine();
			
			jumbles.add(word);			
		}
		
		Collections.sort( jumbles );
		
		for (String word : jumbles)
		{
			
			if (canonicalDict.containsKey( toCanonical(word)) )
				System.out.println(word + " " + sort(canonicalDict.get(toCanonical(word))));
			else
				System.out.println(word + " ");		
			
		}
		
		
		
		
		
		
		
		
		
		
		
		
	}
	
	
	static String toCanonical(String word)
	{
		char[] letters = word.toCharArray();
		Arrays.sort(letters);
		return new String(letters);
		
	}
	
	static String sort( String word )
	{
		String[] split = word.split(" ");
		Arrays.sort(split);
		
		String newWord = "";
		
		for (String w: split)
			newWord += w + " ";
		
		return newWord.substring(0,newWord.length()-1);
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}