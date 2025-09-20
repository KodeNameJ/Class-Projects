/*
	Deck class (for TopCardPlacer class of project #1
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
	
	public String toBitString( int n ) 
	{
		int number = n;
		
		if (n == 0) {return "";}
		
		String bit = "";
		
		for (int i = (int) (Math.log(n) / Math.log(2)); i >= 0; i--)
		{
			if (Math.pow(2,i) <= number)
			{
				bit += "1";
				number -= Math.pow(2,i);
			}
			else{bit += "0";}

		}
		
		return bit;
		
		
		
		
	}
	
}	// END DECK CLASS