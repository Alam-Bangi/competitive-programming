import java.util.*;

class TestClass {
    public static void main(String args[] ) throws Exception {
        Scanner sc = new Scanner(System.in);

        long remainingKm = sc.nextLong(); 
        long normalKm = sc.nextLong(); 
        int n = sc.nextInt();  

        Map<Long, Long> exceptionMap = new HashMap<>();
        for (int i = 0; i < n; i++) {
            long day = sc.nextLong();
            long maxKm = sc.nextLong();
            exceptionMap.put(day, maxKm);
        }

        long currentDay = 1;
        while (remainingKm > 0) {
            long kmToday = exceptionMap.getOrDefault(currentDay, normalKm);
            remainingKm -= kmToday;

            if (remainingKm <= 0) {
                System.out.println(currentDay);
                sc.close();
                return;
            }
            currentDay++;
        }
        sc.close();
    }
}
