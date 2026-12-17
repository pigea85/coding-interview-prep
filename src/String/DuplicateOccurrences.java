package String;

public class DuplicateOccurrences {

    public static void countDuplicateOccurrences(String str){

        char arr[] = str.toCharArray();

        for (int i=0; i<str.length(); i++){
            int count = 1;
            if (arr[i] == '0'){
                continue;
            }
            for (int j=i+1; j<str.length(); j++){

                if (arr[i] == arr[j]){
                    count ++;
                    arr[j] = '0';
                }
            }
            if (count>1){
                System.out.println(arr[i]+"->"+count);
            }
        }

    }

    public static void main(String[] args) {

        String str = "pranavpp";
        countDuplicateOccurrences(str);

    }
}
