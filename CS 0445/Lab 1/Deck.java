/*
	Deck class
*/

import java.util.*;
import java.io.*;

public class Deck
{
	private int[] deck;
	private int[] temp;
	private int numCards;
	private final int MAX_DECK_SIZE = 20;
	
	public Deck( int numCard )
	{	if ( numCards%2 != 0 || numCards > MAX_DECK_SIZE ) 
		{
			System.out.format("\nINVALID DECK SIZE: (" + numCards + "). Must be an small even number <= %d\n", MAX_DECK_SIZE);
			System.exit(0);
		}
		
		numCards = numCard;
		deck = new int[numCards];
		temp = new int[numCards];
		
		for (int i = 0; i < numCards; i++)
		{
			deck[i] = i;
		}
		
		// YOU DO THIS => init deck to be exactly numCards long
		// YOU DO THIS => fill deck with with 0 1 2 3 ... numCards-1 in order
	}
	
	public String toString()
	{
		String deckStr = "";
		for ( int i=0 ; i < deck.length ; ++i )
			deckStr += deck[i] + " ";
		return deckStr;
	}

	// ONLY WORKS ON DECK WITH EVEN NUMBER OF CARDS
	// MODIFIES THE MEMBER ARRAY DECK
	public void inShuffle()
	{
		
		for (int i = 0; i < deck.length; i++)
		{
			temp[i] = deck[i];
		}
		
		int pin = 0; 
        
        for (int i = 0; i < numCards / 2; i++)
        {
            deck[pin+ i] = temp[pin + numCards / 2];
            deck[pin + 1 + i] = temp[pin];
            pin += 1;
        }
		
		
	}

	// ONLY WORKS ON DECK WITH EVEN NUMBER OF CARDS
	// MODIFIES THE MEMBER ARRAY DECK
	public void outShuffle()
	{
		for (int i = 0; i < deck.length; i++)
		{
			temp[i] = deck[i];
		}
		
		int pin = 0; 
        
        for (int i = 0; i < numCards / 2; i++)
        {
            deck[pin+ i] = temp[pin];
            deck[pin + 1 + i] = temp[pin + numCards / 2];
            pin += 1;
        }
		

	}
	
	// RETURNS TRUE IF DECK IN ORIGINAL SORTED:  0 1 2 3 ...
	public boolean inSortedOrder()
	{
		for (int i = 0; i < deck.length; i++)
		{
			if (deck[i] != i){return false;}
		}
		return true; // JUST HERE TO COMPILE
	}
}	// END DECK CLASS