package Array;

public class SecondLargest {

    public static int findSecondLargest(int arr[]){
        
        int largest = Integer.MAX_VALUE;
        int secondLargest = Integer.MAX_VALUE;

        for (int num : arr){
            if (num < largest){
                secondLargest = largest;
                largest = num;
            } else if (num < secondLargest && num != largest) {
                secondLargest = num;
            }
        }
        if (secondLargest == Integer.MAX_VALUE){
            System.out.println("No second largest element in array");
        }
        return secondLargest;
    }

    public static void main(String[] args) {

        int[] arr = {10,50,14,45,99};
        System.out.println(findSecondLargest(arr));

    }
}
