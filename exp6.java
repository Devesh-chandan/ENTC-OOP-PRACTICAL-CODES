import java.util.*;

class InvalidCredentials extends Exception {

    InvalidCredentials(String s) {
        super(s);
    }
}

class LoginSystem {
    final private String username = "Deveshchandan";
    final private String password = "devesh@123";

    void check(String inputusername, String inputpassword) throws InvalidCredentials {

        if (inputusername == null || inputpassword == null) {
            throw new NullPointerException("credentials cant be empty");
        }

        if (inputusername.trim().isEmpty() || inputpassword.trim().isEmpty()) {
            throw new IllegalArgumentException("credentials cant be empty");
        }

        if (inputusername.equals(username) && inputpassword.equals(password)) {
            System.out.println("LOGIN SUCCESS");
        } else {
            throw new InvalidCredentials("INVALID CREDENTIALS");
        }

    }

}

class practise1 {
    public static void main(String args[]) {
        LoginSystem login = new LoginSystem();
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("enter username");
            String inputusername = sc.nextLine();
            System.out.println("enter password");
            String inputpassword = sc.nextLine();
            login.check(inputusername, inputpassword);

        } catch (NullPointerException e) {
            System.out.println(e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } catch (InvalidCredentials e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        sc.close();

    }
}
