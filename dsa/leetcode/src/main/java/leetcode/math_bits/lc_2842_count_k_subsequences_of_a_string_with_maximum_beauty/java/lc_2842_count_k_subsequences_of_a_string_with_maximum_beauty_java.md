<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2842 — Count K-Subsequences of a String With Maximum Beauty

### *Bit Manipulation & Math · Hash Table, Math, String, Greedy, Sorting, Combinatorics, Fermat's Little Theorem*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2842** | 🔴 Hard | Hash Table, Math, String, Greedy, Sorting, Combinatorics, Fermat's Little Theorem | [`Solution2842_CountKSubsequencesOfAStringWithMaximumBeauty_Approach1.java`](./Solution2842_CountKSubsequencesOfAStringWithMaximumBeauty_Approach1.java) · [`Solution2842_CountKSubsequencesOfAStringWithMaximumBeauty_Approach2.java`](./Solution2842_CountKSubsequencesOfAStringWithMaximumBeauty_Approach2.java) | [Open Problem](https://leetcode.com/problems/count-k-subsequences-of-a-string-with-maximum-beauty/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` and an integer `k`.

A **k-subsequence** is a **subsequence** of `s`, having length `k`, and all its characters are **unique** , **i.e**., every character occurs once.

Let `f(c)` denote the number of times the character `c` occurs in `s`.

The **beauty** of a **k-subsequence** is the **sum** of `f(c)` for every character `c` in the k-subsequence.

For example, consider `s = "abbbdd"` and `k = 2`:

  * `f('a') = 1`, `f('b') = 3`, `f('d') = 2`
  * Some k-subsequences of `s` are: 
    * `"_**ab**_ bbdd"` -> `"ab"` having a beauty of `f('a') + f('b') = 4`
    * `"_**a**_ bbb** _d_** d"` -> `"ad"` having a beauty of `f('a') + f('d') = 3`
    * `"a** _b_** bb _**d**_ d"` -> `"bd"` having a beauty of `f('b') + f('d') = 5`



Return _an integer denoting the number of k-subsequences_ _whose**beauty** is the **maximum** among all **k-subsequences**_. Since the answer may be too large, return it modulo `10^9 + 7`.

A subsequence of a string is a new string formed from the original string by deleting some (possibly none) of the characters without disturbing the relative positions of the remaining characters.

**Notes**

  * `f(c)` is the number of times a character `c` occurs in `s`, not a k-subsequence.
  * Two k-subsequences are considered different if one is formed by an index that is not present in the other. So, two k-subsequences may form the same string.



**Example 1:**
    
    
    **Input:** s = "bcca", k = 2
    **Output:** 4
    **Explanation:** From s we have f('a') = 1, f('b') = 1, and f('c') = 2.
    The k-subsequences of s are: 
    **_bc_** ca having a beauty of f('b') + f('c') = 3 
    **_b_** c _**c**_ a having a beauty of f('b') + f('c') = 3 
    **_b_** cc** _a_** having a beauty of f('b') + f('a') = 2 
    b** _c_** c _**a**_**** having a beauty of f('c') + f('a') = 3
    bc** _ca_** having a beauty of f('c') + f('a') = 3 
    There are 4 k-subsequences that have the maximum beauty, 3. 
    Hence, the answer is 4. 
    

**Example 2:**
    
    
    **Input:** s = "abbcd", k = 4
    **Output:** 2
    **Explanation:** From s we have f('a') = 1, f('b') = 2, f('c') = 1, and f('d') = 1. 
    The k-subsequences of s are: 
    _**ab**_ b** _cd_** having a beauty of f('a') + f('b') + f('c') + f('d') = 5
    _**a**_ b _**bcd**_ having a beauty of f('a') + f('b') + f('c') + f('d') = 5 
    There are 2 k-subsequences that have the maximum beauty, 5. 
    Hence, the answer is 2. 
    

**Constraints:**

  * `1 <= s.length <= 2 * 10^5`
  * `1 <= k <= s.length`
  * `s` consists only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Maximum Beauty k-Subsequences | Frequency & Combinations — [`Solution2842_CountKSubsequencesOfAStringWithMaximumBeauty_Approach1.java`](./Solution2842_CountKSubsequencesOfAStringWithMaximumBeauty_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
First, count the frequency of every character in the string. To get the maximum beauty, we should select the k characters having the highest frequencies.

For each selected character with frequency f, there are f choices for selecting its index. If multiple characters have the same frequency as the kth largest frequency, we use combinations to choose the required number of characters from them.
**Approach**

<!-- Describe your approach to solving the problem. -->
- Count the frequency of each character.
- Store all non-zero frequencies and sort them in descending order.
- If the number of unique characters is less than k, return 0.
- Find the kth largest frequency kthFreq.
- Select all characters whose frequency is greater than kthFreq.
- From the characters whose frequency equals kthFreq, choose the remaining required characters using combinations.
- Multiply the frequencies of all selected characters to count the possible index choices.
- Return the result modulo 10^9 + 7.
**Complexity**

- Time complexity:O(n + 26 log 26) = O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(26) = O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/count-k-subsequences-of-a-string-with-maximum-beauty/solutions/8506593/)_

```java
import java.util.*;

public class Solution2842_CountKSubsequencesOfAStringWithMaximumBeauty_Approach1 {
    static final long MOD = 1_000_000_007L;

    public int countKSubsequencesWithMaxBeauty(String s, int k) {

        // Step 1: Count frequency of each character
        int[] freq = new int[26];

        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        // Step 2: Store non-zero frequencies
        List<Integer> list = new ArrayList<>();

        for (int f : freq) {
            if (f > 0) {
                list.add(f);
            }
        }

        // Not enough unique characters
        if (list.size() < k) {
            return 0;
        }

        // Step 3: Sort frequencies in descending order
        list.sort(Collections.reverseOrder());

        // Step 4: Find the frequency at the kth position
        int kthFreq = list.get(k - 1);

        long answer = 1;
        int selectedBefore = 0;
        int totalBoundary = 0;

        // Count how many characters have frequency > kthFreq
        // and how many have frequency == kthFreq
        for (int f : list) {
            if (f > kthFreq) {
                selectedBefore++;
            }

            if (f == kthFreq) {
                totalBoundary++;
            }
        }

        // We need this many characters from the boundary group
        int need = k - selectedBefore;

        // Step 5: Contribution of characters with frequency > kthFreq
        for (int i = 0; i < selectedBefore; i++) {
            answer = (answer * list.get(i)) % MOD;
        }

        // Step 6: Choose 'need' characters from boundary group
        answer = (answer * combination(totalBoundary, need)) % MOD;

        // Each selected boundary character can choose any occurrence
        answer = (answer * modPow(kthFreq, need)) % MOD;

        return (int) answer;
    }

    // nCr % MOD
    private long combination(int n, int r) {
        if (r == 0 || r == n) {
            return 1;
        }

        long numerator = 1;
        long denominator = 1;

        for (int i = 0; i < r; i++) {
            numerator = (numerator * (n - i)) % MOD;
            denominator = (denominator * (i + 1)) % MOD;
        }

        return (numerator * modPow(denominator, MOD - 2)) % MOD;
    }

    // Fast exponentiation
    private long modPow(long a, long b) {
        long result = 1;

        while (b > 0) {
            if ((b & 1) == 1) {
                result = (result * a) % MOD;
            }

            a = (a * a) % MOD;
            b >>= 1;
        }

        return result;
    }
}
```

### 💡 Approach 2: Runtime 5 ms Beats 100.00% — [`Solution2842_CountKSubsequencesOfAStringWithMaximumBeauty_Approach2.java`](./Solution2842_CountKSubsequencesOfAStringWithMaximumBeauty_Approach2.java)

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

_Explanation source: [original post](https://leetcode.com/problems/count-k-subsequences-of-a-string-with-maximum-beauty/solutions/7741717/)_

```java
import java.util.*;

public class Solution2842_CountKSubsequencesOfAStringWithMaximumBeauty_Approach2 {
    static final int MOD = 1_000_000_007;

    public int countKSubsequencesWithMaxBeauty(String s, int k) {
        int[] freq = new int[26];
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        // collect non-zero frequencies
        List<Integer> list = new ArrayList<>();
        for (int f : freq) {
            if (f > 0) list.add(f);
        }

        if (list.size() < k) return 0;

        // sort descending
        Collections.sort(list, Collections.reverseOrder());

        long result = 1;

        // multiply top k frequencies
        for (int i = 0; i < k; i++) {
            result = (result * list.get(i)) % MOD;
        }

        int threshold = list.get(k - 1);

        int greater = 0, equal = 0;

        for (int f : list) {
            if (f > threshold) greater++;
            else if (f == threshold) equal++;
        }

        int need = k - greater;

        result = (result * nCr(equal, need)) % MOD;

        return (int) result;
    }

    long nCr(int n, int r) {
        long num = 1, den = 1;

        for (int i = 0; i < r; i++) {
            num = num * (n - i) % MOD;
            den = den * (i + 1) % MOD;
        }

        return num * modInverse(den) % MOD;
    }

    long modInverse(long x) {
        return pow(x, MOD - 2);
    }

    long pow(long a, long b) {
        long res = 1;
        while (b > 0) {
            if ((b & 1) == 1) res = res * a % MOD;
            a = a * a % MOD;
            b >>= 1;
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2842_CountKSubsequencesOfAStringWithMaximumBeauty_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2842_count_k_subsequences_of_a_string_with_maximum_beauty/java/Solution2842_CountKSubsequencesOfAStringWithMaximumBeauty_Approach1Test.java)
- [`Solution2842_CountKSubsequencesOfAStringWithMaximumBeauty_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2842_count_k_subsequences_of_a_string_with_maximum_beauty/java/Solution2842_CountKSubsequencesOfAStringWithMaximumBeauty_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
