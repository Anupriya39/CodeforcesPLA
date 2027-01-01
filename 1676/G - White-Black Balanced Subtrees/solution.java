import java.util.*;
 
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
 
        int t = sc.nextInt();
 
        while (t-- > 0) {
            int n = sc.nextInt();
 
            int[] parent = new int[n + 1];
 
            for (int i = 2; i <= n; i++) {
                parent[i] = sc.nextInt();
            }
 
            String s = sc.next();
 
            int[] sum = new int[n + 1];
 
            for (int i = 1; i <= n; i++) {
                sum[i] = (s.charAt(i - 1) == 'W') ? 1 : -1;
            }
 
            for (int i = n; i >= 2; i--) {
                sum[parent[i]] += sum[i];
            }
 
            int ans = 0;
 
            for (int i = 1; i <= n; i++) {
                if (sum[i] == 0) {
                    ans++;
                }
            }
 
            System.out.println(ans);
        }
 
        sc.close();
    }
}