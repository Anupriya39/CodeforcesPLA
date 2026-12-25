import java.util.*;
 
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
 
        int t = sc.nextInt();
 
        while (t-- > 0) {
            long n = sc.nextLong();
            boolean found = false;
 
            for (long k = 2; k * k + k + 1 <= n; k++) {
                long sum = 1;
                long power = 1;
 
                while (sum < n) {
                    if (power > n / k) {
                        break;
                    }
 
                    power *= k;
 
                    if (sum > n - power) {
                        break;
                    }
 
                    sum += power;
                }
 
                if (sum == n) {
                    found = true;
                    break;
                }
            }
 
            System.out.println(found ? "YES" : "NO");
        }
 
        sc.close();
    }
}