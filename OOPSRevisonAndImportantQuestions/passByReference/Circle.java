package OOPSRevisonAndImportantQuestions.passByReference;

public class Circle {
    private int x, y, radius;

    public Circle(int i, int i1) {
        this.setX(i);
        this.setY(i1);
    }

    public void setOrigin(int x, int y) {

    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public void displayCircle(){
        System.out.println(" X  = " + this.x);
        System.out.println("Y = " + this.y);
    }
}
