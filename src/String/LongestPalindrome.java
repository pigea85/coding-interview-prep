package String;

import com.sun.source.doctree.SeeTree;

public class LongestPalindrome {

    public static String checkLongestPalindrome(String str) {

        String longest = "";

        for (int i=0; i<str.length(); i++){
            for (int j=i; j<str.length(); j++){
                String sub = str.substring(i, j+1);
                if (isPalindrome(sub) && sub.length() >longest.length()){
                    longest = sub;
                }
            }
        }
        return longest;
    }

    public static boolean isPalindrome(String str){
        int left = 0;
        int right = str.length()-1;

        while (left < right){
            if (str.charAt(left) != str.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static void main(String[] args) {

        String str = "racecar";
        System.out.println(checkLongestPalindrome(str));

    }
}
