public class PasswordLength {
    
    public static int lengthChecker(String password){
        int passwordLength = password.length();
        int passwordScore = 0;
        if (passwordLength < 8) {
            passwordScore = 0;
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