package String;

public class VowelsAndConsonents {

    public static void countVowelsAndConsonents(String str){
        str = str.toLowerCase();
        int vowels = 0;
        int consonents = 0;

        for (int i=0; i<str.length(); i++){

            char ch = str.charAt(i);
            if (ch >='a' && ch <= 'z'){
                switch (ch){
                    case 'a':
                    case 'e':
                    case 'i':
                    case 'o':
                    case 'u':
                        vowels++;
                        break;
                    default:
                        consonents++;
                }
            }
        }
        System.out.println("Count of vowels: "+vowels);
        System.out.println("Count of consonents: "+consonents);
    }

    public static void main(String[] args) {

        String str = "Hello World";
        countVowelsAndConsonents(str);

    }
}
