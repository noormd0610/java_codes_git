
public class RecursionLastOccur {

    public static int RecursionLastOccur(int arr[], int target, int i) {
        //base case
        if (i == arr.length) {
            return -1;
        }

        //recursive func call
        int isFound = RecursionLastOccur(arr, target, i + 1);

        //curr work
        if (isFound==-1 && arr[i]==target) {
            return i;
        }
        return isFound;
    }

    public static void main(String[] args) {
        int arr[] = {2,6,8,6,7,2};
        int i = 0;
        int target = 2;
        System.out.println(RecursionLastOccur(arr, target, i));
    }
}
