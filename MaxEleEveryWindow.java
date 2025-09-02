import java.util.*;

 public class MaxEleEveryWindow{

    public static void printArr(List<Integer> Arr) {
        for (int i = 0; i < Arr.size(); i++) {
            System.out.print(Arr.get(i) + " ");
        }
    }
//max ele in subarr 
    public static List<Integer> maxSub(int arr[], int k) {
        List<Integer> result = new ArrayList<>();
        List<Integer> maxTemp = new ArrayList<>();
        int left = 0;
        int right = 0;

        while (right < arr.length) {

            //step1
            if (maxTemp.size() == 0) {
                maxTemp.add(right);
            } else if (arr[maxTemp.get(maxTemp.size() - 1)] > arr[right]) {
                maxTemp.add(right);
            } else {

                while (!maxTemp.isEmpty() && arr[maxTemp.get(maxTemp.size() - 1)] < arr[right]) {
                    maxTemp.remove(maxTemp.size() - 1);
                }
                maxTemp.add(right);

            }

            //step2
            if ((right - left + 1) == k) {
                int maxEle = arr[maxTemp.get(0)];

                result.add(maxEle);

                if (!maxTemp.isEmpty() && maxTemp.get(0) == left) {
                    maxTemp.remove(0);
                }

                left++;
                
            }
            right++;

        }
        return result;
    }

    public static void main(String[] args) {
        int arr[] = {1, 3, -1, -3, 5, 3, 6, 7};
        int k = 3;
        printArr(maxSub(arr, k));
    }
 
}
