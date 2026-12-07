# Prize Money 💰

## Problem Description

You are given an array $D$ of $N$ currency coins ($1 \le N \le 100$), where each denomination satisfies $1 \le D[i] \le 10^6$ and the bank has an infinite supply of each denomination. Let $M = \max(D)$ be the largest currency denomination available.

Your goal is to find the **smallest integer strictly greater than $M$** that **cannot** be formed using any combination of the given coins. If every integer greater than $M$ can be formed, output `"Fake Offer!"`.

### Important Notes:
- **Platform:** HackerEarth
- **Track:** Algorithms / Dynamic Programming / Introduction to Dynamic Programming 1
- **Difficulty:** Medium
- **Problem Link:** [Prize Money](https://www.hackerearth.com/practice/algorithms/dynamic-programming/introduction-to-dynamic-programming-1/practice-problems/algorithm/prize-money-dceb125c)

---

## Method / Approach

This is an **Unbounded Coin Change (Reachability)** problem with a crucial mathematical observation that prevents infinite searching:

1. **Key Upper Bound Optimization (Crucial Insight):**
   - Let $M = \max(D)$ be the maximum denomination.
   - Any amount $x > M$ can be formed if and only if $x - d$ can be formed for at least one denomination $d \in D$.
   - Because every denomination $d \le M$, whether a value $x$ is reachable depends only on the **previous $M$ values** ($[x - M, x - 1]$).
   - Therefore, if **all $M$ consecutive integers** from $M + 1$ to $2M$ are reachable, every single integer after $2M$ is guaranteed to be reachable by simply adding multiples of $M$ (or other coins) to that block of $M$ consecutive reachable numbers.
   - Thus, we only need to check up to $2 \times \max(D)$ (at most $2 \times 10^6$).

2. **Initialize Dynamic Programming State:**
   - Read $N$ and the coins $D[0 \dots N-1]$.
   - Find `maxVal` ($M = \max(D)$).
   - Edge case: If $1$ is present in $D$, every positive integer can be formed using $1$s, so immediately print `"Fake Offer!"`.
   - Create a `boolean[] dp` array of size `2 * maxVal + 1`, where `dp[i]` is `true` if amount `i` can be formed, and set `dp[0] = true`.

3. **Run Unbounded Coin Change DP:**
   - Loop `i` from `1` to `2 * maxVal`:
     - For each denomination `coin` in `D`:
       - If `i >= coin` and `dp[i - coin]` is `true`, mark `dp[i] = true` and `break`.
     - If `i > maxVal` and `!dp[i]`:
       - Since we iterate `i` in increasing order, the very first `i > maxVal` with `dp[i] == false` is our answer. Print `i` and terminate.

4. **Handle No Solution:**
   - If the loop finishes without finding any unreachable number in $(M, 2M]$, print `"Fake Offer!"`.

### Time and Space Complexity
- **Time Complexity:** $O(N \times M)$, where $N \le 100$ is the number of coins and $M \le 10^6$ is the maximum denomination value. In the worst case, this performs at most $100 \times 2 \cdot 10^6 = 2 \times 10^8$ simple boolean operations (usually terminating much earlier), which passes easily within the 2-second time limit.
- **Auxiliary Space Complexity:** $O(M)$ (specifically $2 \times 10^6$ bytes $\approx 2\text{ MB}$) for the boolean DP array.

---

## Solution

### Java (Java 8)

```java

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numberOfCoins = sc.nextInt();
        int[] coins = new int[numberOfCoins];
        int largestCoin = 0;
        int smallestCoin = Integer.MAX_VALUE;

        for (int i = 0; i < numberOfCoins; i++) {
            coins[i] = sc.nextInt();

            largestCoin = Math.max(largestCoin, coins[i]);
            smallestCoin = Math.min(smallestCoin, coins[i]);
        }
        if (smallestCoin == 1) {
            System.out.println("Fake Offer!");
            return;
        }

        boolean[] possibleAmounts = new boolean[largestCoin + smallestCoin + 1];
        possibleAmounts[0] = true;

        for (int amount = 1; amount < possibleAmounts.length; amount++) {
            for (int coin : coins) {
                if (amount >= coin && possibleAmounts[amount - coin]) {
                    possibleAmounts[amount] = true;
                    break;
                }
            }
        }

        for (int amount = largestCoin + 1; amount < possibleAmounts.length; amount++) {
            if (!possibleAmounts[amount]) {
                System.out.println(amount);
                return;
            }
        }
        System.out.println("Fake Offer!");
    }
}
```

