/**
 * BlackjackTester tests the core functionality and edge cases
 * of the Blackjack program.
 * Tests the Card, Deck, Player, and Dealer classes.
 * All tests run automatically without requiring user input.
 * Each test reports whether it passed or failed, and the
 * program displays a final summary of the test results.
 * @author
 */
public class BlackjackTester {

    /** Tracks the number of tests that passed. */
    static int testsPassed = 0;

    /** Tracks the total number of tests performed. */
    static int totalTests = 0;

    /**
     * Runs an individual test and reports whether it passed.
     * @param testName the name or description of the test
     * @param condition the boolean condition that determines whether the test passes or fails
     */
    public static void test(String testName, boolean condition) {
        totalTests++;

        if (condition) {
            testsPassed++;
            System.out.println("PASS: " + testName);
        } else {
            System.out.println("FAIL: " + testName);
        }
    }

    /**
     * Main method that automatically runs all Blackjack tests.
     *
     * Tests include:
     * - Card construction and accessor methods
     * - Deck size, card types, and card quantities
     * - Player point totals, hitting, and busting
     * - Dealer point totals, hitting, and staying
     *
     * Prints a final summary showing the number of tests
     * passed, failed, and the overall success rate.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {

        System.out.println("========== BLACKJACK TESTER ==========");


        // ==========================================
        // CARD TESTS
        // ==========================================

        System.out.println("\n--- CARD TESTS ---");

        Card card1 = new Card("King", 12);

        test("Card name", card1.getName().equals("King"));

        test("Card points", card1.getPoints() == 12);

        Card card2 = new Card("Test", 0);

        test("Card with zero points", card2.getPoints() == 0);

        Card card3 = new Card("Test", -5);

        test("Card with negative points", card3.getPoints() == -5);


        // ==========================================
        // DECK TESTS
        // ==========================================

        System.out.println("\n--- DECK TESTS ---");

        Deck deck = new Deck();

        Card[] drawnCards = new Card[52];

        boolean allCardsDrawn = true;

        try {
            for (int i = 0; i < 52; i++) {
                drawnCards[i] = deck.getCard();
            }
        } catch (Exception e) {
            allCardsDrawn = false;
        }

        test("Successfully draws all 52 cards", allCardsDrawn);

        // Check that all card types are present

        String[] names = {
            "King", "Queen", "Jack", "Ten", "Nine",
            "Eight", "Seven", "Six", "Five", "Four",
            "Three", "Two", "Ace"
        };

        boolean allNamesPresent = true;

        for (String name : names) {

            boolean found = false;

            for (Card card : drawnCards) {
                if (card != null && card.getName().equals(name)) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                allNamesPresent = false;
            }
        }

        test("All card types are present", allNamesPresent);


        // Check that there are four copies of each card

        boolean correctCounts = true;

        for (String name : names) {

            int count = 0;

            for (Card card : drawnCards) {
                if (card != null && card.getName().equals(name)) {
                    count++;
                }
            }

            if (count != 4) {
                correctCounts = false;
            }
        }

        test("Four copies of each card", correctCounts);


        // Test empty deck

        boolean emptyDeckThrowsException = false;

        try {
            deck.getCard();
        } catch (java.util.EmptyStackException e) {
            emptyDeckThrowsException = true;
        }

        test("Empty deck throws exception", emptyDeckThrowsException);


        // ==========================================
        // PLAYER TESTS
        // ==========================================

        System.out.println("\n--- PLAYER TESTS ---");

        Player player = new Player();

        test("Empty player's point total is zero",
             player.pointTotalPlayer() == 0);

        test("Empty player does not have an ace",
             !player.aceCheck());


        // Test hitting

        Deck playerDeck = new Deck();

        player.hit(playerDeck);

        test("Player hit adds a card",
             player.pointTotalPlayer() > 0);


        // Test valid point total

        int firstTotal = player.pointTotalPlayer();

        test("Player point total is valid",
             firstTotal >= 1 && firstTotal <= 12);


        // Test multiple hits

        player.hit(playerDeck);
        player.hit(playerDeck);

        test("Multiple player hits",
             player.pointTotalPlayer() >= 3);


        // Test that player can exceed 21

        Player bustPlayer = new Player();

        Deck bustDeck = new Deck();

        while (bustPlayer.pointTotalPlayer() <= 21) {
            bustPlayer.hit(bustDeck);
        }

        test("Player can exceed 21",
             bustPlayer.pointTotalPlayer() > 21);


        // ==========================================
        // DEALER TESTS
        // ==========================================

        System.out.println("\n--- DEALER TESTS ---");

        Dealer dealer = new Dealer();

        test("Empty dealer point total is zero",
             dealer.getFinalCount() == 0);


        // Test accessing second card when none exist

        boolean secondCardException = false;

        try {
            dealer.getSecondCard();
        } catch (IndexOutOfBoundsException e) {
            secondCardException = true;
        }

        test("Missing second card throws exception",
             secondCardException);


        // Test dealer hitting

        Deck dealerDeck = new Deck();

        dealer.dealerHit(dealerDeck);

        test("Dealer hit adds a card",
             dealer.getFinalCount() > 0);


        // Test second card retrieval

        dealer.dealerHit(dealerDeck);

        test("Dealer second card retrieval",
             dealer.getSecondCard() != null);


        // Test dealer hitting until 17

        while (dealer.getFinalCount() < 17) {
            dealer.dealerHit(dealerDeck);
        }

        test("Dealer hits until at least 17",
             dealer.getFinalCount() >= 17);


        // Test dealer staying at 17 or above

        int dealerTotal = dealer.getFinalCount();

        boolean dealerStayed = !dealer.dealerHit(dealerDeck);

        test("Dealer stays at 17 or above",
             dealerStayed);

        test("Dealer total does not change when staying",
             dealer.getFinalCount() == dealerTotal);


        // ==========================================
        // FINAL RESULTS
        // ==========================================

        System.out.println("\n========== TEST RESULTS ==========");

        System.out.println("Tests passed: " + testsPassed);
        System.out.println("Tests failed: " + (totalTests - testsPassed));
        System.out.println("Total tests: " + totalTests);

        double percentage = (double) testsPassed / totalTests * 100;

        System.out.printf("Success rate: %.2f%%\n", percentage);

        if (testsPassed == totalTests) {
            System.out.println("\nALL TESTS PASSED!");
        } else {
            System.out.println("\nSOME TESTS FAILED!");
            System.out.println("Review the FAIL messages above.");
        }
    }
}
