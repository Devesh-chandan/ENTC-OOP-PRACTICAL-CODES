import java.util.*;

class Sorting {

    private int[] a;

    Sorting(int[] arr) {
        this.a = arr;
    }

    void sortAscend() {
        for (int i = 0; i < a.length; i++) {
            for (int j = i + 1; j < a.length; j++) {
                if (a[i] > a[j]) {
                    int temp = a[i];

                    a[i] = a[j];
                    a[j] = temp;
                }
            }
        }
    }

    void sortDesend() {
        for (int i = a.length - 1; i >= 0; i--) {
            for (int j = a.length - 2; j >= 0; j--) {
                if (a[i] > a[j]) {
                    int temp = a[i];
                    a[i] = a[j];
                    a[j] = temp;
                }
            }
        }
    }

    void display() {
        for (int i = 0; i < a.length; i++) {
            System.out.println(a[i]);
        }
    }
}

public class exp2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int size;
        System.out.println("Enter size of array");
        size = sc.nextInt();
        boolean run = true;

        while (run == true) {
            System.out.println("1.ArraySort");
            System.out.println("2.StringSort");
            int choice;
            choice = sc.nextInt();
            System.out.println("a.Ascending");
            System.out.println("b.Descending");
            char order = sc.next().charAt(0);

            switch (choice) {
                case 1:
                    int[] arrint = new int[size];
                    for (int i = 0; i < arrint.length; i++) {
                        System.out.println("enter value for index i");
                        arrint[i] = sc.nextInt();
                    }
                    Sorting sorter = new Sorting(arrint);
                    if (order == 'a') {
                        sorter.sortAscend();
                    } else {
                        sorter.sortDesend();
                    }
                    sorter.display();
                    break;

                case 2:
                    String[] arrstring = new String[size];
                    for (int i = 0; i < arrstring.length; i++) {
                        System.out.println("Enter value of char at index i");
                        arrstring[i] = sc.next();

                    }
                    if (order == 'a') {
                        Arrays.sort(arrstring);
                    } else {
                        Arrays.sort(arrstring, Collections.reverseOrder());
                    }
                    System.out.println(Arrays.toString(arrstring));
                    break;

                default:
                    System.out.println("invalid choice entered");
                    break;
            }
        }
        sc.close();
    }
}
