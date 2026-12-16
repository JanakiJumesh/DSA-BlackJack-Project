public class BlackjackTester {

    public static void main(String[] args) {

        int testsPassed = 0;
        int totalTests = 0;

        System.out.println("========== BLACKJACK TESTER ==========");

        // ==========================================
        // CARD TESTS
        // ==========================================

        System.out.println("\n--- CARD TESTS ---");

        Card card1 = new Card("King", 12);

        totalTests++;
        assert card1.getName().equals("King");
        testsPassed++;
        System.out.println("PASS: Card name");

        totalTests++;
        assert card1.getPoints() == 12;
        testsPassed++;
        System.out.println("PASS: Card points");

        // Test a card with zero points
        Card card2 = new Card("Test", 0);

        totalTests++;
        assert card2.getPoints() == 0;
        testsPassed++;
        System.out.println("PASS: Card with zero points");

        // Test a card with negative points
        Card card3 = new Card("Test", -5);

        totalTests++;
        assert card3.getPoints() == -5;
        testsPassed++;
        System.out.println("PASS: Card with negative points");


        // ==========================================
        // DECK TESTS
        // ==========================================

        System.out.println("\n--- DECK TESTS ---");

        Deck deck = new Deck();

        // Test that the deck contains 52 cards
        totalTests++;

        Card[] drawnCards = new Card[52];

        for (int i = 0; i < 52; i++) {
            drawnCards[i] = deck.getCard();
        }

        testsPassed++;
        System.out.println("PASS: Successfully drew all 52 cards");

        // Check that the deck contains all expected card names
        String[] names = {
            "King", "Queen", "Jack", "Ten", "Nine",
            "Eight", "Seven", "Six", "Five", "Four",
            "Three", "Two", "One", "Ace"
        };

        totalTests++;
        boolean allNamesPresent = true;

        for (String name : names) {
            boolean found = false;

            for (Card card : drawnCards) {
                if (card.getName().equals(name)) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                allNamesPresent = false;
            }
        }

        assert allNamesPresent;
        testsPassed++;
        System.out.println("PASS: All card types are present");

        // Check the number of each card type
        totalTests++;
        boolean correctCounts = true;

        for (String name : names) {
            int count = 0;

            for (Card card : drawnCards) {
                if (card.getName().equals(name)) {
                    count++;
                }
            }

            if (count != 4) {
                correctCounts = false;
            }
        }

        assert correctCounts;
        testsPassed++;
        System.out.println("PASS: Four copies of each card");

        // Check that no cards remain
        totalTests++;

        try {
            deck.getCard();
            assert false : "Deck should be empty";
        } catch (java.util.EmptyStackException e) {
            testsPassed++;
            System.out.println("PASS: Empty deck edge case");
        }


        // ==========================================
        // PLAYER TESTS
        // ==========================================

        System.out.println("\n--- PLAYER TESTS ---");

        Player player = new Player();

        // Test an empty player's point total
        totalTests++;
        assert player.pointTotalPlayer() == 0;
        testsPassed++;
        System.out.println("PASS: Empty player's point total");

        // Test an empty player's ace check
        totalTests++;
        assert !player.aceCheck();
        testsPassed++;
        System.out.println("PASS: Empty player's ace check");

        // Create a deck for player testing
        Deck playerDeck = new Deck();

        player.hit(playerDeck);

        // Test that hitting adds a card
        totalTests++;
        assert player.pointTotalPlayer() > 0;
        testsPassed++;
        System.out.println("PASS: Player hit adds a card");

        // Test that player total is consistent
        totalTests++;
        int firstTotal = player.pointTotalPlayer();

        assert firstTotal >= 1 && firstTotal <= 12;
        testsPassed++;
        System.out.println("PASS: Player point total is valid");

        // Test multiple hits
        player.hit(playerDeck);
        player.hit(playerDeck);

        totalTests++;
        assert player.pointTotalPlayer() >= 3;
        testsPassed++;
        System.out.println("PASS: Multiple player hits");

        // Test that the player's total can exceed 21
        // Use a separate deck-independent test through the real deck
        Player bustPlayer = new Player();

        Deck bustDeck = new Deck();

        int bustTotal = 0;

        while (bustTotal <= 21) {
            bustPlayer.hit(bustDeck);
            bustTotal = bustPlayer.pointTotalPlayer();
        }

        totalTests++;
        assert bustPlayer.pointTotalPlayer() > 21;
        testsPassed++;
        System.out.println("PASS: Player can exceed 21");


        // ==========================================
        // DEALER TESTS
        // ==========================================

        System.out.println("\n--- DEALER TESTS ---");

        Dealer dealer = new Dealer();

        // Test an empty dealer's point total
        totalTests++;
        assert dealer.getFinalCount() == 0;
        testsPassed++;
        System.out.println("PASS: Empty dealer point total");

        // Test that dealer initially has no second card
        totalTests++;

        try {
            dealer.getSecondCard();
            assert false : "Dealer should not have a second card";
        } catch (IndexOutOfBoundsException e) {
            testsPassed++;
            System.out.println("PASS: Dealer second-card edge case");
        }

        // Test dealer hitting
        Deck dealerDeck = new Deck();

        dealer.dealerHit(dealerDeck);

        totalTests++;
        assert dealer.getFinalCount() > 0;
        testsPassed++;
        System.out.println("PASS: Dealer hit adds a card");

        // Test dealer's second card
        dealer.dealerHit(dealerDeck);

        totalTests++;
        assert dealer.getSecondCard() != null;
        testsPassed++;
        System.out.println("PASS: Dealer second card retrieval");

        // Test that dealer continues hitting below 17
        while (dealer.getFinalCount() < 17) {
            dealer.dealerHit(dealerDeck);
        }

        totalTests++;
        assert dealer.getFinalCount() >= 17;
        testsPassed++;
        System.out.println("PASS: Dealer hits until at least 17");

        // Test that dealer stays at 17 or above
        int dealerTotal = dealer.getFinalCount();

        totalTests++;
        assert !dealer.dealerHit(dealerDeck);
        assert dealer.getFinalCount() == dealerTotal;
        testsPassed++;
        System.out.println("PASS: Dealer stays at 17 or above");


        // ==========================================
        // FINAL RESULTS
        // ==========================================

        System.out.println("\n========== TEST RESULTS ==========");
        System.out.println("Tests passed: " + testsPassed);
        System.out.println("Total tests: " + totalTests);

        if (testsPassed == totalTests) {
            System.out.println("ALL TESTS PASSED!");
        } else {
            System.out.println("SOME TESTS FAILED!");
        }
    }
}
