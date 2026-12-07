# String 🔤

## Problem Description

You are given a string $S$ of size $N$ ($1 \le N \le 100,000$), consisting only of lowercase English characters (`'a'`–`'z'`). You must select a single lowercase English alphabet $c$ and delete **all occurrences** of $c$ from the string $S$. You are allowed to perform this operation **exactly once**.

Compute and print the **minimum possible length** of the resultant string after removing all occurrences of your chosen character.

### Important Notes:
- **Platform:** HackerEarth
- **Track:** Algorithms / String Algorithms / String Searching
- **Difficulty:** Easy
- **Problem Link:** [String](https://www.hackerearth.com/practice/algorithms/string-algorithm/stringsearching/practice-problems/algorithm/string-4-d1093b86/)

---

## Method / Approach

Let $N$ be the total length of the string $S$. If we select a lowercase English character $c$ whose frequency in $S$ is $\text{freq}[c]$, deleting all occurrences of $c$ reduces the string length by $\text{freq}[c]$. Thus, the resultant length becomes:

$$\text{Resultant Length} = N - \text{freq}[c]$$

To **minimize** the resultant length, we need to **maximize** the number of characters removed ($\text{freq}[c]$):

1. **Read Input & Count Character Frequencies:**
   - Read the integer $N$ and the string $S$ of length $N$.
   - Create an integer frequency array `freq` of size $26$ (one slot for each lowercase letter `'a'` through `'z'`).
   - Iterate through every character `ch` in $S$ and increment `freq[ch - 'a']`.

2. **Find the Maximum Frequency:**
   - Initialize `maxFreq = 0`.
   - Loop through all $26$ entries in `freq` and update `maxFreq = Math.max(maxFreq, freq[i])`.

3. **Compute and Print the Result:**
   - Subtract `maxFreq` from $N$ and print `N - maxFreq`.

### Time and Space Complexity
- **Time Complexity:** $O(N + 26) = O(N)$, where $N \le 10^5$ is the length of the string. A single linear pass counts all character frequencies, running well within the 1-second time limit.
- **Auxiliary Space Complexity:** $O(1)$ (specifically $26$ integers for the alphabet frequency array), excluding input storage.

---

## Solution

### Java (Java 8)

```java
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

```

