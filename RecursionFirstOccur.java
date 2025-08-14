
public class RecursionFirstOccur {

    //Recursion First Occurence
    public static int firstOccurence(int arr[], int target, int i) {
        //base case
        if (i == arr.length) {
            return -1;
        }
      // curr work
        if (arr[i] == target) {
            return i;
        }

        //recursive func call
        return firstOccurence(arr, target, i + 1);

    }

    public static void main(String[] args) {
        int arr[] = {2, 4, 5, 43, 5};
        int target = 2;
        int i = 0;
        System.out.println(firstOccurence(arr, target, i));
    }
}
