public class NumberChecker {

    public static int numberCounter(String password){
        int passwordScore = 0;
        int numberCount = 0;
        for (int i = 0; i < password.length(); i++) {
            char character = password.charAt(i);
            if(Character.isDigit(character)) {
                numberCount++;
            }
        }
        if (numberCount == 0){
            passwordScore = 0;
            System.out.println("Password containts no numbers ❌");
        } else if (numberCount == 1) {
            passwordScore = 5;
        } else if (numberCount == 2) {
            passwordScore = 10;
        } else if (numberCount == 3) {
            passwordScore = 15;
        } else {
            passwordScore = 20;
        }
        return passwordScore;
    }
}