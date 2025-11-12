import java.util.ArrayList;

public class CrazyEightsGame {
    private ArrayList<Player> players;
    private Deck deck;
    private EightsCard topCard;
    private int currentIndex;

    public CrazyEightsGame(ArrayList<Player> players) {
        this.players = players;
        this.deck = new Deck();

        // deal 5 cards each
        for (int i = 0; i < 5; i++) {
            for (Player p : players) {
                p.takeCard(deck.draw());
            }
        }

        topCard = deck.draw();
        currentIndex = 0;
    }

    private Player nextPlayer() {
        currentIndex = (currentIndex + 1) % players.size();
        return players.get(currentIndex);
    }

    public Player playGame() {
        Player current = players.get(currentIndex);
        while (true) {
            EightsCard played = current.play(topCard, deck);
            if (played != null) topCard = played;

            if (current.hasWon()) return current;

            current = nextPlayer();

            if (deck.isEmpty() && played == null) {
                Player best = players.get(0);
                for (Player p : players) {
                    if (p.hand.size() < best.hand.size()) best = p;
                }
                return best;
            }
        }
    }
}