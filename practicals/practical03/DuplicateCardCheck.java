import java.util.Objects;

class Card {
    private String rank;
    private String suit;

    public Card(String rank, String suit) {
        this.rank = rank;
        this.suit = suit;
    }

    @Override
    public String toString() {
        return rank + " of " + suit;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Card card = (Card) o;
        return Objects.equals(rank, card.rank) && Objects.equals(suit, card.suit);
    }

    @Override
    public int hashCode() {
        return Objects.hash(rank, suit);
    }
}

public class DuplicateCardCheck {
    public static void main(String[] args) {
        Card[] cardStream = {
            new Card("Ace", "Spades"),
            new Card("King", "Hearts"),
            new Card("10", "Diamonds"),
            new Card("Ace", "Spades"), // duplicate
            new Card("Queen", "Clubs")
        };

        Card[] deck = new Card[cardStream.length];
        int count = 0;

        for (Card c : cardStream) {
            boolean duplicate = false;
            for (int i = 0; i < count; i++) {
                if (deck[i].equals(c)) {
                    System.out.println("Duplicate found: " + c);
                    duplicate = true;
                    break;
                }
            }
            if (!duplicate) {
                deck[count++] = c;
                System.out.println("Added card: " + c);
            }
        }
    }
}
