# City Travel

## Problem Description
You are traveling from City A to City B, which are $S$ kilometers apart. On a normal day, you can travel at most $X$ kilometers. However, there are $N$ exception days: on day $T_i$, you can travel at most $Y_i$ kilometers instead of $X$.

All $T_i$ values are distinct and may not be given in sorted order. Find the minimum number of days needed to reach the destination.

## Important Notes
* **Platform:** HackerEarth
* **Track:** Basic Programming → Basics of Implementation
* **Difficulty:** Easy
* **Constraints:** $1 \le S, X \le 10^9$, $0 \le N \le 10^3$, $1 \le T_i, Y_i \le 10^9$
* **Problem Link:** [City Travel](https://www.hackerearth.com/community/problem/algorithm/city-travel-59bad87f)

## Method Approach
Because $S$ can be up to $10^9$, simulating day by day can time out. Instead, process chunks of normal days between exception days in chronological order:

1. **Read and Sort Exceptions:** Read $S$, $X$, and $N$, followed by $N$ pairs $(T_i, Y_i)$. Sort the exceptions by day $T_i$ ascending. Use `long` for distance calculations to prevent integer overflow.
2. **Process Normal Days Before Each Exception:** Keep `prevDay = 0` and `rem = S`. For an exception at day $t$ with limit $y$:
   * The number of normal days strictly between `prevDay` and $t$ is `gap = t - prevDay - 1`.
   * Maximum distance possible on these normal days is `gap * X`. If `rem <= gap * X`, you finish on day `prevDay + ceil(rem / X)`.
   * Otherwise, subtract `gap * X` from `rem` and advance `prevDay = t - 1`.
3. **Process the Exception Day:** Now you are on day $t$ with limit $y$.
   * If `rem <= y`, you finish on day $t$.
   * Otherwise, subtract $y$ from `rem` and set `prevDay = t`.
4. **Finish Remaining Distance:** If distance still remains after all exceptions, add `ceil(rem / X)` days to `prevDay`.

## Time and Space Complexity
* **Time Complexity:** $\mathcal{O}(N \log N)$ due to sorting the $N$ exception days ($N \le 10^3$), which runs well within the 1-second time limit.
* **Auxiliary Space Complexity:** $\mathcal{O}(N)$ to store the $N$ exception pairs.

## Solution (Java 8)

```java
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
```

