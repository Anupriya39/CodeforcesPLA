import java.util.*;
 
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
 
        int t = sc.nextInt();
 
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];
 
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
 
            for (int k = 1; k <= n; k++) {
                int low = 1;
                int high = k;
                int ans = 1;
 
                while (low <= high) {
                    int mid = low + (high - low) / 2;
 
                    if (a[k - mid] >= mid) {
                        ans = mid;
                        low = mid + 1;
                    } else {
                        high = mid - 1;
                    }
                }
 
                System.out.print(ans + " ");
            }
 
            System.out.println();
        }
 
        sc.close();
    }
}