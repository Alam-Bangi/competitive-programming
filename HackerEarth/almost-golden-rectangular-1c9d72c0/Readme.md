# Golden Rectangles

### Problem Description
You are given N rectangles, each with width W and height H. A rectangle is considered **golden** if the ratio of its longer side to its shorter side lies in the inclusive range [1.6, 1.7]. Compute the total number of golden rectangles among the N given rectangles.

### Important Notes
* **Platform:** HackerEarth
* **Track:** Algorithms — Searching (Linear Search)
* **Difficulty:** Easy
* **Problem Link:** [Golden rectangles on HackerEarth](https://www.hackerearth.com/practice/algorithms/searching/linear-search/practice-problems/algorithm/almost-golden-rectangular-1c9d72c0/)

### Method & Approach
A rectangle can have its longer side as either width W or height H. To check the ratio accurately, we normalize the side lengths so the ratio is always greater than or equal to 1.

1. **Read Input:** Read the integer N, representing the total number of rectangles.
2. **Check Side Ratio:** For each rectangle with sides W and H:
   * Find the maximum side maxSide = max(W, H) and the minimum side minSide = min(W, H).
   * Compute the ratio = maxSide / minSide using floating-point arithmetic (`double`) to preserve precision.
   * Check if the condition 1.6 <= ratio <= 1.7 is met.
3. **Count and Print:** Increment a counter whenever a rectangle satisfies the ratio check, then print the final count.

### Time and Space Complexity
* **Time Complexity:** O(N) per test case, because we process each of the N rectangles exactly once. This easily executes well within the 1-second time limit.
* **Auxiliary Space Complexity:** O(1) as we handle each rectangle on the fly using constant space without storing the entire list in memory.

### Solution (Java 8)

```java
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
```

