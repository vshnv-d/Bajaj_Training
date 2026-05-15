package co.training.org;

public class StackMain {

	public static void main(String[] args) {
		


		        // Stack of Integers
		        GenericStack<Integer> intStack = new GenericStack<>(5);
		        intStack.push(10);
		        intStack.push(20);
		        intStack.push(30);

		        System.out.println("Integer Stack:");
		        intStack.display();

		        System.out.println("Popped: " + intStack.pop());
		        System.out.println("Top: " + intStack.peek());

		        // Stack of Strings
		        GenericStack<String> strStack = new GenericStack<>(5);
		        strStack.push("Java");
		        strStack.push("Python");

		        System.out.println("\nString Stack:");
		        strStack.display();
		    }
		
	} 



class GenericStack<T> {

	    private T[] stack;
	    private int top;
	    private int capacity;

	    // Constructor
	    @SuppressWarnings("unchecked")
	    public GenericStack(int size) {
	        capacity = size;
	        stack = (T[]) new Object[capacity]; // Generic array creation
	        top = -1;
	    }

	    // Push operation
	    public void push(T element) {
	        if (top == capacity - 1) {
	            System.out.println("Stack Overflow");
	            return;
	        }
	        stack[++top] = element;
	    }

	    // Pop operation
	    public T pop() {
	        if (isEmpty()) {
	            System.out.println("Stack Underflow");
	            return null;
	        }
	        return stack[top--];
	    }

	    // Peek operation
	    public T peek() {
	        if (isEmpty()) {
	            System.out.println("Stack is Empty");
	            return null;
	        }
	        return stack[top];
	    }

	    // Check if empty
	    public boolean isEmpty() {
	        return top == -1;
	    }

	    // Display stack
	    public void display() {
	        if (isEmpty()) {
	            System.out.println("Stack is Empty");
	            return;
	        }
	        for (int i = top; i >= 0; i--) {
	            System.out.println(stack[i]);
	        }
	    }
	}
	
	
