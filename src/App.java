import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a password: ");
        String password = input.nextLine();
        int passwordScore = 0;
        int lowerCasePresent = 0;
        int upperCasePresent = 0;
        int symbolScore = 0;
        int lengthValid = 0;
        int numberScore = 0;
       
        lowerCasePresent += CapitalLetters.checkLowercasePresent(password);
        upperCasePresent += CapitalLetters.checkUppercasePresent(password);
        symbolScore += SymbolChecker.symbolCounter(password);
        lengthValid += PasswordLength.lengthChecker(password);
        numberScore += NumberChecker.numberCounter(password);
        passwordScore = lowerCasePresent + upperCasePresent + symbolScore + lengthValid + numberScore;
        if (((lowerCasePresent == 0) || (upperCasePresent == 0) || (lengthValid == 0) || (numberScore) == 0) || (symbolScore == 0)){
            passwordScore = 0;
        }
        System.out.println("Your password score: " + passwordScore);
       
        input.close();
    }
}
