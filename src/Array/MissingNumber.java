package Array;

public class MissingNumber {

    public static int findMissingNumvber(int arr[], int k){
        int expectedSum = k * (k + 1 ) / 2;
        int actualSum = 0;
        for(int num : arr){
            actualSum+=num;
        }
        return expectedSum - actualSum;
    }

    public static void main(String[] args) {

        int arr[] = {1,3,4,5};
        System.out.println(findMissingNumvber(arr, 5));

    }
}
