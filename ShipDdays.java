 public class ShipDdays {

    // 1. Find maximum weight (minimum possible capacity must be >= heaviest package)
    public static int FindMax(int weights[]) {
        int max = Integer.MIN_VALUE;
        for (int num : weights) {
            max = Math.max(max, num);
        }
        return max;
    }

    // 2. Find total sum of all weights (maximum possible capacity = carry all in 1 day)
    public static int FindSumOfWeights(int weights[]) {
        int sum = 0;
        for (int num : weights) {
            sum += num;
        }
        return sum;
    }

    // 3. Check how many days are required if ship capacity = 'capacity'
    public static int isPossible(int weights[], int capacity) {
        int days = 1;   // at least 1 day needed
        int load = 0;   // current day's load

        for (int i = 0; i < weights.length; i++) {
            // if adding next package exceeds capacity → new day needed
            if (load + weights[i] > capacity) {
                days++;
                load = weights[i]; // start new day with this package
            } else {
                load += weights[i]; // keep adding in current day
            }
        }
        return days; // total days used with this capacity
    }

    // 4. Binary Search to find minimum capacity that works within 'days'
    public static int ShipDdays(int weights[], int days) {
        int left = FindMax(weights);           // lower bound (heaviest package)
        int right = FindSumOfWeights(weights); // upper bound (all in one day)
        int capacity = 0;

        while (left <= right) {
            int mid = left + (right - left) / 2; // try middle capacity
            int check = isPossible(weights, mid);

            if (check <= days) { // if can ship within days
                capacity = mid;  // store as possible answer
                right = mid - 1; // try smaller capacity
            } else {
                left = mid + 1;  // need bigger capacity
            }
        }
        return capacity; // final minimum capacity
    }

    public static void main(String[] args) {
        int weights[] = {1,2,3,4,5,6,7,8,9,10};
        int days = 5;
        System.out.println(ShipDdays(weights, days)); // Expected: 15
    }
}
