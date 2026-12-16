<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #903 — Valid Permutations for DI Sequence

### *Dynamic Programming · String, Dynamic Programming, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#903** | 🔴 Hard | String, Dynamic Programming, Prefix Sum | [`Solution0903_ValidPermutationsForDiSequence_Approach1.java`](./Solution0903_ValidPermutationsForDiSequence_Approach1.java) · [`Solution0903_ValidPermutationsForDiSequence_Approach2.java`](./Solution0903_ValidPermutationsForDiSequence_Approach2.java) · [`Solution0903_ValidPermutationsForDiSequence_Approach3.java`](./Solution0903_ValidPermutationsForDiSequence_Approach3.java) | [Open Problem](https://leetcode.com/problems/valid-permutations-for-di-sequence/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` of length `n` where `s[i]` is either:

  * `'D'` means decreasing, or
  * `'I'` means increasing.



A permutation `perm` of `n + 1` integers of all the integers in the range `[0, n]` is called a **valid permutation** if for all valid `i`:

  * If `s[i] == 'D'`, then `perm[i] > perm[i + 1]`, and
  * If `s[i] == 'I'`, then `perm[i] < perm[i + 1]`.



Return _the number of**valid permutations** _`perm`. Since the answer may be large, return it **modulo** `10^9 + 7`.

**Example 1:**
    
    
    **Input:** s = "DID"
    **Output:** 5
    **Explanation:** The 5 valid permutations of (0, 1, 2, 3) are:
    (1, 0, 3, 2)
    (2, 0, 3, 1)
    (2, 1, 3, 0)
    (3, 0, 2, 1)
    (3, 1, 2, 0)
    

**Example 2:**
    
    
    **Input:** s = "D"
    **Output:** 1
    

**Constraints:**

  * `n == s.length`
  * `1 <= n <= 200`
  * `s[i]` is either `'I'` or `'D'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Java Solution :) — [`Solution0903_ValidPermutationsForDiSequence_Approach1.java`](./Solution0903_ValidPermutationsForDiSequence_Approach1.java)

```java
import java.util.*;

public class Solution0903_ValidPermutationsForDiSequence_Approach1 {
    public int numPermsDISequence(String s) {
        int mod = 1000000007;
        int n = s.length();
        int[][] dp = new int [n+1][n+1];
        Arrays.fill(dp[0],1);
        for(int i=1;i<=n;i++){
            for(int j=0;j<=i;j++){
                if(s.charAt(i-1)=='D'){
                    for(int k=j;k<i;k++){
                        dp[i][j] += dp[i-1][k];
                        dp[i][j] %= mod;
                    }
                }
                else {
                    for(int k=0;k<j;k++){
                        dp[i][j] += dp[i-1][k];
                        dp[i][j] %= mod;
                    }
                }
            }
        }
        int ans = 0;
        for(int x:dp[n]){
            ans += x;
            ans %= mod;
        }
        return ans;
    }
}
```

### 💡 Approach 2: Java one-semicolon solution — [`Solution0903_ValidPermutationsForDiSequence_Approach2.java`](./Solution0903_ValidPermutationsForDiSequence_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/valid-permutations-for-di-sequence/solutions/7486457/)_

```java
import java.util.*;

public class Solution0903_ValidPermutationsForDiSequence_Approach2 {
    public int numPermsDISequence(String s) {
        return (int) (Arrays.stream(IntStream.range(0, s.length()).boxed().reduce(new int[]{1}, (dp, i) -> IntStream.range(0, dp.length + 1).map(j -> (int) (IntStream.range(s.charAt(i) == 'D' ? j : 0, s.charAt(i) == 'D' ? dp.length : j).mapToLong(k -> dp[k]).sum() % 1000000007)).toArray(), (a, b) -> a)).asLongStream().sum() % 1000000007);
    }
}
```

### 💡 Approach 3: Valid Permutations of DI sequence — [`Solution0903_ValidPermutationsForDiSequence_Approach3.java`](./Solution0903_ValidPermutationsForDiSequence_Approach3.java)

#### 📝 Explanation

**🔍 Problem Summary**

You are given a string `S` composed of the characters `'D'` (Decrease) and `'I'` (Increase), representing a pattern. You must find the number of permutations of the integers `[0, 1, ..., n]` (where `n = S.length()`) that match the pattern.

* `'I'` means the next number is **greater** than the previous.
* `'D'` means the next number is **less** than the previous.

**Example**

For `S = "DID"`, valid permutations of `[0, 1, 2, 3]` that match the pattern are:

* \[2, 1, 3, 0]
* \[3, 1, 2, 0]
* \[2, 0, 3, 1]
* etc.

Your task is to return the **total number of such permutations**, modulo `1_000_000_007`.

---

**💡 Intuition**

We want to construct the number of valid permutations that match the `'D'` and `'I'` pattern. Since the number of possibilities for the next number depends on how we built the previous one, this is a classic case for **Dynamic Programming**.

We build the answer from left to right, processing one character of `S` at a time and computing how many valid partial permutations exist at that point.

---

**🧠 Dynamic Programming Approach**

We define:

* `dp[j]`: number of ways to build a valid permutation of length `i+1` ending in the `j-th` smallest available number.

At every step, we use prefix/suffix sums to transition `dp` based on whether the next character is `'I'` or `'D'`.

**Step-by-Step Breakdown**

Let:

* `n = S.length()` → Total number of `'I'` and `'D'` instructions
* So we need permutations of length `n + 1`

**Initialization**

We start with `n+1` numbers, and initially, all permutations of 1 element are valid. So we initialize the dp array with `1`s.

---

**Loop Through the Pattern**

We process each character in `S`. At each iteration, we compute the new dp values (`dp2`) for sequences of length `i + 2`.

**Case 1: `S.charAt(i) == 'I'`**

We want the next number to be **greater**, so we can only pick from the **left** side up to the current index.

We compute **prefix sums** because increasing order means we can place any of the smaller numbers before position `j`.

**Case 2: `S.charAt(i) == 'D'`**

We want the next number to be **smaller**, so we can only pick from the **right** side after the current index.

We compute **suffix sums** because decreasing order allows us to place any of the higher numbers before position `j`.

---

**Update DP Array**

After handling current `I` or `D`, we update `dp` to be `dp2` (the newly computed values).

---

**Return Result**

After finishing the loop, `dp[0]` contains the total number of valid permutations of length `n + 1`.

---

**📊 Complexity**

**Time Complexity**

**O(n²)**

* Outer loop runs `n` times (once per character in `S`)
* Inner loop (prefix/suffix sums) runs up to `n` times in each iteration

**Space Complexity**

**O(n)**

* We use two arrays `dp` and `dp2`, each of size up to `n+1`

---

**✅ Full Code with Comments**

---

**💬 Example Dry Run**

Let’s dry-run with `S = "DID"`:

* n = 3 → We want permutations of `[0, 1, 2, 3]`
* We initialize `dp = [1, 1, 1, 1]`
* For `i = 0`, S\[0] = 'D': we apply suffix sum → get new `dp = [3, 2, 1]`
* For `i = 1`, S\[1] = 'I': prefix sum → `dp = [3, 5]`
* For `i = 2`, S\[2] = 'D': suffix sum → `dp = [5]`

Result: `dp[0] = 5` → 5 valid permutations

_Explanation source: [original post](https://leetcode.com/problems/valid-permutations-for-di-sequence/solutions/7005867/)_

```java
import java.util.*;

public class Solution0903_ValidPermutationsForDiSequence_Approach3 {
    private static final int mod = 1_000_000_007;

    public int numPermsDISequence(String S) {
        int n = S.length();
        int[] dp = new int[n + 1]; // dp[j]: number of valid permutations ending with j
        int[] dp2 = new int[n];    // temporary array for new dp values

        Arrays.fill(dp, 1); // base case: all 1-element sequences are valid

        // Loop through each character in the string
        for (int i = 0; i < n; i++) {
            if (S.charAt(i) == 'I') {
                // Increasing case: use prefix sum
                for (int j = 0, cur = 0; j < n - i; j++) {
                    cur = (cur + dp[j]) % mod;
                    dp2[j] = cur;
                }
            } else {
                // Decreasing case: use suffix sum
                for (int j = n - i - 1, cur = 0; j >= 0; j--) {
                    cur = (cur + dp[j + 1]) % mod;
                    dp2[j] = cur;
                }
            }
            dp = Arrays.copyOf(dp2, n); // update dp with new values
        }

        return dp[0]; // total number of valid permutations
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0903_ValidPermutationsForDiSequence_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0903_valid_permutations_for_di_sequence/java/Solution0903_ValidPermutationsForDiSequence_Approach1Test.java)
- [`Solution0903_ValidPermutationsForDiSequence_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0903_valid_permutations_for_di_sequence/java/Solution0903_ValidPermutationsForDiSequence_Approach2Test.java)
- [`Solution0903_ValidPermutationsForDiSequence_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_0903_valid_permutations_for_di_sequence/java/Solution0903_ValidPermutationsForDiSequence_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
