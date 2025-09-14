 public class Bouquets {

    // 🔹 1. Find maximum element in array (this = latest day any flower blooms)
    public static int MaxEle(int bloomDay[]) {
        int max = bloomDay[0];
        for (int val : bloomDay) {
            if (val > max) {
                max = val;
            }
        }
        return max;
    }

    // 🔹 2. Check how many bouquets can be made if "mid" = current day guess
    // Logic:
    // - Traverse array
    // - If flower blooms (bloomDay[i] <= mid), count it
    // - Need k adjacent to form 1 bouquet
    // - If interrupted, reset count
    public static int ispossible(int bloomDay[], int k, int mid) {
        int Bouquet = 0;     // total bouquets formed
        int countK = k;      // flowers needed for current bouquet

        for (int i = 0; i < bloomDay.length; i++) {
            if (bloomDay[i] <= mid) {    // flower bloomed by day mid
                countK--;                // one flower added
                if (countK == 0) {       // bouquet completed
                    Bouquet++;
                    countK = k;          // reset for next bouquet
                }
            } else {
                countK = k;              // break → restart adjacency count
            }
        }
        return Bouquet; // total bouquets we can form by day mid
    }

    // 🔹 3. Binary Search on Answer (BSA)
    // - Search range = [1 .. max(bloomDay)]
    // - mid = current day guess
    // - If we can make ≥ m bouquets → store and try smaller day
    // - Else → need bigger day
    public static int Bouquets(int bloomDay[], int m, int k) {
        int left = 1;                   // earliest possible day
        int right = MaxEle(bloomDay);   // latest bloom day
        int res = -1;                   // answer

        // Quick check: not enough flowers
        if (bloomDay.length < m * k) {
            return -1;
        }

        while (left <= right) {
            int mid = left + (right - left) / 2;   // guess a day
            int bouquets = ispossible(bloomDay, k, mid);

            if (bouquets >= m) {
                res = mid;          // possible → save
                right = mid - 1;    // try earlier (minimize day)
            } else {
                left = mid + 1;     // not enough → need later
            }
        }
        return res;
    }

    // 🔹 4. Driver code
    public static void main(String[] args) {
        int bloomDay[] = {7,7,7,7,13,11,12,7};
        int m = 2;
        int k = 3;
        System.out.println(Bouquets(bloomDay, m, k));   
    }
}
