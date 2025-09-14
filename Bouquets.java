 public class Bouquets {

    // 🔹 Find maximum bloom day
    public static int MaxEle(int bloomDay[]) {
        int max = bloomDay[0];
        for (int val : bloomDay) {
            if (val > max) max = val;
        }
        return max;
    }

    // 🔹 Find minimum bloom day
    public static int MinEle(int bloomDay[]) {
        int min = Integer.MAX_VALUE;
        for (int val : bloomDay) {
            min = Math.min(min, val);
        }
        return min;
    }

    // 🔹 Check how many bouquets can be made by "mid" day
    public static int ispossible(int bloomDay[], int k, int mid) {
        int Bouquet = 0;
        int countK = k;

        for (int i = 0; i < bloomDay.length; i++) {
            if (bloomDay[i] <= mid) {    // flower bloomed
                countK--;
                if (countK == 0) {       // k adjacent formed → 1 bouquet
                    Bouquet++;
                    countK = k;
                }
            } else {                     // reset if not adjacent
                countK = k;
            }
        }
        return Bouquet;
    }

    // 🔹 Binary Search on Answer (minDay)
    public static int Bouquets(int bloomDay[], int m, int k) {
        int left = MinEle(bloomDay);     // earliest bloom day
        int right = MaxEle(bloomDay);    // latest bloom day
        int res = -1;

        if (bloomDay.length < m * k) return -1; // not enough flowers

        while (left <= right) {
            int mid = left + (right - left) / 2;  // try mid day
            int bouquets = ispossible(bloomDay, k, mid);

            if (bouquets >= m) {          // possible → try smaller day
                res = mid;
                right = mid - 1;
            } else {                      // not possible → need more days
                left = mid + 1;
            }
        }
        return res;
    }

    public static void main(String[] args) {
        int bloomDay[] = {7, 7, 7, 7, 13, 11, 12, 7};
        int m = 2, k = 3;
        System.out.println(Bouquets(bloomDay, m, k));
    }
}
