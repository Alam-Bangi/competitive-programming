# Total Cost

### Problem Description
A travel agency is selling flight tickets. The initial price of a single ticket is `P` currency units. There are `S` total tickets available. However, due to high demand, once the number of remaining tickets drops to `T` or fewer, the price per ticket increases to `H` currency units. Given that you need to purchase exactly `x` tickets, compute the minimum total cost required to buy them.

### Important Notes
* **Platform:** HackerEarth
* **Track:** Basic Programming — Basics of Implementation
* **Difficulty:** Easy
* **Problem Link:** [Total Cost on HackerEarth](https://www.hackerearth.com/community/problem/algorithm/airfares-dbef7f12)

### Method & Approach
The ticket pricing changes dynamically based on the current availability inventory. We need to split the `x` tickets into two price categories depending on the threshold `T`.

1. **Calculate Tickets At Initial Price:** The total number of tickets that can be bought at the initial price `P` before the price increases is given by `S - T`.
2. **Handle Allocation:** 
   * If the required tickets `x` <= `(S - T)`, all `x` tickets are purchased at price `P`.
   * If `x` > `(S - T)`, then `(S - T)` tickets are purchased at price `P`, and the remaining `x - (S - T)` tickets must be bought at the higher price `H`.
3. **Compute and Print:** Accumulate the final sum using a 64-bit integer (`long` in Java) to safely prevent potential integer overflow issues during multiplication.

### Time and Space Complexity
* **Time Complexity:** `O(1)` since the solution relies on direct mathematical calculations and conditional routing without any loops.
* **Auxiliary Space Complexity:** `O(1)` because the calculation only requires a few local variables to compute the total cost.

### Solution (Java 8)

```java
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
```

