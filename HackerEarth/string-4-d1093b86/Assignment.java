import java.util.Scanner;

class TestClass {
    public static void main(String args[] ) throws Exception {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        String s = sc.next();
        
        int[] freq = new int[26];
        int maxFreq = 0;
        
        for (int i = 0; i < n; i++) {
            int index = s.charAt(i) - 'a';
            freq[index]++;
            if (freq[index] > maxFreq) {
                maxFreq = freq[index];
            }
        }   
        System.out.println(n - maxFreq);
        sc.close();
    }        
}

