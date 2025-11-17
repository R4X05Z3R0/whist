import java.util.Comparator;

public class WhistSolVariantComparator implements Comparator<Card> {

    private Rank trumpRank = Rank.ACE;


    @Override
    public int compare(Card card1, Card card2) {
        int suitComparison = card1.getSuit().compareTo(card2.getSuit());

        if (suitComparison != 0 ){
            return suitComparison;
        }

        if (card1.getRank().equals(trumpRank) && !card2.getRank().equals(trumpRank)) {
            return -1;
        } if (!card1.getRank().equals(trumpRank) && card2.getRank().equals(trumpRank)){
            return 1;
        }

        return card1.getRank().compareTo(card2.getRank()) ;
    }
}
