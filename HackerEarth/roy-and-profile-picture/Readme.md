# Roy and Profile Picture 🖼️

## Problem Description

Roy wants to change his profile picture on Facebook, which enforces a minimum square dimension of $L \times L$ ($1 \le L \le 10000$). Roy has $N$ photos ($1 \le N \le 1000$), where each photo has dimensions $W \times H$ ($1 \le W, H \le 10000$), representing its width and height respectively.

For each photo, determine the appropriate action based on the following rules:
1. If either the width $W$ or height $H$ is strictly less than $L$, print `UPLOAD ANOTHER`.
2. If both $W$ and $H$ are at least $L$:
   - If the photo is already a square ($W = H$), print `ACCEPTED`.
   - Otherwise ($W \ne H$), print `CROP IT`.

### Important Notes:
- **Platform:** HackerEarth
- **Track:** Basic Programming / Basics of Input/Output
- **Difficulty:** Easy
- **Problem Link:** [Roy and Profile Picture](https://www.hackerearth.com/practice/basic-programming/input-output/basics-of-input-output/practice-problems/algorithm/roy-and-profile-picture)

---

## Method / Approach

This problem is a direct conditional check for each of the $N$ photos independently:

1. **Read the Constraints & Count:**
   - Read the minimum required dimension $L$ and the number of photos $N$.
2. **Evaluate Each Photo's Dimensions:**
   - Loop $N$ times, reading the width $W$ and height $H$ for each photo.
   - **Check Minimum Size First:** Evaluate `if (W < L || H < L)` before checking whether the photo is square. Even if $W = H$, a photo smaller than $L \times L$ must be rejected with `UPLOAD ANOTHER`.
   - **Check Squareness:** If both dimensions meet or exceed $L$, check `else if (W == H)`. If true, print `ACCEPTED`.
   - **Fallback to Cropping:** Otherwise, both dimensions are large enough ($W \ge L$ and $H \ge L$) but unequal, so print `CROP IT`.

### Time and Space Complexity
- **Time Complexity:** $O(N)$ per test run, as each of the $N$ photos is processed in $O(1)$ time. With $N \le 1000$, execution takes well under the 1-second time limit.
- **Auxiliary Space Complexity:** $O(1)$, since dimensions are processed on the fly without storing all $N$ pairs in memory.

---

## Solution

### Java (Java 8)

```java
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
```

