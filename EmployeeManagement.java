import java.util.*;

public class EmployeeManagement {

    public static void main(String args[]) {

        // Stores employee data: ID -> Name
        HashMap<Integer, String> employeeMap = new HashMap<>();

        // Scanner for user input
        Scanner sc = new Scanner(System.in);

        int choice;

        System.out.println("Employee Management System");

        // Menu-driven loop
        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Add Employee");
            System.out.println("2. Update Employee");
            System.out.println("3. Delete Employee");
            System.out.println("4. Search Employee");
            System.out.println("5. Display All Employees (Alphabetical Order)");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            // Input validation: ensure integer input
            while (!sc.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number.");
                sc.next(); // discard invalid input
            }

            choice = sc.nextInt();

            switch (choice) {

                // Add new employee
                case 1:
                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();
                    sc.nextLine(); // consume newline

                    System.out.print("Enter Employee Name: ");
                    String name = sc.nextLine();

                    employeeMap.put(id, name);
                    break;

                // Update existing employee
                case 2:
                    System.out.print("Enter ID to update: ");
                    int uid = sc.nextInt();
                    sc.nextLine();

                    if (employeeMap.containsKey(uid)) {
                        System.out.print("Enter new name: ");
                        String newname = sc.nextLine();

                        employeeMap.put(uid, newname);
                        System.out.println("Record updated successfully.");
                    } else {
                        System.out.println("ID not found.");
                    }
                    break;

                // Delete employee
                case 3:
                    System.out.print("Enter ID to delete: ");
                    int delid = sc.nextInt();

                    employeeMap.remove(delid);
                    break;

                // Search employee
                case 4:
                    System.out.print("Enter ID to search: ");
                    int searchid = sc.nextInt();

                    if (employeeMap.containsKey(searchid)) {
                        System.out.println("Employee Name: " + employeeMap.get(searchid));
                    } else {
                        System.out.println("ID not found.");
                    }
                    break;

                // Display all employees sorted by name
                case 5:
                    displayAlphabetical(employeeMap);
                    break;

                // Exit system
                case 6:
                    System.out.println("Exiting system...");
                    break;

                // Invalid menu option
                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 6);

        // Close scanner resource
        sc.close();
    }

    // Displays employees sorted alphabetically by name
    public static void displayAlphabetical(HashMap<Integer, String> map) {

        // Check if map is empty
        if (map.isEmpty()) {
            System.out.println("Employee list is empty.");
            return;
        }

        // Convert map entries to list for sorting
        List<Map.Entry<Integer, String>> list = new ArrayList<>(map.entrySet());

        // Sort list by employee name (case-insensitive)
        Collections.sort(list, new Comparator<Map.Entry<Integer, String>>() {
            @Override
            public int compare(Map.Entry<Integer, String> e1,
                    Map.Entry<Integer, String> e2) {
                return e1.getValue().compareToIgnoreCase(e2.getValue());
            }
        });

        // Display sorted employees
        System.out.println("\nEmployees in Alphabetical Order:");
        for (Map.Entry<Integer, String> entry : list) {
            System.out.println("ID: " + entry.getKey() +
                    " | Name: " + entry.getValue());
        }
    }
}