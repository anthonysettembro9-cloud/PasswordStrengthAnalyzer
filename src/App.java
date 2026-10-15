import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a password: ");
        String password = input.nextLine();
        int passwordScore = 0;
       
        passwordScore += CapitalLetters.checkAllCaps(password);
        passwordScore += CapitalLetters.checkAllLower(password);
 
        passwordScore += PasswordLength.lengthChecker(password);
        passwordScore += NumberChecker.numberCounter(password);
        
        if ((CapitalLetters.checkAllCaps(password) == 0) || (CapitalLetters.checkAllLower(password) == 0) || (PasswordLength.lengthChecker(password) == 0) || (NumberChecker.numberCounter(password) == 0)){
            passwordScore = 0;
        }
        System.out.println("Your password score: " + passwordScore);
       
        input.close();
    }
}
