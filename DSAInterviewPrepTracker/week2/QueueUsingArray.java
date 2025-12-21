package DSAInterviewPrepTracker.week2;

import java.util.LinkedList;
import java.util.Stack;

public class QueueUsingArray {

    Stack<Integer> stack1;
    Stack<Integer> stack2;

    public QueueUsingArray() {
        stack1 = new Stack<>();
        stack2 = new Stack<>();
    }

    public void push(int x) {
        stack1.push(x);
    }

    public int pop() {
        if (stack2.isEmpty()) {
            while (!stack1.isEmpty()) {
                stack2.push(stack1.pop());
            }
            if (stack2.isEmpty()) {
                return -1;
            }
            return stack2.pop();
        } else {
            return stack2.pop();
        }

    }

    public int peek() {
        if (stack2.isEmpty()){
            return stack1.isEmpty() ? -1 : stack1.peek();
        }else{
            return stack2.peek();
        }
    }

    public boolean empty() {
        return stack1.isEmpty() && stack2.isEmpty();
    }


    public static void main(String[] args) {

    }
}
