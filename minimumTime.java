
public class minimumTime {
//1.minEle from timeArr

    public static long minEle(long time[]) {

        long min = Integer.MAX_VALUE;
        for (long num : time) {
            min = Math.min(num, min);
        }
        return min;
    }
 
    //2. check
    public static long ispossible(long time[], long mid) {
        long trips = 0;

        for (int i = 0; i < time.length; i++) {
             
                trips += mid / time[i];
          
        }
        return trips;
    }

    public static long minimumTime(long time[], long trips) {
        long left = minEle(time);
        long right =minEle(time)*trips;
        long minimumTime = -1;
        while (left <= right) {

            //mid
            long mid = left + (right - left) / 2;
            long check = ispossible(time, mid);
            if (check >= trips) {
                minimumTime = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }

        }
        return minimumTime;
    }

    public static void main(String[] args) {
        long time[] = {1,3,5};
        long trips = 8;
        System.out.println(minimumTime(time, trips));
    }
}
