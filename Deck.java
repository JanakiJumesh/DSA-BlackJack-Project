/***Public class Deck():
Instance Variable: deck
Deck() → stack : constructor that makes all the card
ace counts towards 11 points in the beginning, but when the player’s value reaches over 21 after a hit, its value drops to 1. 
King, Queen, Jack() → 10 points (12 of a kind)
one() → 1 point (4 of a kind)
… continued 
Create a new stack and add all new card objects to it!
GetCard() → polls last card
**/
import java.util.Stack;
import java.util.Collections;

Public class Deck(){

       private Stack<card> cardDeck;
       
       //Deck construnctor that creates 52 card objects and shuffles them all
       public Deck(){
              Stack<Card> cardDeck = new Stack<>();
              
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

       //polls first card in stack
       public Card getCard(){
              return cardDeck.pop();
       }
}
