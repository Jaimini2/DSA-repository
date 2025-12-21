package DSAInterviewPrepTracker.week2;

import java.util.NoSuchElementException;

public class StackUsingArray {
    private int[] stack;
    int top = -1;
    int size;

    public StackUsingArray(){
        stack = new int[6];
        size = 0;

    }
    public void push(int data){
        if (stack.length-1 == top) {
            int[] arr = new int[stack.length * 2];
            System.arraycopy(stack,0,arr,0,stack.length);
            stack = arr;
            top++;
            stack[top] = data;
            size++;
        } else {
            top++;
            stack[top] = data;
            size++;
        }
    }

    public int pop(){
        if (isEmpty()){
            throw new NoSuchElementException("Stack is Empty");
        }else{
            int data = stack[top];
            top--;
            size--;
            return data;

        }
    }

    public int size(){
        return size;
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public void displayStack(){
        System.out.println("Displaying stack as it is .....");
        for (int i =top; i >= 0; i--){
            System.out.println(stack[i]);
        }
    }

    public static void main(String[] args) {
        StackUsingArray stck = new StackUsingArray();

        stck.push(5);
        stck.push(6);
        stck.push(7);
        stck.push(8);
        stck.push(9);
        stck.push(3);
        stck.push(2);

        stck.displayStack();

        System.out.println("Size of stack = " + stck.size());

        stck.pop();
        stck.displayStack();
        System.out.println("Size of stack = " + stck.size());

    }
}
