import java.util.*;
 
public class Main {
    static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
 
        int t = sc.nextInt();
 
        while (t-- > 0) {
            int n = sc.nextInt();
 
            int[] count = new int[30];
 
            for (int i = 0; i < n; i++) {
                int x = sc.nextInt();
 
                for (int j = 0; j < 30; j++) {
                    if ((x & (1 << j)) != 0) {
                        count[j]++;
                    }
                }
            }
 
            int g = 0;
 
            for (int j = 0; j < 30; j++) {
                g = gcd(g, count[j]);
            }
 
            for (int k = 1; k <= n; k++) {
                if (g % k == 0) {
                    System.out.print(k + " ");
                }
            }
 
            System.out.println();
        }
 
        sc.close();
    }
}