package String;

import java.util.Arrays;

public class Anagram {

    public static boolean checkAnagramBySort(String s1, String s2) {

        if (s1.length() != s2.length()){
            return false;
        }

        char arr1[] = s1.toLowerCase().toCharArray();
        char arr2[] = s2.toLowerCase().toCharArray();

        Arrays.sort(arr1);
        Arrays.sort(arr2);

        return Arrays.equals(arr1,arr2);

    }

    public static boolean checkAnagramByFreq(String s1, String s2) {

        if (s1.length() != s2.length()){
            return false;
        }

        char arr1[] = s1.toCharArray();
        char arr2[] = s2.toCharArray();

        int freq[] = new int[26];

        for (int i=0; i<s1.length(); i++){
            freq[s1.charAt(i) - 'a']++;
            freq[s2.charAt(i) - 'a']--;
        }

        for (int count : freq){
            if (count != 0){
                return false;
            }
        }
        return true;
    }


        public static void main(String[] args) {

        String s1 = "listen";
        String s2 = "silent";
        System.out.println(checkAnagramBySort(s1, s2));
        System.out.println(checkAnagramByFreq(s1, s2));

    }
}
