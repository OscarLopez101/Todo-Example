package com.companyname;

import java.util.Scanner;

public class UserInterface {
    private TaskManager manager = new TaskManager();
    private Scanner scanner = new Scanner(System.in);
    public void start() {
        while (true) {
            System.out.println("\n=== TO-DO LIST ===");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Mark Task Done");
            System.out.println("4. Delete Task");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1 -> addTask();
                case 2 -> listTasks();
                case 3 -> completeTask();
                case 4 -> deleteTask();
                case 0 -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid option!");
            }
        }
    }
    private void addTask() {
        System.out.print("Enter title: ");
        String title = scanner.nextLine();
