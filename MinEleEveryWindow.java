
import java.util.*;

public class MinEleEveryWindow {

    public static void printArr(List<Integer> Arr) {
        for (int i = 0; i < Arr.size(); i++) {
            System.out.print(Arr.get(i) + " ");
        }
    }
//min ele in subarr 

    public static List<Integer> MinEleSubArrWindow(int arr[], int k) {
        List<Integer> result = new ArrayList<>();
        List<Integer> minTemp = new ArrayList<>();
        int left = 0;
        int right = 0;

        while (right < arr.length) {

            //step1
            if ((minTemp.size()) == 0) {
                minTemp.add(right);
            } else if (arr[minTemp.get(minTemp.size() - 1)] < arr[right]) {
                minTemp.add(right);
            } else {

                while (!minTemp.isEmpty() && arr[minTemp.get(minTemp.size() - 1)] > arr[right]) {
                    minTemp.remove(minTemp.size() - 1);
                }
                minTemp.add(right);

            }

            //step2
            if ((right - left + 1) == k) {
                int maxEle = arr[minTemp.get(0)];

                result.add(maxEle);

                if (!minTemp.isEmpty() && minTemp.get(0) == left) {
                    minTemp.remove(0);
                }

                left++;

            }
            right++;

        }
        return result;
    }

    public static void main(String[] args) {
        int arr[] = {1, 3, -1, -3, 5, 3, 6};
        int k = 3;
        printArr(MinEleSubArrWindow(arr, k));
    }
}
