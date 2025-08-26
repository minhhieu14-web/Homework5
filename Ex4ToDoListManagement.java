package Lec6_ArrayList;

import java.util.Scanner;
import java.util.ArrayList;

public class Ex4ToDoListManagement {

    public static void main(String[] args) {
        ArrayList<String> todoList = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n===== TO-DO LIST MENU =====");
            System.out.println("1. Add a new task");
            System.out.println("2. View all tasks");
            System.out.println("3. Remove a task by index");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Enter a new task: ");
                    String task = sc.nextLine();
                    todoList.add(task);
                    System.out.println("Task added!");
                    break;
                case 2:
                    System.out.println("---To do list---");
                    if (todoList.isEmpty()) {
                        System.out.println("Empty list.");
                    } else {
                        for (int i = 0; i < todoList.size(); i++) {
                            System.out.println((i + 1) + ". " + todoList.get(i));
                        }
                    }
                    break;
                case 3:
                    System.out.println("Enter the position of the task to remove: ");
                    int index = sc.nextInt();
                    if (index > 0 && index <= todoList.size()) {
                        todoList.remove(index - 1);
                        System.out.println("Task has been deleted.");
                    } else {
                        System.out.println("Invalid possition.");
                    }
                    break;
                case 4:
                    System.out.println("Good bye^-^");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 4);
    }
}
