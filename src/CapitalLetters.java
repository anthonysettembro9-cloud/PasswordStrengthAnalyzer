public class CapitalLetters {

    int passwordScore = 0;
   
    public static int checkAllCaps(String password){
        int passwordScore = 0;
        String passwordUpper = password.toUpperCase();
        if (password.equals(passwordUpper)){
             passwordScore = 0;
        } else {
            passwordScore += 5;
        } return passwordScore;
        
    }
    public static int checkAllLower(String password){
        int passwordScore = 0;
        String passwordLower = password.toLowerCase();
        if (password.equals(passwordLower)){
            
        } else {
            passwordScore += 5;
        } return passwordScore;
        
    }
}