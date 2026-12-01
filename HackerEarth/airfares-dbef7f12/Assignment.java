import java.util.Scanner;

class TestClass {
    public static void main(String args[] ) throws Exception {
        Scanner sc = new Scanner(System.in);
        
        int baseTicketCost = sc.nextInt();
        int initialAvailableSeats = sc.nextInt();
        int priceHikeThreshold = sc.nextInt();
        int hikedTicketCost = sc.nextInt();
        int totalFamilyMembers = sc.nextInt();
        
        long totalExpenditure = 0;
        int remainingSeats = initialAvailableSeats;
        
        for (int i = 0; i < totalFamilyMembers; i++) {
            if (remainingSeats <= priceHikeThreshold) {
                totalExpenditure += hikedTicketCost;
            } else {
                totalExpenditure += baseTicketCost;
            }            
            remainingSeats--;
        }
        System.out.println(totalExpenditure);
        sc.close();
    }
}
