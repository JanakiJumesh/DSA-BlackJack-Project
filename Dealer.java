import java.util.ArrayList;
/**
Public class Dealer(): 

getFinalCount() → returns the count of the dealer
getSecondCard() → return second card (the second index in the arraylist of the dealer’s cards)
dealerHit() → hits if the card total is less than 17 and stays if card total is greater than 17
Adds card to the dealer arraylist each time
Call .getCard

dealerPoints: private instance variable with type <Card>
 */
public class Dealer()
{
	private ArrayList <Card> dealerCards;

	public Dealer()
	{
		//TODO: initialize arraylist to 0 which will store the dealer’s cards
		dealerCards = new ArrayList <>();
	}
	public int getFinalCount ()
	{
		//TODO return count of dealer by looping through dealerPoints
		int sum = 0;
		for(Cards card: dealerCards)
		{
			sum+= card.getPoints();
		}
		return sum;
	}

	public String getSecondCard ()
	{
		//TODO: gets card form index 1 in dealer arraylist and gets card and index 1.
		return dealerCards.get(1); //string with card name and points
	}

	public void dealerHit()
	{
		//TODO: adds another card to the dealer arraylist by calling getCard only if the total count in the arraylist is less than 17. Otherwise stay

	}
}

