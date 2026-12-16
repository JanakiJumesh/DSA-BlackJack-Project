import java.util.Scanner;

/** 
Public class Game():
Initalizes: scanner, dealer, player, and deck
This is the main class that allows the user to input 'hit' or 'stay' and acts accordingly
- if 'hit' is chosen it must keep adding cards till you cross 21
- if 'stay' is chosen the game ends and whoever is closer to 21 points will win
It must also adjust point value according to aces
 **/


public class Game
{
    public static void main(String[] args)
    {
        //instantiate initial game set up
        Scanner scanner = new Scanner(System.in);
        Dealer yourDealer = new Dealer();
        Player player = new Player();

        Deck gameDeck = new Deck();

        //deal cards
        yourDealer.dealerHit(gameDeck);
        yourDealer.dealerHit(gameDeck);
        player.hit(gameDeck);
        player.hit(gameDeck);

        String dealerSecondCard = yourDealer.getSecondCard();

        //reveal cards
        System.out.println("Welcome to Blackjack!");
        System.out.println("Your first 2 cards have been dealt. You have " + player.pointTotalPlayer() + " points.");
        System.out.println("Dealer second card is " + dealerSecondCard);

        //act according to choices
        Boolean gamePlay = true;
        while(gamePlay)
        {
            if(player.pointTotalPlayer() == 21)
            {
                while (yourDealer.getFinalCount() < 17){
                    yourDealer.dealerHit(gameDeck);
                }
                System.out.println("You are exactly 21 points!");
                break;
            }
            if(player.pointTotalPlayer() > 21)
            {
                while (yourDealer.getFinalCount() < 17){
                    yourDealer.dealerHit(gameDeck);
                }
                System.out.println("Your points have crossed 21.");
                break;
            }
            System.out.println("Would you like to hit or stay? (have to type exact format hit or stay)");
            String userInput = scanner.nextLine();

            if(userInput.equals("hit"))
            {
                player.hit(gameDeck);
                System.out.println("You now have " + player.pointTotalPlayer());
            }
            if (yourDealer.getFinalCount() < 17){
                yourDealer.dealerHit(gameDeck);
            }
            if (userInput.equals("stay")){
                while (yourDealer.getFinalCount() < 17){
                    yourDealer.dealerHit(gameDeck);
                }
                gamePlay = false;
            }
        }

        //handle ace
        int playerPoints = player.pointTotalPlayer();
        if (player.aceCheck()){
            System.out.println("You have an ace! Would you like it to count as 1 or 11?");
            String aceChoice = scanner.nextLine();
            if (aceChoice.equals("1")){
                playerPoints -= 10;
            }
        }

        //print final result
        if(playerPoints <= 21 && ((playerPoints >= yourDealer.getFinalCount()) || yourDealer.getFinalCount() > 21))
        {
            System.out.println("YOU WIN!!");
        }
        else{
            System.out.println("You lost :(");
        }

        System.out.println("Your points: " + playerPoints);
        System.out.println("Dealer points: "+ yourDealer.getFinalCount());
    }
}
