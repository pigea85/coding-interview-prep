package String;

public class ReverseString {

    public static String reverseStringUsingLoop(String str){
        String reversedStr = "";
        for (int i=str.length()-1; i>=0; i--){
            reversedStr += str.charAt(i);
        }
        return reversedStr;
    }

    public static String reverseStringUsingStringBuilder(String str){
        if (str == null || str.isEmpty()){
            return null;
        }
        StringBuilder reversedStr = new StringBuilder();
        for (int i=str.length()-1; i>=0; i--){
            reversedStr.append(str.charAt(i));
        }
        return reversedStr.toString();
    }

    public static void main(String[] args) {
        String str = "Pranav";

//        Using StringBuilder:
//        StringBuilder reversedStr = new StringBuilder(str);
//        reversedStr.reverse();
//        System.out.println("Original String: " + str);
//        System.out.println("Reversed String: " + reversedStr);

        System.out.println(reverseStringUsingStringBuilder(str));
    }
}
