import java.util.Scanner;

public class MicroAndArrayUpdate {
    public static void main(String args[]) throws Exception {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();

            int minVal = Integer.MAX_VALUE;
            for (int i = 0; i < n; i++) {
                int val = sc.nextInt();
                if (val < minVal) {
                    minVal = val;
                }
            }

            if (minVal >= k) {
                System.out.println(0);
            } else {
                System.out.println(k - minVal);
            }
        }
        sc.close();
    }
}
