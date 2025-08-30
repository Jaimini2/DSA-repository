package OOPSRevisonAndImportantQuestions.defaultAndStaticMethods;

public class PlayingCard implements Card {

    public  Suit suit;
    public Rank rank;

    @Override
    public Suit getSuit() {
        return null;
    }

    @Override
    public Rank getRank() {
        return null;
    }

    @Override
    public int compareTo(Card o) {
        return 0;
    }

    public int hashCode(){
    return ((suit.value()-1)*13)+ rank.value();
    }

    public int compareTO(Card o){
        return this.hashCode() - o.hashCode();
    }


    @Override
    public int compare(Card o1, Card o2) {
        return 0;
    }
}
