package String;

public class CountDigitsSpacesAlphabets {

    public static void countDigitsSpacesAlphabets(String str) {

        int digits = 0;
        int spaces = 0;
        int alpabets = 0;
        int specialChars = 0;

        for (int i=0; i<str.length(); i++){
            char ch = str.charAt(i);
            if ((ch >= 'a' && ch <= 'z') ||
            (ch >= 'A' && ch<= 'Z')){
                alpabets++;
            } else if ((ch >= '0' && ch <= '9')) {
                digits++;
            } else if (ch == ' ') {
                spaces++;
            }else {
                specialChars++;
            }
        }

        System.out.println("Alpabets: " +alpabets);
        System.out.println("Digits: "+ digits);
        System.out.println("Spaces: "+spaces);
        System.out.println("Special chars: "+specialChars);
    }
    public static void main(String[] args) {

        String str = "Hello #2026";
        countDigitsSpacesAlphabets(str);


    }
}
