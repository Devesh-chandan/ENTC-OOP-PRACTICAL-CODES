import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class exp8 {

    public static void main(String[] args) {

        HashMap<Integer, String> employeeMap = new HashMap<>();
        Scanner scanner = new Scanner(System.in);

        System.out.println("========================================");
        System.out.println("        EMPLOYEE MANAGEMENT SYSTEM      ");
        System.out.println("========================================");

        int choice;

        do {
            System.out.println("\n--------------- MENU -------------------");
            System.out.println("1. Add Employee");
            System.out.println("2. Update Employee");
            System.out.println("3. Delete Employee");
            System.out.println("4. Search Employee");
            System.out.println("5. Display All Employees (Alphabetical)");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            while (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter a numeric value.");
                scanner.next();
            }

            choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("\nEnter Employee ID   : ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Employee Name : ");
                    String name = scanner.nextLine();

                    employeeMap.put(id, name);

                    System.out.println("Employee added successfully.");
                    break;

                case 2:
                    System.out.print("\nEnter Employee ID to update : ");
                    int updateId = scanner.nextInt();
                    scanner.nextLine();

                    if (employeeMap.containsKey(updateId)) {
                        System.out.print("Enter new name : ");
                        String newName = scanner.nextLine();

                        employeeMap.put(updateId, newName);

                        System.out.println("Record updated successfully.");
                    } else {
                        System.out.println("Error: Employee ID not found.");
                    }
                    break;

                case 3:
                    System.out.print("\nEnter Employee ID to delete : ");
                    int deleteId = scanner.nextInt();

                    employeeMap.remove(deleteId);

                    System.out.println("Record deleted (if ID existed).");
                    break;

                case 4:
                    System.out.print("\nEnter Employee ID to search : ");
                    int searchId = scanner.nextInt();

                    if (employeeMap.containsKey(searchId)) {
                        System.out.println("Employee Name : " + employeeMap.get(searchId));
                    } else {
                        System.out.println("Error: Employee ID not found.");
                    }
                    break;

                case 5:
                    displayAlphabetical(employeeMap);
                    break;

                case 6:
                    System.out.println("\nExiting system...");
                    break;

                default:
                    System.out.println("\nInvalid choice. Please try again.");
            }

        } while (choice != 6);

        scanner.close();
    }

    public static void displayAlphabetical(HashMap<Integer, String> map) {

        if (map.isEmpty()) {
            System.out.println("\nEmployee list is empty.");
            return;
        }

        ArrayList<Map.Entry<Integer, String>> list = new ArrayList<>(map.entrySet());

        Collections.sort(list, new Comparator<Map.Entry<Integer, String>>() {
            public int compare(Map.Entry<Integer, String> e1,
                    Map.Entry<Integer, String> e2) {
                return e1.getValue().compareToIgnoreCase(e2.getValue());
            }
        });

        System.out.println("\n----------- EMPLOYEE LIST (A-Z) -----------");

        for (Map.Entry<Integer, String> entry : list) {
            System.out.println("ID   : " + entry.getKey()
                    + " | Name : " + entry.getValue());
        }
    }
}