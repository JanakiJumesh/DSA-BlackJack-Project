/**
Public class Deck():
Constuctor: creates a complete deck, shuffles
getCard Method: allows for cards to leave the deck
**/
import java.util.Stack;
import java.util.Collections;

public class Deck{

       private Stack<Card> cardDeck;
       
       /**
       Instantiates all 52 cards, with their names and point values
       Adds each card to the deck and then shuffles the whole thing
       **/
       public Deck(){
              cardDeck = new Stack<>();
              
              cardDeck.push(new Card("King", 12));
              cardDeck.push(new Card("King", 12));
              cardDeck.push(new Card("King", 12));
              cardDeck.push(new Card("King", 12));

              cardDeck.push(new Card("Queen", 12));
              cardDeck.push(new Card("Queen", 12));
              cardDeck.push(new Card("Queen", 12));
              cardDeck.push(new Card("Queen", 12));

              cardDeck.push(new Card("Jack", 12));
              cardDeck.push(new Card("Jack", 12));
              cardDeck.push(new Card("Jack", 12));
              cardDeck.push(new Card("Jack", 12));

              cardDeck.push(new Card("Ten", 10));
              cardDeck.push(new Card("Ten", 10));
              cardDeck.push(new Card("Ten", 10));
              cardDeck.push(new Card("Ten", 10));

              cardDeck.push(new Card("Nine", 9));
              cardDeck.push(new Card("Nine", 9));
              cardDeck.push(new Card("Nine", 9));
              cardDeck.push(new Card("Nine", 9));

              cardDeck.push(new Card("Eight", 8));
              cardDeck.push(new Card("Eight", 8));
              cardDeck.push(new Card("Eight", 8));
              cardDeck.push(new Card("Eight", 8));

              cardDeck.push(new Card("Seven", 7));
              cardDeck.push(new Card("Seven", 7));
              cardDeck.push(new Card("Seven", 7));
              cardDeck.push(new Card("Seven", 7));

              cardDeck.push(new Card("Six", 6));
              cardDeck.push(new Card("Six", 6));
              cardDeck.push(new Card("Six", 6));
              cardDeck.push(new Card("Six", 6));

              cardDeck.push(new Card("Five", 5));
              cardDeck.push(new Card("Five", 5));
              cardDeck.push(new Card("Five", 5));
              cardDeck.push(new Card("Five", 5));

              cardDeck.push(new Card("Four", 4));
              cardDeck.push(new Card("Four", 4));
              cardDeck.push(new Card("Four", 4));
              cardDeck.push(new Card("Four", 4));

              cardDeck.push(new Card("Three", 3));
              cardDeck.push(new Card("Three", 3));
              cardDeck.push(new Card("Three", 3));
              cardDeck.push(new Card("Three", 3));

              cardDeck.push(new Card("Two", 2));
              cardDeck.push(new Card("Two", 2));
              cardDeck.push(new Card("Two", 2));
              cardDeck.push(new Card("Two", 2));

              cardDeck.push(new Card("One", 1));
              cardDeck.push(new Card("One", 1));
              cardDeck.push(new Card("One", 1));
              cardDeck.push(new Card("One", 1));

              cardDeck.push(new Card("Ace", 11));
              cardDeck.push(new Card("Ace", 11));
              cardDeck.push(new Card("Ace", 11));
              cardDeck.push(new Card("Ace", 11));

              Collections.shuffle(cardDeck);
              
       }

       /**
       pops the top card
       @return popped card
       **/
       public Card getCard(){
              return cardDeck.pop();
       }
}
