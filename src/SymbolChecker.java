public class SymbolChecker {
    
    public static int symbolCounter(String password) {
        int passwordScore = 0;
        int symbolCount = 0;
        for (int i = 0; i < password.length(); i++){
            char character = password.charAt(i);
            if ((Character.isLetterOrDigit(character) || (Character.isWhitespace(character)))) {
                symbolCount += 0;
            } else {
                symbolCount++;
            }
        }
        if (symbolCount == 0) {
            passwordScore = 0;
            System.out.println("Password must contain a special character ❌ (i.e. \"!\", \"$\")");
        } else if (symbolCount == 1) {
            passwordScore = 5;
        } else if (symbolCount == 2) {
            passwordScore = 10;
        } else if (symbolCount == 3) {
            passwordScore = 15;
        } else {
            passwordScore = 20;
        }
        return passwordScore;
    } 
}