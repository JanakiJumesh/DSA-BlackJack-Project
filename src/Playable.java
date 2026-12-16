public interface Playable
{
    /**
     * adds a card to the player's card arraylist
     * @param gameDeck
     */
    void hit(Deck gameDeck);

    /**
     * sums the total points that the player has
     * @return integer with the player's total point value
     */
    int pointTotalPlayer();

    /**
     * Checks if the player has an ace
     * @return returns true if player has an ace and false if they don't
     */
    boolean aceCheck();
}
