package Array;

public class CountEvenOdd {

    public static void countOddEven(int arr[]){

        int odd=0;
        int even = 0;
        for (int num : arr){
            if (num %2 == 0){
                even++;
            }else {
                odd++;
            }
        }
        System.out.println("Odd: "+odd);
        System.out.println("Even: "+even);
    }

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5};
        countOddEven(arr);

    }
}
