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
        System.out.println("Your password score: " + passwordScore + "/80");
        String passwordStrength= "";
        if (passwordScore == 0) {
            passwordStrength = "Invalid ❌";
        } else if (passwordScore < 31) {
            passwordStrength = "Very Weak 🔴 (1/5)";
        } else if (passwordScore < 41) {
            passwordStrength = "Weak 🟠 (2/5)";
        } else if (passwordScore < 51) {
            passwordStrength = "Moderate 🟡 (3/5)";
        } else if (passwordScore < 66) {
            passwordStrength = "Strong 🟢 (4/5)";
        } else {
            passwordStrength = "Very Strong 💪 (5/5)";
        }
        System.out.println(passwordStrength);
        input.close();
    }
}
