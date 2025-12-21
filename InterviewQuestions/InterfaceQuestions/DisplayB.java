package InterviewQuestions.InterfaceQuestions;

public class DisplayB extends DisplayA{

    public void display(){
        System.out.println("Display method from class B called ..");
    }

    public static void main(String[] args) {
        DisplayA a = new DisplayB();
       // (DisplayInterface)a.display();
    }
}
