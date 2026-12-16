<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #664 — Strange Printer

### *Dynamic Programming · String, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#664** | 🔴 Hard | String, Dynamic Programming | [`Solution0664_StrangePrinter_Approach1.java`](./Solution0664_StrangePrinter_Approach1.java) · [`Solution0664_StrangePrinter_Approach2.java`](./Solution0664_StrangePrinter_Approach2.java) | [Open Problem](https://leetcode.com/problems/strange-printer/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a strange printer with the following two special properties:

  * The printer can only print a sequence of **the same character** each time.
  * At each turn, the printer can print new characters starting from and ending at any place and will cover the original existing characters.



Given a string `s`, return _the minimum number of turns the printer needed to print it_.

**Example 1:**
    
    
    **Input:** s = "aaabbb"
    **Output:** 2
    **Explanation:** Print "aaa" first and then print "bbb".
    

**Example 2:**
    
    
    **Input:** s = "aba"
    **Output:** 2
    **Explanation:** Print "aaa" first and then print "b" from the second place of the string, which will cover the existing character 'a'.
    

**Constraints:**

  * `1 <= s.length <= 100`
  * `s` consists of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0664_StrangePrinter_Approach1.java`](./Solution0664_StrangePrinter_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

---
**Intuition**

The problem is about minimizing the number of times a printer needs to print characters from a string, where the printer can print a contiguous block of the same character. The key insight is that if the same character appears multiple times in the string, we can leverage this to reduce the number of print operations.

For example, if we have the string "aaabbb", we can first print \'a\' three times, and then print \'b\' three times, resulting in two print operations instead of printing each character individually.

---

**Approach**

1. **Dynamic Programming**: We will use a 2D array `dp` where `dp[i][j]` represents the minimum number of print operations required to print the substring from index `i` to `j`.

2. **Recursive Function**: The function `Util(i, j)` computes the minimum print operations for the substring `s[i:j]`.
   - If `i > j`, it returns 0 (base case).
   - If `dp[i][j]` is already computed (not -1), it returns the stored value.
   - The first print operation is always counted, and then we check for any repeated characters in the substring to potentially reduce the number of operations.

3. **Character Matching**: For each character in the substring starting from `i`, if it matches the first character (`s[i]`), we can consider splitting the problem into two parts: printing from `i` to `k-1` and from `k+1` to `j`.

4. **Memoization**: Store the results of subproblems in `dp` to avoid redundant calculations.

---
**Time and Space Complexity**

- **Time Complexity**: The time complexity is $$O(n^3)$$, where $$n$$ is the length of the string. This is due to the nested loops:
  - The outer function calls are $$O(n^2)$$ (for each pair of indices).
  - The inner loop iterates through the substring, leading to an overall complexity of $$O(n^3)$$.

----
- **Space Complexity**: The space complexity is $$O(n^2)$$ for the `dp` array that stores the results of subproblems.

---

**Step-by-Step Explanation**

**For Input "aaabbb"**

Let\'s trace the execution of the code with the input "aaabbb":

1. **Initialization**:
   - `n = 6` (length of "aaabbb").
   - `dp` is initialized to a 6x6 matrix filled with -1.

2. **First Call**: `strangePrinter("aaabbb")` calls `Util(0, 5)`.

3. **Util(0, 5)**:
   - `firstLetter = \'a\'`.
   - Initial `answer = 1 + Util(1, 5)` (printing \'a\' once and considering the rest).

4. **Util(1, 5)**:
   - `firstLetter = \'a\'`.
   - Initial `answer = 1 + Util(2, 5)`.

5. **Util(2, 5)**:
   - `firstLetter = \'a\'`.
   - Initial `answer = 1 + Util(3, 5)`.

6. **Util(3, 5)**:
   - `firstLetter = \'b\'`.
   - Initial `answer = 1 + Util(4, 5)`.

7. **Util(4, 5)**:
   - `firstLetter = \'b\'`.
   - Initial `answer = 1 + Util(5, 5)`.

8. **Util(5, 5)**:
   - `firstLetter = \'b\'`.
   - Initial `answer = 1 + Util(6, 5)`.
   - `Util(6, 5)` returns 0 (base case).

9. **Backtrack to Util(4, 5)**:
   - `answer = 1 + 1 = 2`.
   - Check for repeated characters:
     - `k = 5`: `s` matches `firstLetter (\'b\')`.
     - Calculate `betterAnswer = Util(4, 4) + Util(6, 5) = 1 + 0 = 1`.
     - Update `answer = min(2, 1) = 1`.

10. **Backtrack to Util(3, 5)**:
    - `answer = 1 + 1 = 2`.
    - Check for repeated characters:
      - `k = 4`: `s` matches `firstLetter (\'b\')`.
      - Calculate `betterAnswer = Util(3, 3) + Util(5, 5) = 1 + 1 = 2`.
      - Update `answer = min(2, 2) = 2.

11. **Backtrack to Util(2, 5)**:
    - `answer = 1 + 2 = 3`.
    - Check for repeated characters:
      - `k = 3`: `s` matches `firstLetter (\'a\')`.
      - Calculate `betterAnswer = Util(2, 2) + Util(4, 5) = 1 + 1 = 2`.
      - Update `answer = min(3, 2) = 2.

12. **Backtrack to Util(1, 5)**:
    - `answer = 1 + 2 = 3`.
    - Check for repeated characters:
      - `k = 2`: `s` matches `firstLetter (\'a\')`.
      - Calculate `betterAnswer = Util(1, 1) + Util(3, 5) = 1 + 1 = 2`.
      - Update `answer = min(3, 2) = 2.

13. **Backtrack to Util(0, 5)**:
    - `answer = 1 + 2 = 3`.
    - Check for repeated characters:
      - `k = 1`: `s` matches `firstLetter (\'a\')`.
      - Calculate `betterAnswer = Util(0, 0) + Util(2, 5) = 1 + 2 = 3`.
      - Update `answer = min(3, 3) = 3.

14. **Final Result**: The final value of `dp` is 3, which means a minimum of 3 print operations are needed to print "aaabbb".

----

----

----
**Conclusion**

The minimum number of print operations required to print the string "aaabbb" is **3**. This is achieved by printing \'a\' three times and then \'b\' three times. The dynamic programming approach efficiently calculates this by breaking down the problem into smaller subproblems and storing results to avoid redundant calculations.

---

_Explanation source: [original post](https://leetcode.com/problems/strange-printer/solutions/5667184/)_

```java
import java.util.*;

public class Solution0664_StrangePrinter_Approach1 {

    public int strangePrinter(String s) {
        // Preprocess the string to remove consecutive duplicate characters
        s = removeDuplicates(s);
        int n = s.length();
        // Initialize memoization array
        Integer[][] memo = new Integer[n][n];
        // Start the recursive process
        return minimumTurns(0, n - 1, s, memo);
    }

    private int minimumTurns(int start, int end, String s, Integer[][] memo) {
        // Base case: empty string requires 0 turns
        if (start > end) {
            return 0;
        }

        // If result is memoized, return it
        if (memo[start][end] != null) {
            return memo[start][end];
        }

        // Initialize with worst case: print each character separately
        int minTurns = 1 + minimumTurns(start + 1, end, s, memo);

        // Try to optimize by finding matching characters
        for (int k = start + 1; k <= end; k++) {
            if (s.charAt(k) == s.charAt(start)) {
                // If match found, try splitting the problem
                int turnsWithMatch =
                    minimumTurns(start, k - 1, s, memo) +
                    minimumTurns(k + 1, end, s, memo);
                minTurns = Math.min(minTurns, turnsWithMatch);
            }
        }

        // Memoize and return the result
        return memo[start][end] = minTurns;
    }

    private String removeDuplicates(String s) {
        StringBuilder uniqueChars = new StringBuilder();
        int i = 0;
        while (i < s.length()) {
            char currentChar = s.charAt(i);
            uniqueChars.append(currentChar);
            // Skip all consecutive occurrences of the current character
            while (i < s.length() && s.charAt(i) == currentChar) {
                i++;
            }
        }
        return uniqueChars.toString();
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0664_StrangePrinter_Approach2.java`](./Solution0664_StrangePrinter_Approach2.java)

```java
import java.util.*;

public class Solution0664_StrangePrinter_Approach2 {

    public int strangePrinter(String s) {
        // Preprocess the string to remove consecutive duplicate characters
        s = removeDuplicates(s);

        int n = s.length();

        // dp[i][j] represents the minimum number of turns to print s[i] to s[j]
        int[][] minTurns = new int[n][n];

        // Initialize base case
        for (int i = 0; i < n; i++) {
            // It takes 1 turn to print a single character
            minTurns[i][i] = 1;
        }

        // Fill the dp table
        for (int length = 2; length <= n; length++) {
            for (int start = 0; start + length - 1 < n; start++) {
                int end = start + length - 1;

                // Initialize with worst case: print each character separately
                minTurns[start][end] = length;

                // Try all possible splits and find the minimum
                for (int split = 0; split < length - 1; split++) {
                    int totalTurns =
                        minTurns[start][start + split] +
                        minTurns[start + split + 1][end];

                    // If the characters at the split and end match, we can save one turn
                    if (s.charAt(start + split) == s.charAt(end)) {
                        totalTurns--;
                    }

                    minTurns[start][end] = Math.min(
                        minTurns[start][end],
                        totalTurns
                    );
                }
            }
        }

        // Return the minimum turns needed to print the entire string
        return minTurns[0][n - 1];
    }

    private String removeDuplicates(String s) {
        StringBuilder uniqueChars = new StringBuilder();
        int i = 0;
        while (i < s.length()) {
            char currentChar = s.charAt(i);
            uniqueChars.append(currentChar);
            // Skip all consecutive occurrences of the current character
            while (i < s.length() && s.charAt(i) == currentChar) {
                i++;
            }
        }
        return uniqueChars.toString();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0664_StrangePrinter_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0664_strange_printer/java/Solution0664_StrangePrinter_Approach1Test.java)
- [`Solution0664_StrangePrinter_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0664_strange_printer/java/Solution0664_StrangePrinter_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
