
public class MergeArr {

    public static void printArr(int a[], int b[]) {
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }
        for (int j = 0; j < b.length; j++) {
            System.out.print(b[j] + " ");
        }
    }

    public static void isGreater(int a[], int b[], int left, int right) {
        if (a[left] > b[right]) {
            int temp = a[left];
            a[left] = b[right];
            b[right] = temp;
        }

    }

    public static void mergeArrays(int a[], int b[]) {
        int n = a.length;
        int m = b.length;
        int len = (n + m);
        int gap = (len / 2) + (len % 2);

        while (gap > 0) {
            int left = 0;
            int right = left + gap;
            while (right < len) {
                //three conditions

                //1( arr1 &arr2)
                if (left < n && right >= n) {
                    isGreater(a, b, left, right - n);

                } else if (left >= n ) {  // left&right in arr2 
                    isGreater(b, b, left - n, right - n);

                } else {                     // left&right in arr1
                    isGreater(a, a, left, right);
                }
                left++;
                right++;
            }
            if (gap == 1) {
                break;
            }
            gap = (gap / 2) + (gap % 2);
        }
    }

    public static void main(String[] args) {
        int a[] = {2, 4, 7, 10};
        int b[] = {2, 3};
        mergeArrays(a, b);
        printArr(a, b);
    }
}
