package OOPSRevisonAndImportantQuestions.defaultAndStaticMethods;

import OOPSRevisonAndImportantQuestions.inheritanceWithStatic.Car;

import java.util.*;

public class StandardDeck implements Deck{

    private List<Card> entireDeck;

    @Override
    public List<Card> getCards() {
        return List.of();
    }

    @Override
    public Deck deckFactory() {
        return null;
    }

    @Override
    public int size() {
        return 0;
    }

    @Override
    public void addCard(Card card) {

    }

    @Override
    public void addCards(List<Card> cards) {

    }

    @Override
    public void addDeck(Deck deck) {

    }

    @Override
    public void shuffle() {

    }

    public void sort(Comparator<Card> c) {
        Collections.sort(entireDeck, c);
    }

    @Override
    public String deckToString() {
        return "";
    }

    @Override
    public Map<Integer, Deck> deal(int players, int numberOfCards) throws IllegalArgumentException {
        return Map.of();
    }


    public static void main(String[] args) {

        StandardDeck myDeck = new StandardDeck();
        myDeck.shuffle();
        myDeck.sort(new SortByRankThenSuit());

        StandardDeck myDeck2 = new StandardDeck();
        StandardDeck myDeck3 = new StandardDeck();

        /**
         * Number of ways we can write sort function in java 8 and above
         */
        myDeck2.sort((a,b) ->   a.getRank().value() - b.getRank().value());

        new StandardDeck().sort(Comparator.comparing((o1) -> o1.getRank()));

        new StandardDeck().sort(Comparator.comparing(Card ::getRank));

        myDeck3.sort((a,b) -> {
            int compVal = a.getRank().value() - b.getRank().value();
            if (compVal != 0)
                return compVal;
            else
                return a.getSuit().value() - b.getSuit().value();
        });

        /**
         * It would be simpler for your developers if they could build a Comparator instance from a series of Comparator instances.
         * The Comparator interface has been enhanced with this ability with the default method thenComparing:
         */

        myDeck3.sort(Comparator.comparing(Card::getRank).thenComparing(Card ::getSuit));

        /**
         * Suppose that your developers would like to create a Comparator instance that enables them to sort a collection of objects in reverse order.
         * For example, how would you sort the deck of playing cards first by descending order of rank,
         * from Ace to Two (instead of from Two to Ace)? As before, you could specify another lambda expression.
         * However, it would be simpler for your developers if they could reverse an existing Comparator by invoking a method.
         * The Comparator interface has been enhanced with this ability with the default method reversed:
         */

        myDeck3.sort(Comparator.comparing(Card::getRank).reversed().thenComparing(Comparator.comparing(Card::getSuit)));
    }
}
