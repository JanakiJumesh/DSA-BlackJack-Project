import java.util.ArrayList;

/**
hit() → 
stay() → skip the round --> no method for this
betMoney() → initial money placed
pointTotalPlayer () → adds up cards and return sum
*/
public class Player {
	private ArrayList <Card> playerCards;

	///constructor of player with an empty card arraylist
	public Player(){
		playerCards = new ArrayList<>();
	}
	
	//calls getcard and adds
	public void hit(Deck gameDeck){
        Card newCard = gameDeck.getCard();
		playerCards.add(newCard);
	}

	// returns the sum of cards
	public int pointTotalPlayer(){
		int points = 0;
		for (Card c : playerCards){
			points += c.getPoints();
		}
		return points;
	}

	public boolean aceCheck(){
		for (Card c : playerCards){
			if (c.getName().equals("Ace")){
				return true;
			}
		}
		return false;
	}

}
