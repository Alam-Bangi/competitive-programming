# Counting Frog Paths 🐸

## Problem Description

A frog is initially placed at the origin $(0, 0)$ of the 2D coordinate plane. In each second, the frog can perform one of three moves:
- Move up one unit: $(x, y) \to (x, y + 1)$
- Move right one unit: $(x, y) \to (x + 1, y)$
- Stay still: $(x, y) \to (x, y)$

After $T$ seconds, a villager reports that the frog lies on or inside a square of side length $s$ whose four corners are $(X, Y)$, $(X + s, Y)$, $(X, Y + s)$, and $(X + s, Y + s)$.

Given four integers $X, Y, s,$ and $T$ ($0 \le X, Y \le 100$, $1 \le s \le 100$, $0 \le T \le 400$), calculate how many points with integer coordinates on or inside this square could be the frog's position after **exactly** $T$ seconds.

### Important Notes:
- **Platform:** HackerEarth
- **Track:** Algorithms / Searching / Linear Search
- **Difficulty:** Easy
- **Problem Link:** [Counting Frog Paths](https://www.hackerearth.com/practice/algorithms/searching/linear-search/practice-problems/algorithm/counting-frog-paths-1abd84d5)

---

## Method / Approach

Since the frog starts at $(0, 0)$ and can move at most $1$ unit in either the positive $x$-direction or positive $y$-direction per second (or stay still), any integer coordinate $(i, j)$ in the first quadrant ($i \ge 0, j \ge 0$) is reachable in $i + j$ seconds. Because the frog can spend any remaining seconds staying still, the frog can be at point $(i, j)$ after **exactly** $T$ seconds if and only if:

$$i + j \le T$$

To find all valid integer points on or inside the given square:

1. **Read the Input:**
   - Read the four space-separated integers $X$, $Y$, $s$, and $T$.

2. **Iterate Over All Integer Coordinates in the Square:**
   - Initialize `count = 0`.
   - Loop `i` from $X$ to $X + s$ (inclusive).
   - Loop `j` from $Y$ to $Y + s$ (inclusive).
   - For each coordinate $(i, j)$, check if `i + j <= T`. If true, increment `count`.

3. **Print the Result:**
   - Output the final `count`.

### Time and Space Complexity
- **Time Complexity:** $O(s^2)$, where $s \le 100$ is the side length of the square. Since $(s + 1)^2 \le 101^2 = 10,201$ iterations, this executes almost instantaneously. *(Note: This can also be solved in $O(1)$ using inclusion-exclusion, though $O(s^2)$ is the intended linear search approach.)*
- **Auxiliary Space Complexity:** $O(1)$, as only a few integer variables are used.

---

## Solution

### Java (Java 8)

```java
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
````
