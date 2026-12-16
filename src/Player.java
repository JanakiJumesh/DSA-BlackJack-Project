import java.util.ArrayList;

/**
hit() → 
stay() → skip the round --> no method for this
betMoney() → initial money placed
pointTotalPlayer () → adds up cards and return sum
*/
public class Player implements Playable {
	private ArrayList <Card> playerCards;

	/**
	 * Initializes the playerCards arraylist which stores the player's hand
	 */
	public Player(){
		playerCards = new ArrayList<>();
	}

	/**
	 * adds a card to the player's card arraylist
	 * @param gameDeck
	 */
	@Override
	public void hit(Deck gameDeck){
        Card newCard = gameDeck.getCard();
		playerCards.add(newCard);
	}

	/**
	 * sums the total points that the player has
	 * @return integer with the player's total point value
	 */
	@Override
	public int pointTotalPlayer(){
		int points = 0;
		for (Card c : playerCards){
			points += c.getPoints();
		}
		return points;
	}

	/**
	 * Checks if the player has an ace
	 * @return returns true if player has an ace and false if they don't
	 */
	@Override
	public boolean aceCheck(){
		for (Card c : playerCards){
			if (c.getName().equals("Ace")){
				return true;
			}
		}
		return false;
	}

}
