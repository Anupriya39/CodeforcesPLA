import java.util.*;
 
public class Main {
 
    static long sum(long m, long k) {
        if (m <= k) {
            return m * (m + 1) / 2;
        }
 
        long first = k * (k + 1) / 2;
        long d = m - k;
 
        return first + d * (2 * k - d - 1) / 2;
    }
 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
 
        int t = sc.nextInt();
 
        while (t-- > 0) {
            long k = sc.nextLong();
            long x = sc.nextLong();
 
            long low = 1;
            long high = 2 * k - 1;
            long ans = high;
 
            while (low <= high) {
                long mid = low + (high - low) / 2;
 
                if (sum(mid, k) >= x) {
                    ans = mid;
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            }
 
            System.out.println(ans);
        }
 
        sc.close();
    }
}