import java.util.Scanner;

class TestClass {
    public static void main(String args[] ) throws Exception {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        int goldenCount = 0;
        for (int i = 0; i < n; i++) {
            double w = sc.nextDouble();
            double h = sc.nextDouble();
            
            double ratio = Math.max(w, h) / Math.min(w, h);
            if (ratio >= 1.6 && ratio <= 1.7) {
                goldenCount++;
            }
        }
        System.out.println(goldenCount);        
        sc.close();
    }
}
