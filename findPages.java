//Book Allocation Problem
public class findPages {

    //To find Max ele in arr
    public static int FindMax(int arr[]) {
        int max = Integer.MIN_VALUE;
        for (int num : arr) {
            max = Math.max(max, num);
        }
        return max;
    }

    //To sum arr ele  
    public static int SumArr(int arr[]) {
        int sum = 0;
        for (int num : arr) {
            sum += num;
        }
        return sum;
    }

//check
    public static int isPossible(int arr[], int pages) {
        int students = 1;
        int studentPages = 0;

        for (int i = 0; i < arr.length; i++) {
            if (studentPages + arr[i] <= pages) {
                studentPages += arr[i];
            } else {
                students++;
                studentPages = arr[i];
            }
        }
        return students;
    }

    public static int findPages(int arr[], int students) {

        int left = FindMax(arr);
        int right = SumArr(arr);
if(arr.length<students) return -1;
        while (left <= right) {

            int mid = left + (right - left) / 2;
            int check = isPossible(arr, mid);
            if (check <= students) {
                right = mid - 1;
            } else if (check > students) {
                left = mid + 1;
            }
        }
        return left;
    }                                                                                                              

    public static void main(String[] args) {
        int arr[] = {12, 34, 67, 90};
        int students = 2;
        System.out.println(findPages(arr, students));
    }
}
