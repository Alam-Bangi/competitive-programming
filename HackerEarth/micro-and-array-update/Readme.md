# Micro and Array Update ⏱️

## Problem Description

Micro purchased an array $A$ having $N$ integer values ($1 \le N \le 10^5$, $1 \le A_i \le 10^6$). After playing with it for a while, he decided to update the values of its elements across $T$ independent test cases ($1 \le T \le 5$). In one second, he can increase the value of **every** array element by $1$. Micro wants every element in the array to become greater than or equal to a target integer $K$ ($1 \le K \le 10^6$).

For each test case, determine the minimum number of seconds required for all elements in the array to reach at least $K$:
1. Every second, all elements $A_i$ simultaneously become $A_i + 1$.
2. The process stops as soon as $A_i \ge K$ holds true for all $1 \le i \le N$.
3. If all elements are already greater than or equal to $K$ initially, the time required is `0`.

### Important Notes:
- **Platform:** HackerEarth
- **Track:** Data Structures / Arrays / 1-D
- **Difficulty:** Easy
- **Problem Link:** [Micro and Array Update](https://www.hackerearth.com/practice/data-structures/arrays/1-d/practice-problems/algorithm/micro-and-array-update)

---

## Method / Approach

Since every element increases by $1$ at the exact same rate each second, the element that takes the longest to reach $K$ is simply the smallest element in the array:

1. **Read the Test Cases & Inputs:**
   - Read the number of test cases $T$.
   - For each test case, read the array size $N$ and the target threshold $K$.
2. **Find the Minimum Element:**
   - Scan through the $N$ integers of the array to find the minimum value, $\min(A)$.
3. **Calculate the Minimum Time:**
   - **Check Threshold:** If $\min(A) \ge K$, every element already satisfies the condition, so the answer is `0`.
   - **Compute Difference:** Otherwise, the smallest element needs $K - \min(A)$ increments of $1$ to reach $K$. Since all other elements are $\ge \min(A)$, they will also be $\ge K$ after $K - \min(A)$ seconds.

### Time and Space Complexity
- **Time Complexity:** $O(N)$ per test case ($O(T \cdot N)$ overall), as finding the minimum element requires a single linear pass over the array. With $T \le 5$ and $N \le 10^5$, execution easily finishes within the 1-second time limit.
- **Auxiliary Space Complexity:** $O(1)$, since the minimum element can be tracked on the fly without storing the entire array in memory.

---

## Solution

### Java (Java 8)

```java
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
```
