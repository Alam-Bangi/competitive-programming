import java.util.Scanner;

class TestClass {
    public static void main(String args[] ) throws Exception {
        Scanner sc = new Scanner(System.in);

        int X = sc.nextInt();
        int Y = sc.nextInt();
        int s = sc.nextInt();
        int T = sc.nextInt();

        int count = 0;
        for (int i = Math.max(0, X); i <= X + s; i++) {
            for (int j = Math.max(0, Y); j <= Y + s; j++) {
                if (i + j <= T) {
                    count++;
                }
            }
        }
        System.out.println(count);
        sc.close();
    }
}

