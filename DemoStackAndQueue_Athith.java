package LA3Q1;

import java.util.Scanner;

public class DemoStackAndQueue_Athith {


    public static final Scanner in = new Scanner(System.in);

    public DemoStackAndQueue_Athith() {}

    public static void myHeader(int labNo) {
        System.out.println("=======================================================");
        System.out.println("Lab Exercise " + labNo);
        System.out.println("Prepared By: Athith Prabahar");
        System.out.println("Student Number: 251424946");
        System.out.println("Goal of this Exercise: Demonstrate Stack & Queue over arrays!");
        System.out.println("=======================================================\n");
    }

    public static void myFooter(int labNo) {
        System.out.println("\n=======================================================");
        System.out.println("Completion of Lab Exercise " + labNo + " is successful!");
        System.out.println("Signing off - Athith");
        System.out.println("=======================================================");
    }


    public static void stackDemo(AthithArray<Integer, String> arr) {
        System.out.println("\nYou have an empty stack: " + arr.toString() + "\n");

        //loop that while go forever
        while (true) {

            //prints instructions/options
            System.out.println("Stack Operation Menu:");
            System.out.println("a: Push");
            System.out.println("b: Pop");
            System.out.println("c: Exit");
            System.out.print("Enter your choice: ");

            char choice = in.next().toLowerCase().charAt(0);
            in.nextLine();


            switch (choice) {
                //finds year and name and pushes it into the stack if choice is a
                case 'a': {
                    System.out.println("Let's push a data-item into the stack....");

                    int year;
                    while (true) {
                        System.out.print("Enter year: ");
                        if (in.hasNextInt()) {
                            year = in.nextInt();
                            in.nextLine();
                            if (year > 0) break;
                            System.out.println("Please enter a positive integer year.");
                        } else {
                            System.out.println("Invalid input! Please enter an integer year.");
                            in.nextLine();
                        }
                    }

                    String name;
                    while (true) {
                        System.out.print("Enter name: ");
                        name = in.nextLine().trim();
                        if (!name.isEmpty()) break;
                        System.out.println("Name cannot be empty. Try again.");
                    }

                    arr.addAtLastIndex(new Pair<>(year, name)); //adds to the last index
                    System.out.println("The current stack: " + arr.toString() + "\n");
                    break;
                }
                //if choice is b the last index is removed (unless stack is empty then stack empty message is printed
                case 'b': {
                    System.out.println("Let's pop a data-item ....");
                    Pair<Integer, String> popped = arr.removeFromLastIndex();
                    if (popped == null)
                        System.out.println("FYI: The stack is empty!\n");
                    else
                        System.out.println(popped + " is removed! The current stack: " + arr.toString() + "\n");
                    break;
                }
                // if choice is c the method is ended
                case 'c':
                    System.out.println("Ending Stack-demo! Goodbye!\n");
                    return;
                //anything is an invalid choice
                default:
                    System.out.println("Invalid choice!  \n");
            }
        }
    }


    public static void queueDemo(AthithArray<Integer, String> arr) {
        System.out.println("\nYou have an empty queue: " + arr.toString() + "\n");

        //loop that while continue forever
        while (true) {

            //prints instructions/options
            System.out.println("Queue Operation Menu:");
            System.out.println("a: Enqueue");
            System.out.println("b: Dequeue");
            System.out.println("c: Exit");
            System.out.print("Enter your choice: ");

            char choice = in.next().toLowerCase().charAt(0);
            in.nextLine();

            switch (choice) {

                //if choice is the year and age inputed by the user while be put into the last index of the queue
                case 'a': {
                    System.out.println("Let's enqueue a data-item in the queue....");

                    int year;
                    while (true) {
                        System.out.print("Enter year: ");
                        if (in.hasNextInt()) {
                            year = in.nextInt();
                            in.nextLine();
                            if (year > 0) break;
                            System.out.println("Please enter a positive integer year.");
                        } else {
                            System.out.println("Invalid input! Please enter an integer year.");
                            in.nextLine();
                        }
                    }

                    String name;
                    while (true) {
                        System.out.print("Enter name: ");
                        name = in.nextLine().trim();
                        if (!name.isEmpty()) break;
                        System.out.println("Name cannot be empty. Try again.");
                    }

                    arr.addAtLastIndex(new Pair<>(year, name)); //adds to last index
                    System.out.println("The current queue: " + arr.toString() + "\n");
                    break;
                }

                //if choice is b than the first index is dequeued
                case 'b': {
                    System.out.println("Let's dequeue a data-item ....");
                    Pair<Integer, String> dq = arr.removeFromFirstIndex();
                    if (dq == null)
                        System.out.println("FYI: The queue is empty!\n");
                    else
                        System.out.println(dq + " is dequeued! The current queue: " + arr.toString() + "\n");
                    break;
                }
                //if choice is c than the queue demo method is ended
                case 'c':
                    System.out.println("Ending Queue-demo! Goodbye!\n");
                    return;
                //if choice is anything else it is invalid
                default:
                    System.out.println("Invalid choice!  \n");
            }
        }
    }


    public static void main(String[] args) {
        final int LAB_NO = 3;
        myHeader(LAB_NO);
        System.out.println("This code performs a demo for Stack and Queue:\n");

        AthithArray<Integer, String> x;

        boolean main = true;

        while (main) {
            System.out.println("Main Demo-Menu:");
            System.out.println(" 1: Stack");
            System.out.println(" 2: Queue");
            System.out.println(" 3: Exit");
            System.out.print(" Enter your choice: ");

            char choice = in.next().charAt(0);
            in.nextLine();

            switch (choice) {

                //if case is 1 than the stackdemo method is called
                case '1':
                    x = new AthithArray<>();
                    stackDemo(x);
                    break;

                //if case is 1 than the queuedemo method is called
                case '2':
                    x = new AthithArray<>();
                    queueDemo(x);
                    break;

                //if case is 3 main equals false stopping the loop
                case '3':
                    System.out.println("Goodbye!  ");
                    main = false;
                    break;
                //any other value is an invalid choice
                default:
                    System.out.println("Invalid choice!");
            }
            System.out.println();
        }

        myFooter(LAB_NO);
    }
}
