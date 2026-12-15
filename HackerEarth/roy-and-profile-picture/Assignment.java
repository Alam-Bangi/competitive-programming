import java.util.ArrayList;
import java.util.Scanner;

class TestClass {
    public static void main(String args[]) throws Exception {
        Scanner sc = new Scanner(System.in);
        
        int l = sc.nextInt();
        int n = sc.nextInt();
        
        ArrayList<String> outputs = new ArrayList<>();
        
        for (int i = 0; i < n; i++) {
            int w = sc.nextInt();
            int h = sc.nextInt();
            
            if (w < l || h < l) {
                outputs.add("UPLOAD ANOTHER");
            } else if (w == h) {
                outputs.add("ACCEPTED");
            } else {
                outputs.add("CROP IT");
            }
        }
        
        for (String result : outputs) {
            System.out.println(result);
        }
        sc.close();
    }
}
