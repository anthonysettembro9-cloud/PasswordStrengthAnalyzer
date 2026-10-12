import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a password: ");
        String password = input.nextLine();
        int passwordLength = password.length();
        System.out.println("Password length: " + passwordLength);
        int passwordScore;
        if (passwordLength < 8) {
            passwordScore = 0;
        } else if (passwordLength < 12) {
            passwordScore = 10;
        } else if (passwordLength < 16) {
            passwordScore = 20;
        } else {
            passwordScore = 30;
        }

        System.out.println("Your password score: " + passwordScore);
       
        input.close();
    }
}
