import java.util.*;
 
public class Main {
 
    static class Cave {
        long required;
        int monsters;
 
        Cave(long required, int monsters) {
            this.required = required;
            this.monsters = monsters;
        }
    }
 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
 
        int t = sc.nextInt();
 
        while (t-- > 0) {
            int n = sc.nextInt();
 
            Cave[] caves = new Cave[n];
 
            for (int i = 0; i < n; i++) {
                int k = sc.nextInt();
                long required = 0;
 
                for (int j = 0; j < k; j++) {
                    long armor = sc.nextLong();
 
                    required = Math.max(required, armor - j + 1);
                }
 
                caves[i] = new Cave(required, k);
            }
 
            Arrays.sort(caves, (x, y) ->
                Long.compare(x.required, y.required)
            );
 
            long power = 0;
 
            for (Cave cave : caves) {
                power = Math.max(power, cave.required);
                power += cave.monsters;
            }
 
            long answer = power;
 
            for (Cave cave : caves) {
                answer -= cave.monsters;
            }
 
            System.out.println(answer);
        }
 
        sc.close();
    }
}