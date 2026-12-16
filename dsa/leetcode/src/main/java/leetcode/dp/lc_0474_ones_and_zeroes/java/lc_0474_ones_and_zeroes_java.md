<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #474 — Ones and Zeroes

### *Dynamic Programming · Array, String, Dynamic Programming, Knapsack Problem, 0-1 Knapsack*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#474** | 🟡 Medium | Array, String, Dynamic Programming, Knapsack Problem, 0-1 Knapsack | [`Solution0474_OnesAndZeroes_Approach1.java`](./Solution0474_OnesAndZeroes_Approach1.java) · [`Solution0474_OnesAndZeroes_Approach2.java`](./Solution0474_OnesAndZeroes_Approach2.java) · [`Solution0474_OnesAndZeroes_Approach3.java`](./Solution0474_OnesAndZeroes_Approach3.java) | [Open Problem](https://leetcode.com/problems/ones-and-zeroes/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of binary strings `strs` and two integers `m` and `n`.

Return _the size of the largest subset of`strs` such that there are **at most** _`m` __`0` _'s and_`n` __`1` _'s in the subset_.

A set `x` is a **subset** of a set `y` if all elements of `x` are also elements of `y`.

**Example 1:**
    
    
    **Input:** strs = ["10","0001","111001","1","0"], m = 5, n = 3
    **Output:** 4
    **Explanation:** The largest subset with at most 5 0's and 3 1's is {"10", "0001", "1", "0"}, so the answer is 4.
    Other valid but smaller subsets include {"0001", "1"} and {"10", "1", "0"}.
    {"111001"} is an invalid subset because it contains 4 1's, greater than the maximum of 3.
    

**Example 2:**
    
    
    **Input:** strs = ["10","0","1"], m = 1, n = 1
    **Output:** 2
    **Explanation:** The largest subset is {"0", "1"}, so the answer is 2.
    

**Constraints:**

  * `1 <= strs.length <= 600`
  * `1 <= strs[i].length <= 100`
  * `strs[i]` consists only of digits `'0'` and `'1'`.
  * `1 <= m, n <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: ⚡️Solution of the Day || 🎯99.67% Beats || ✅0/1 Knapsack ||💤All in One Solution — [`Solution0474_OnesAndZeroes_Approach1.java`](./Solution0474_OnesAndZeroes_Approach1.java)

#### 📝 Explanation

**Intuition**

This problem is a 0/1 Knapsack variant:

1. Each string s is like an item.

1. It has a cost:

    - zeros = s.count('0')

    - ones = s.count('1')

1. It has a value = 1 (since choosing this string increases the count of strings by 1).

1. You have a two-dimensional capacity constraint:

    - Total zeros ≤ m

    - Total ones ≤ n

1. The goal is to maximize the number of strings you can include.

So, we need to find the largest subset of strs such that the total zeros ≤ m and total ones ≤ n.

**Approach**

There are two versions:

1. # Python Version (Dictionary-based DP)

- It uses a dictionary `(dp)` where keys are `(zeros_used, ones_used)` pairs.

- `dp[(z, o)]` = maximum number of strings that can be formed using exactly z zeros and o ones.

**Algorithm steps**

1. Initialize `dp = {(0, 0): 0}` (0 strings with 0 zeros and 0 ones).

1. For each string:

    - Count `zeros` and `ones`.

    - For every state `(z, o)` already in `dp`, try adding this string (if within limits).

    - Update `new_dp[(z + zeros, o + ones)] = max(existing, dp[(z, o)] + 1)`.

1. After processing all strings, the answer is `max(dp.values())`.

This approach explores all valid combinations of (`zeros, ones) up to (m, n)`.

2. ## JavaScript Version (2D DP array)

This is a more traditional **2D bottom-up DP approach**.

1. `dp[j][k] `= max number of strings that can be formed with j zeros and k ones.

1. For each string:

    - Count its `zeros` and `ones`.

    - Iterate **backward** through `j = M → zeros` and `k = N → ones` (to avoid overwriting results from the same iteration).

    - Update:

    - Finally, `dp[M][N]` contains the answer.

Backward iteration ensures that each string is used at most once **(0/1 knapsack rule)**.

**Complexity**

- Time complexity:
O(L×m×n)

- Space complexity:
O(m×n)

_Explanation source: [original post](https://leetcode.com/problems/ones-and-zeroes/solutions/7340411/)_

```java
import java.util.*;

public class Solution0474_OnesAndZeroes_Approach1 {
    public int findMaxForm(String[] S, int M, int N) {
        int[][] dp = new int[M+1][N+1];
        for (String str : S) {
            int zeros = 0, ones = 0;
            for (char c : str.toCharArray())
                if (c == '0') zeros++;
                else ones++;
            for (int i = M; i >= zeros; i--)
                for (int j = N; j >= ones; j--)
                    dp[i][j] = Math.max(dp[i][j], dp[i-zeros][j-ones] + 1);
        }
        return dp[M][N];
    }
}
```

### 💡 Approach 2: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART — [`Solution0474_OnesAndZeroes_Approach2.java`](./Solution0474_OnesAndZeroes_Approach2.java)

#### 📝 Explanation

`Code submissinon: Dart lang`

---

**Intuition**

We want to form the largest subset of binary strings such that the total number of zeros and ones in the subset does not exceed given limits `m` and `n`.
This is a **0/1 Knapsack problem**, where each string is an item with:

* “weight” = (number of zeros, number of ones)
* “value” = 1 (because selecting a string counts as one subset element)

We aim to maximize the number of selected strings without exceeding `m` zeros and `n` ones.

---

**Approach**

1. Use **Dynamic Programming (DP)**.
   Create a 2D array `dp[i][j]` that stores the maximum subset size using **at most `i` zeros** and **`j` ones**.
2. For each string:

   * Count zeros and ones.
   * Iterate `i` from `m` down to `zeros` and `j` from `n` down to `ones` in reverse (to prevent reuse of the same string multiple times).
   * Update:
     [
     dp[i][j] = \max(dp[i][j], dp[i - zeros][j - ones] + 1)
     ]
3. Finally, return `dp[m][n]`, which gives the maximum subset size achievable.

---

**Complexity**

* **Time Complexity:** (O(L + M \times N \times K))
  Where:

  * (L) = total characters across all strings (for counting zeros/ones)
  * (M) = `m`, number of zeros allowed
  * (N) = `n`, number of ones allowed
  * (K) = number of strings
    Simplified → (O(K \times M \times N))
* **Space Complexity:** (O(M \times N))

---
Top-down (recursion)

-------
------
Bottom - up

---

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/ones-and-zeroes/solutions/7340846/)_

```java
import java.util.*;

public class Solution0474_OnesAndZeroes_Approach2 {

    public int findMaxForm(String[] strs, int m, int n) {
        Map<String, Integer> dp = new HashMap<>();
        return helper(strs, 0, m, n, dp);
    }

    private int helper(String[] strs, int i, int zerosLeft, int onesLeft, Map<String, Integer> dp) {
        if (i >= strs.length) return 0;

        String key = i + "," + zerosLeft + "," + onesLeft;
        if (dp.containsKey(key)) return dp.get(key);

        String word = strs[i];
        int oneCount = countOnes(word);
        int zeroCount = countZeros(word);

        int picked = 0;
        if (oneCount <= onesLeft && zeroCount <= zerosLeft) {
            picked = 1 + helper(strs, i + 1, zerosLeft - zeroCount, onesLeft - oneCount, dp);
        }

        int notPicked = helper(strs, i + 1, zerosLeft, onesLeft, dp);
        int result = Math.max(picked, notPicked);
        dp.put(key, result);
        return result;
    }

    private int countOnes(String s) {
        int count = 0;
        for (char c : s.toCharArray()) {
            if (c == '1') count++;
        }
        return count;
    }

    private int countZeros(String s) {
        int count = 0;
        for (char c : s.toCharArray()) {
            if (c == '0') count++;
        }
        return count;
    }
```

### 💡 Approach 3: 💤 You don't understand? You'll understand NOW! 💤 — [`Solution0474_OnesAndZeroes_Approach3.java`](./Solution0474_OnesAndZeroes_Approach3.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.

---

**<span style="color:#1E90FF">THE ESSENCE OF THE PROBLEM</span>**

We're given an array of binary strings and two budgets - one for zeros (`m`) and one for ones (`n`). We need to find the largest subset of strings where the total zeros across all strings doesn't exceed `m` and the total ones doesn't exceed `n`.

**Key Insight:** This is essentially a "double knapsack" problem where each string has two different "weights" (zeros and ones) and we want to maximize the count of items we can take without exceeding either budget.

---

You build up a table that tracks the maximum number of strings you can take for every possible combination of zeros and ones you have left. For each string, you decide whether to take it or not, and update the table accordingly.

> We maintain a 2D array `dp[i][j]` that represents the maximum number of strings we can take when we have `i` zeros and `j` ones available. We process each string and for each possible budget combination, we decide: take this string (if we have enough zeros and ones) or skip it.

The tricky part is updating the table in reverse order — from high budgets to low budgets. This ensures we don't use the same string multiple times in our calculations.
> If we updated from low to high, we might accidentally use the same string multiple times because we'd be using updated values that already include the current string.

---

**EXAMPLES OF WORK**

**💠 **Example 1**

**Analysis:**
- `"10"`: 1 zero, 1 one
- `"0001"`: 3 zeros, 1 one
- `"111001"`: 3 zeros, 4 ones (too many ones - can't take if we want others)
- `"1"`: 0 zeros, 1 one
- `"0"`: 1 zero, 0 ones

**Optimal subset:** `{"10", "0001", "1", "0"}` → Total: 5 zeros, 3 ones
- **Answer:** 4

**💠 **Example 2**

**Analysis:**
- `"10"`: 1 zero, 1 one (uses both budgets completely)
- `"0"`: 1 zero, 0 ones
- `"1"`: 0 zeros, 1 one

**Optimal subset:** `{"0", "1"}` → Total: 1 zero, 1 one
- **Answer:** 2

---

**LINE-BY-LINE EXPLANATION OF THE CODE**

**<span style="color:#1E90FF">STEP 1: INITIALIZING THE DP TABLE</span>**

**What this does:**
- Creates a 2D array with dimensions `(m+1) × (n+1)`
- `dp[i][j]` will store the maximum number of strings we can take when we have `i` zeros and `j` ones available
- Initially, all values are `0` - we haven't taken any strings yet

**Why `m+1` and `n+1`:**
- We need to include the case where we have exactly `m` zeros and `n` ones (our full budget)
- Also need to handle cases with fewer zeros/ones
- Indices from `0` to `m` for zeros, `0` to `n` for ones

---

**<span style="color:#1E90FF">STEP 2: PROCESSING EACH STRING</span>**

**What this does:**
- Loops through each string in the input array
- For each string, counts how many `0` characters and how many `1` characters it contains
- These counts represent the "cost" of taking this string in terms of our budgets

**Example:** For string `"0001"`:
- `zeros = 3` (three '0' characters)
- `ones = 1` (one '1' character)

**Why we do this:** We need to know exactly how much of each budget a string will consume before we decide whether to take it or not.

---

**<span style="color:#1E90FF">STEP 3: UPDATING THE DP TABLE IN REVERSE</span>**

**This is the core of the solution. Let's break it down:**

**Why reverse order (`i--`, `j--`):**
- If we went forward (`i++`, `j++`), we might use the same string multiple times
- Going backward ensures we're always using "previous state" values that don't include the current string
- This is the standard technique for 0/1 knapsack problems

**The update logic:**
- `dp[i][j]` - current maximum without taking this string
- `dp[i - zeros][j - ones] + 1` - maximum if we DO take this string:
  - `i - zeros` - zeros remaining after taking this string
  - `j - ones` - ones remaining after taking this string
  - `+ 1` - we're adding one more string to our count

**Example:** Suppose `dp[3][2] = 1` and we're processing a string with `zeros=1, ones=1`:
- We check `dp[3-1][2-1] = dp[2][1]` (let's say this equals 1)
- Then `dp[2][1] + 1 = 2`
- We set `dp[3][2] = max(1, 2) = 2`

**What this means:** "If we have 3 zeros and 2 ones available, we can either keep our current maximum of 1 string, OR we can take this new string (using 1 zero and 1 one) and combine it with whatever we could do with the remaining 2 zeros and 1 one."

---

---

**🌐 Building a self-contained ecosystem from scratch, and also creating new algorithms/ideas.**

**Currently laying the **foundation**

- Writing the social **network core** in **C/Assembly**
  - my own **transcendent bridge at L2-L7 levels**
  - my own **onion router**, **firewall**, **cam_table (virtual)**, **lsm-tree** and etc.
- Writing secure **memset**, **malloc/calloc**, **msgid_cache**.

**...and much more**

**The channel will feature**

- Deep **breakdowns** of topics from **books/articles** etc.
- **Details** of **security/cryptography** implementation
- **Algorithm** explanations (**CLRS** in practice)
- **IEEE/RFC** and standards breakdowns
- Regular progress reports

**🔗 [Telegram (RUS)](https://t.me/dima853_code) | 🔗 [Telegram (ENG)](https://t.me/dima853_eng)**

*Currently also working on my own algorithms: data integrity verification, complex-unpredictable PRG, etc.*

_Explanation source: [original post](https://leetcode.com/problems/ones-and-zeroes/solutions/7341603/)_

```java
import java.util.*;

public class Solution0474_OnesAndZeroes_Approach3 {
    public int findMaxForm(String[] strs, int m, int n) {
        int[][] dp = new int[m + 1][n + 1];
        
        for (String str : strs) {
            int zeros = 0, ones = 0;
            for (char c : str.toCharArray()) {
                if (c == '0') zeros++;
                else ones++;
            }
            
            for (int i = m; i >= zeros; i--) {
                for (int j = n; j >= ones; j--) {
                    dp[i][j] = Math.max(dp[i][j], dp[i - zeros][j - ones] + 1);
                }
            }
        }
        
        return dp[m][n];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0474_OnesAndZeroes_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0474_ones_and_zeroes/java/Solution0474_OnesAndZeroes_Approach1Test.java)
- [`Solution0474_OnesAndZeroes_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0474_ones_and_zeroes/java/Solution0474_OnesAndZeroes_Approach2Test.java)
- [`Solution0474_OnesAndZeroes_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_0474_ones_and_zeroes/java/Solution0474_OnesAndZeroes_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
