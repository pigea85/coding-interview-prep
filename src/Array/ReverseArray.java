package Array;

public class ReverseArray {

    public static int[] reverseArray(int arr[]){

        int result[] = new int[arr.length];
        int j=0;
        for (int i=arr.length-1; i>=0; i--){
            result[j++] = arr[i];
        }
        return result;

    }

    public static void main(String[] args){
        int[] arr = {1,2,3,4,5};
        for (int num : reverseArray(arr)){
            System.out.print(num + " ");
        }
    }
}
