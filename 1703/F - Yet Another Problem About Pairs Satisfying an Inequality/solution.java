import java.util.*;
 
public class Main {
 
    static class FenwickTree {
        int[] bit;
        int n;
 
        FenwickTree(int n) {
            this.n = n;
            bit = new int[n + 1];
        }
 
        void update(int i) {
            while (i <= n) {
                bit[i]++;
                i += i & -i;
            }
        }
 
        int query(int i) {
            int sum = 0;
            while (i > 0) {
                sum += bit[i];
                i -= i & -i;
            }
            return sum;
        }
    }
 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
 
        int t = sc.nextInt();
 
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n + 1];
 
            for (int i = 1; i <= n; i++) {
                a[i] = sc.nextInt();
            }
 
            FenwickTree bit = new FenwickTree(n);
            long ans = 0;
 
            for (int j = 1; j <= n; j++) {
                if (a[j] < j) {
                    ans += bit.query(Math.min(a[j] - 1, n));
 
                    bit.update(j);
                }
            }
 
            System.out.println(ans);
        }
 
        sc.close();
    }
}