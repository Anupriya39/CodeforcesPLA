import java.util.*;
 
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
 
        int t = sc.nextInt();
 
        while (t-- > 0) {
            int n = sc.nextInt();
            long k = sc.nextLong();
 
            long[] a = new long[n];
 
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextLong();
            }
 
            long ans = 0;
 
            for (int bit = 30; bit >= 0; bit--) {
                long cost = 0;
                long mask = 1L << bit;
 
                for (int i = 0; i < n; i++) {
                    if ((a[i] & mask) == 0) {
                        cost++;
                    }
                }
 
                if (cost <= k) {
                    k -= cost;
                    ans |= mask;
                }
            }
 
            System.out.println(ans);
        }
 
        sc.close();
    }
}