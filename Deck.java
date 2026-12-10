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
Public class Deck(){

       /**
       Deck construnctor that creates 52 card objects and shuffles them all
       **/
       public Deck(){
              Card King1 = new Card("King", 12);
              Card King2 = new Card("King", 12);
              Card King3 = new Card("King", 12);
              Card King4 = new Card("King", 12);

              Card Queen1 = new Card("Queen", 12);
              Card Queen2 = new Card("Queen", 12);
              Card Queen3 = new Card("Queen", 12);
              Card Queen4 = new Card("Queen", 12);

              Card Jack1 = new Card("Jack", 12);
              Card Jack2 = new Card("Jack", 12);
              Card Jack3 = new Card("Jack", 12);
              Card Jack4 = new Card("Jack", 12);

              Card Ten4 = new Card("Ten", 10);
              Card Ten1 = new Card("Ten", 10);
              Card Ten2 = new Card("Ten", 10);
              Card Ten3 = new Card("Ten", 10);

              Card Nine1 = new Card("Nine", 9);
              Card Nine2 = new Card("Nine", 9);
              Card Nine3 = new Card("Nine", 9);
              Card Nine4 = new Card("Nine", 9);

              Card Eight1 = new Card("Eight", 8);
              Card Eight2 = new Card("Eight", 8);
              Card Eight3 = new Card("Eight", 8);
              Card Eight4 = new Card("Eight", 8);

              Card Seven1 = new Card("Seven", 7);
              Card Seven2 = new Card("Seven", 7);
              Card Seven3 = new Card("Seven", 7);
              Card Seven4 = new Card("Seven", 7);

              Card Six1 = new Card("Six", 6);
              Card Six2 = new Card("Six", 6);
              Card Six3 = new Card("Six", 6);
              Card Six4 = new Card("Six", 6);

              Card Five1 = new Card("Five", 5);
              Card Five2 = new Card("Five", 5);
              Card Five3 = new Card("Five", 5);
              Card Five4 = new Card("Five", 5);

              Card Four1 = new Card("Four", 4);

       }

       public Card getCard(){
      //polls first card in stack
       }
}
