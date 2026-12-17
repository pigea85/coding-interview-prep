package Array;

//Rotate Array by 1 position
public class RotateArray {

    public static int[] rotateByOne(int arr[]){

        int last = arr[arr.length-1];
        for (int i=arr.length - 1; i>0; i--){
            arr[i] = arr[i-1];
        }
        arr[0] = last;
        return arr;
    }

    public static void main(String[] args) {

        int arr[] = {1,2,3,4,5};
        int result[] = rotateByOne(arr);
        for(int num : result){
            System.out.print(num + " ");
        }

    }
}
