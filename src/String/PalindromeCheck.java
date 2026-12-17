package String;

public class PalindromeCheck {

    public static Boolean checkPalindrome(String str){

        if (str.contains(" ")){
            str = str.replace(" ", "");
        }
        String rev = "";
        for (int i=str.length()-1; i>=0; i--){
            rev = rev + str.charAt(i);
        }
        return str.equals(rev);
    }

    public static void main(String[] args) {

        String str = "nurses run";
        System.out.println(checkPalindrome(str.toLowerCase()));
    }
}
