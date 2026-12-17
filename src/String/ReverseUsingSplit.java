package String;

public class ReverseUsingSplit {

    public static String reverse(String str){

        String words[] = str.split(" ");
        String revSentence = "";
        for (int i=0; i<words.length; i++){
            String revWord = "";
            String word = words[i];
            for (int j =word.length()-1;j>=0; j--){
                revWord = revWord + word.charAt(j);
            }
            revSentence+=revWord+" ";
        }
        return revSentence;
    }

    public static void main(String[] args) {

        String str = "I Love Java";
        System.out.println(reverse(str));

    }
}
