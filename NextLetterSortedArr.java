
public class NextLetterSortedArr {

    public static char NextLetter(char arr[], char target) {
        int left = 0;
        int right = arr.length - 1;
        char res = '#';

        while (left <= right) {

            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {
                left = mid + 1;
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                res = arr[mid];
                right = mid - 1;
            }
        }
        return res;
    }

    public static void main(String[] args) {
        char arr[] = {'a', 'c', 'f', 'h'};
        char target = 'h';
        System.out.println(NextLetter(arr, target));

    }
}
