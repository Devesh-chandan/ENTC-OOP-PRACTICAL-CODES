import java.util.*;

interface CardPayment {
    void processCardPayment(double amount, String cardNumber);
    void refundCardPayment(String transactionID);
}

interface UPIPayment {
    void processUPIPayment(double amount, String UPIId);
    void refundUPIPayment(String transactionID);
}

class PaymentGateway implements CardPayment, UPIPayment {

    Scanner sc = new Scanner(System.in);

    public String generateID() {
        Random rd = new Random();
        StringBuilder str = new StringBuilder();

        for (int i = 0; i < 10; i++) {
            str.append(rd.nextInt(10));
        }
        return str.toString();
    }

    public void processCardPayment(double amount, String cardNumber) {
        String transactionId = generateID();

        System.out.println("\n----------------------------------------");
        System.out.println("           CARD PAYMENT PROCESS          ");
        System.out.println("----------------------------------------");

        if (cardNumber.length() != 16) {
            System.out.println("Error: Invalid card number entered.");
        } else {
            System.out.println("Status          : Payment Successful");
            System.out.println("Transaction ID  : " + transactionId);
            System.out.println("Amount          : ₹" + amount);
            System.out.println("Card Number     : **** **** **** " + cardNumber.substring(12));
        }

        System.out.print("\nDo you want to cancel the payment? (y/n): ");

        long start = System.currentTimeMillis();
        String option = sc.next();
        long end = System.currentTimeMillis();

        if (option.equalsIgnoreCase("y")) {
            if ((end - start) / 1000 < 10) {
                refundCardPayment(transactionId);
            } else {
                System.out.println("Request Timeout.");
            }
        }
    }

    public void processUPIPayment(double amount, String UPIID) {
        String transactionId = generateID();

        System.out.println("\n----------------------------------------");
        System.out.println("            UPI PAYMENT PROCESS          ");
        System.out.println("----------------------------------------");

        if (!UPIID.contains("@")) {
            System.out.println("Error: Invalid UPI ID entered.");
        } else {
            System.out.println("Status          : Payment Successful");
            System.out.println("Transaction ID  : " + transactionId);
            System.out.println("Amount          : ₹" + amount);
            System.out.println("UPI ID          : " + UPIID);
        }

        System.out.print("\nDo you want to cancel the payment? (y/n): ");

        String option = sc.next();

        if (option.equalsIgnoreCase("y")) {
            long start = System.currentTimeMillis();
            long end = System.currentTimeMillis();

            if ((end - start) / 1000 < 10) {
                refundUPIPayment(transactionId);
            } else {
                System.out.println("Request Timeout.");
            }
        }
    }

    public void refundCardPayment(String transactionId) {
        System.out.println("\n----------------------------------------");
        System.out.println("        PAYMENT CANCELLATION SUCCESS     ");
        System.out.println("----------------------------------------");
        System.out.println("Refund will be processed shortly.");
    }

    public void refundUPIPayment(String transactionId) {
        System.out.println("\n----------------------------------------");
        System.out.println("        PAYMENT CANCELLATION SUCCESS     ");
        System.out.println("----------------------------------------");
        System.out.println("Refund will be processed shortly.");
    }
}

public class exp5 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        PaymentGateway payment = new PaymentGateway();
        int choice;

        do {
            System.out.println("\n========================================");
            System.out.println("            BANKING SYSTEM               ");
            System.out.println("========================================");
            System.out.println("1. Card Payment");
            System.out.println("2. UPI Payment");
            System.out.println("3. Exit System");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("\nEnter 16-digit card number: ");
                    String cardNumber = sc.next();

                    System.out.print("Enter amount to transfer: ₹");
                    double amount = sc.nextDouble();

                    payment.processCardPayment(amount, cardNumber);
                    break;

                case 2:
                    System.out.print("\nEnter valid UPI ID: ");
                    String UPIId = sc.next();

                    System.out.print("Enter amount to transfer: ₹");
                    amount = sc.nextDouble();

                    payment.processUPIPayment(amount, UPIId);
                    break;

                case 3:
                    System.out.println("\nExiting Banking System...");
                    break;

                default:
                    System.out.println("\nInvalid choice. Please try again.");
                    break;
            }

        } while (choice != 5);

        sc.close();
    }
}