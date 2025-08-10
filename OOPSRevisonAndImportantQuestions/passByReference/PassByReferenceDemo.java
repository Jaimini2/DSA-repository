package OOPSRevisonAndImportantQuestions.passByReference;

public class PassByReferenceDemo {

    public Circle moveCircle(Circle circle, int deltaX, int deltaY) {
        // code to move origin of circle to x+deltaX, y+deltaY
        circle.setX(circle.getX() + deltaX);
        circle.setY(circle.getY() + deltaY);

        // code to assign a new reference to circle
       // circle = new Circle(0, 0);
        return circle;
    }

    public void  moveCircleInside(Circle circle, int deltaX, int deltaY) {
        // code to move origin of circle to x+deltaX, y+deltaY
        circle.setX(circle.getX() + deltaX);
        circle.setY(circle.getY() + deltaY);

        // code to assign a new reference to circle
        circle.displayCircle();

    }

    public static void main(String[] args) {

        PassByReferenceDemo pd = new PassByReferenceDemo();
        Circle c1 = pd.moveCircle(new Circle(20,30),20,30);

        c1.displayCircle();

        Circle c2 = new Circle(10,10);
       pd.moveCircleInside(c2,10,10);

       c2.displayCircle();



    }
}
