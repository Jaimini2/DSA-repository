package OOPSRevisonAndImportantQuestions.multithreading.barclaysQuestion;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;

public class Resource {

    private int counter;

    private TreeSet<String> hs = new TreeSet<>();

    public void setHs(TreeSet<String> hs) {
        this.hs = hs;
        this.hs.add(null);
    }

    private String turn = "B";

    public String getTurn() {
        return turn;
    }

    public void setTurn(String turn) {
        this.turn = turn;
    }

    public synchronized int getCounter() {
        return counter;
    }

    public   synchronized void incrementCounter(){
        counter++;
    }
}
