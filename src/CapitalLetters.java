public class CapitalLetters {
   
    public static int checkLowercasePresent(String password){
        int passwordScore = 0;
        boolean hasLowerCase = false;
        for (int i = 0; i< password.length(); i++){
            char character = password.charAt(i);
            if (Character.isLowerCase(character)){
                hasLowerCase = true;
            }
        }
        if (hasLowerCase == true) {
            passwordScore += 5;
        } else {
            System.out.println("Password must contain a LOWERCASE letter ❌");
        }
        return passwordScore;
    }

    public static int checkUppercasePresent(String password){
        int passwordScore = 0;
        boolean hasUpperCase = false;
        for (int i = 0; i< password.length(); i++){
            char character = password.charAt(i);
            if (Character.isUpperCase(character)){
                hasUpperCase = true;
            }
        }
        if (hasUpperCase == true) {
            passwordScore += 5;
        } else {
            System.out.println("Password must contain an UPPERCASE letter ❌");
        }
        return passwordScore;
    }
}