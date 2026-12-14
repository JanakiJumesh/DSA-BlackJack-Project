/**
hit() → 
stay() → skip the round --> no method for this
betMoney() → initial money placed
pointTotalPlayer () → adds up cards and return sum
*/
public class Player (){
	private ArrayList <Card> playerCards;

	///constructor of player with an empty card arraylist
	public Player(){
		playerCards = new ArrayList <>();
	}
	
	//calls getcard and adds
	public void hit(Deck gameDeck){
        Card newCard = gameDeck.getCard();
		playerCards.add(newCard);
	}

	// returns the sum of cards
	Public int pointTotalPlayer(){
		int points = 0;
		For (Card c : playerCards){
			points += card.getPoints();
		}
		return points;
	}

}
