public class Card implements Comparable<Card>{
    private Suit suit;
    private Rank rank;

    public Card (Suit suit, Rank rank){
        this.suit = suit;
        this.rank = rank;

    }

    public Suit getSuit() {
        return suit;
    }

    public Rank getRank() {
        return rank;
    }

    @Override
    public String toString() {
        return getRank() + " of " + getSuit();
    }

    @Override
    public int compareTo(Card other) {
        int suitComparision = this.suit.compareTo(other.getSuit());

        if (suitComparision!= 0 ){
            return suitComparision;
        }
        return this.rank.compareTo(other.getRank());
    }
}
