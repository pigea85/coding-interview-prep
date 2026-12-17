package Array;

public class MoveZeroes {

    public static int[] moveZeroes(int arr[]){

        int insertPos = 0;
        for (int i=0; i<arr.length; i++){
            if (arr[i] != 0){
                arr[insertPos] = arr[i];
                insertPos++;
            }
        }
        while (insertPos < arr.length){
            arr[insertPos] = 0;
            insertPos++;
        }
        return arr;
    }

    public static void main(String[] args) {

        int[] arr = {0,1,0,3,12};
        int result[] = moveZeroes(arr);
        for (int num : result){
            System.out.print(num + " ");
        };

    }
}
