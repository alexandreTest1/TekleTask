package ge.tbc;

public class Main {
    public static void main(String[] args) {

        String userName = "admin";
        String passWord = "1234";
        int attempts = 3;
        int attemptNumber = 1;


        if (passWord.matches(".*\\d.*")) {

        } else {
            System.out.println("Password must contain at least one digit");
        }



        if ( userName.equals("admin") && passWord.equals("1234")){
            System.out.println("Login successful");

        }else {

            while (attempts > 0) {
                System.out.println("Attempt " + attemptNumber + ": " + "Login filed");
               --attempts;
                 attemptNumber++;

            }
            System.out.println("Account locked");
        }

        for (int i = 0; i < userName.length(); i++){
            System.out.print(userName.charAt(i));
        }

    }



}