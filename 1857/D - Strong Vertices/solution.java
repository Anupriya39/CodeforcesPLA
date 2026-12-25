import java.util.*;
 
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
 
        int t = sc.nextInt();
 
        while (t-- > 0) {
            int n = sc.nextInt();
 
            long[] a = new long[n];
            long[] c = new long[n];
 
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextLong();
            }
 
            long max = Long.MIN_VALUE;
 
            for (int i = 0; i < n; i++) {
                long b = sc.nextLong();
                c[i] = a[i] - b;
                max = Math.max(max, c[i]);
            }
 
            List<Integer> ans = new ArrayList<>();
 
            for (int i = 0; i < n; i++) {
                if (c[i] == max) {
                    ans.add(i + 1);
                }
            }
 
            System.out.println(ans.size());
 
            for (int index : ans) {
                System.out.print(index + " ");
            }
 
            System.out.println();
        }
 
        sc.close();
    }
}