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
public class Dealer
{
	private ArrayList <Card> dealerCards;

	public Dealer()
	{
		dealerCards = new ArrayList <>();
	}

	/**
	* Gets the sum of all the card points by looping through the Dealer's arraylist
	*
	* @return the final sum of all the points
	*/
	public int getFinalCount ()
	{
		int sum = 0;
		for(Card card: dealerCards)
		{
			sum+= card.getPoints();
		}
		return sum;
	}

	/**
	* Retrieves the second card (index 1) in the Dealer's arraylist
	* @return the name of the Card Object in index 1 of the Dealer's arraylist
	*/
	public String getSecondCard ()
	{
		Card newCard =  dealerCards.get(1); 
		return newCard.getName();
	}

	/**
	* Adds a card to the dealer's arraylist (hitting)
	* @param the deck of cards being played with
	* @return true if dealer hits, false if not
	*/
	public Boolean dealerHit(Deck gameDeck)
	{
		if(getFinalCount() < 17)
		{
			Card newCard = gameDeck.getCard();
			dealerCards.add(newCard);
			return true;
		}

		return false;

	}
}

