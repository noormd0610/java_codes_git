
public class BackTracking {

    public static void printArr(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();

    }

    public static void bc(int arr[], int i, int val) {
        //base case
        if (i == 5) {
            printArr(arr);
            return;
        }
        //kaam
        arr[i] = val;

        bc(arr, i + 1, val + 1);//recursion func call
        arr[i] = arr[i] - 2; //backtracking step
    }

    public static void main(String[] args) {
        int arr[] = new int[5];
        bc(arr, 0, 1);
        System.out.println("After Backtracking = ");
        printArr(arr);
    }
}
