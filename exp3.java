import java.util.*;

class Textutility {
    private String content;

    public Textutility(String inputtext) {
        this.content = inputtext;
    }

    public void analyze() {
        int vowelcount = 0;
        int consocount = 0;
        for (char ch : content.toCharArray()) {
            char lower = Character.toLowerCase(ch);
            if (Character.isLetter(lower)) {

                if (lower == 'a' || lower == 'e' || lower == 'i' ||
                        lower == 'o' || lower == 'u') {
                    vowelcount++;
                } else {
                    consocount++;
                }

            }
        }
        System.out.println("Vowels " + vowelcount + "Consonent" + consocount);
    }

    public void subspace() {
        String modified = content.replace(' ', '*');
        System.out.println("replaced spaces with *" + modified);
    }

    public void displaycase() {
        System.out.println("UPPERCASE STRING" + content.toUpperCase());
        System.out.println("lowercase string" + content.toLowerCase());
    }

    public void reversestring() {
        String reversed = new StringBuilder(content).reverse().toString();
        System.out.println(reversed);
    }

    public void idxtouppercase(int index) {
        if (index >= 0 && index < content.length()) {
            char[] arr = content.toCharArray();
            arr[index] = Character.toUpperCase(arr[index]);
            System.out.println(new String(arr));
        } else {
            System.out.println("invalid index");
        }
    }

    public void idxtolowercase(int index) {
        if (index >= 0 && index < content.length()) {
            char[] arr = content.toCharArray();
            arr[index] = Character.toLowerCase(arr[index]);
            System.out.println(new String(arr));
        } else {
            System.out.println("invalid index");
        }
    }

}

public class exp3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter string for operations");
        String str = sc.nextLine();
        Textutility utility = new Textutility(str);
        int choice;
        do {
            System.out.println("\n====== STRING MENU ======");
            System.out.println("1. Count vowels & consonants");
            System.out.println("2. Replace spaces with *");
            System.out.println("3. Convert full string case");
            System.out.println("4. Reverse the string");
            System.out.println("5. Convert character at index to UPPERCASE");
            System.out.println("6. Convert character at index to lowercase");
            System.out.println("7. Exit");
            System.out.print("Select option: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    utility.analyze();

                    break;

                case 2:
                    utility.subspace();
                    break;

                case 3:
                    utility.displaycase();
                    break;

                case 4:
                    utility.reversestring();
                    break;

                case 5:
                    System.out.println("enter index to modify");
                    int upperidx = sc.nextInt();
                    utility.idxtouppercase(upperidx);
                    break;

                case 6:
                    System.out.println("enter index to modify");
                    int loweridx = sc.nextInt();
                    utility.idxtolowercase(loweridx);
                    break;

                case 7:
                    System.out.println("exiting the program");

                    break;

                default:
                    System.out.println("invalid choice");
                    break;
            }
        } while (choice != 7);

        sc.close();

    }
}
