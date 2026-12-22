import java.util.*;
 
public class Main {
    static final long MOD = 998244353L;
 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
 
        while (t-- > 0) {
            String s = sc.next();
 
            int n = s.length();
            int deletions = 0;
            long ways = 1;
 
            int i = 0;
 
            while (i < n) {
                int j = i;
 
                while (j < n && s.charAt(j) == s.charAt(i)) {
                    j++;
                }
 
                int len = j - i;
 
                deletions += len - 1;
                ways = (ways * len) % MOD;
 
                i = j;
            }
 
            for (int x = 1; x <= deletions; x++) {
                ways = (ways * x) % MOD;
            }
 
            System.out.println(deletions + " " + ways);
        }
 
        sc.close();
    }
}