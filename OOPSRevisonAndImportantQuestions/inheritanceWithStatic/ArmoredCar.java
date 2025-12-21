package OOPSRevisonAndImportantQuestions.inheritanceWithStatic;

public class ArmoredCar extends Car {
    public static String msg() {
        return "Child static  method called from the child class , method hiding  : ArmoredCar";
    }

    public static void main(String[] args) {
        Car first = new ArmoredCar();
        ArmoredCar second = new ArmoredCar();

        System.out.println(first.msg());

        System.out.println(second.msg());
    }
}