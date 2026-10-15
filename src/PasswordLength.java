public class PasswordLength {
    
    public static int lengthChecker(String password){
        int passwordLength = password.length();
        int passwordScore = 0;
        if (passwordLength < 8) {
            passwordScore = 0;
            System.out.println("Password is too short ❌ Must be 8 or more characters.");
        } else if (passwordLength < 12) {
            passwordScore += 10;
        } else if (passwordLength < 16) {
            passwordScore += 20;
        } else {
            passwordScore += 30;
        }
        return passwordScore;
    }
}