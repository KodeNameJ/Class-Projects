import java.util.*;
import java.io.*;

public class Potus
{
	
	public static void main(String[] args) throws Exception
	{
		
		BufferedReader s2pFile = new BufferedReader( new FileReader("state2Presidents.txt"));
		BufferedReader apFile = new BufferedReader( new FileReader("allPresidents.txt"));
		BufferedReader asFile = new BufferedReader( new FileReader("allStates.txt"));
		
		TreeMap<String,TreeSet<String>> stateAndPresident = new TreeMap<String,TreeSet<String>>();
		
		while (s2pFile.ready())
		{
			String[] token = s2pFile.readLine().split("\\s+");
			ArrayList<String> list = new ArrayList<String>(Arrays.asList(token));
			list.remove(0);
			stateAndPresident.put(token[0],new TreeSet<String>(list));			
		}
		
		
		///First Print
		for (String s: stateAndPresident.keySet())
		{
			
			System.out.print(s + " ");
			
			for (String p : stateAndPresident.get(s))
			{
				System.out.print(p + " ");
			}
			
			System.out.println();
			
		}
		
		System.out.println();
		
		
		///Second Print
		
		TreeSet<String> presidents = new TreeSet<String>();
		
		String noPresident = "";
		
		while (apFile.ready()) {presidents.add(apFile.readLine());}
		
		for (String allP : presidents)
		{
			boolean check = false;
			
			for (String s : stateAndPresident.keySet())
			{
				if (stateAndPresident.get(s).contains(allP)) 
				{
					System.out.println(allP + " " + s);
					check = true;
				}
				
			}
			
			if (!check) noPresident += allP + "\n";			
			
		}
		
		
		//Third Print
		System.out.println();
		System.out.println(noPresident);
		
		
		TreeSet<String> states = new TreeSet<String>();
		
		while (asFile.ready()) {states.add(asFile.readLine());}
		
		
		//Fourth Print
		for (String allS : states)
		{
			if (!stateAndPresident.containsKey(allS)) System.out.println(allS);
		}

	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}