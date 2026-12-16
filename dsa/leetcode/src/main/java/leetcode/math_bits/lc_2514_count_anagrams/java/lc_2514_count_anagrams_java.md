<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2514 — Count Anagrams

### *Bit Manipulation & Math · Hash Table, Math, String, Combinatorics, Counting, Fermat's Little Theorem*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2514** | 🔴 Hard | Hash Table, Math, String, Combinatorics, Counting, Fermat's Little Theorem | [`Solution2514_CountAnagrams_Approach1.java`](./Solution2514_CountAnagrams_Approach1.java) · [`Solution2514_CountAnagrams_Approach2.java`](./Solution2514_CountAnagrams_Approach2.java) | [Open Problem](https://leetcode.com/problems/count-anagrams/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` containing one or more words. Every consecutive pair of words is separated by a single space `' '`.

A string `t` is an **anagram** of string `s` if the `i^th` word of `t` is a **permutation** of the `i^th` word of `s`.

  * For example, `"acb dfe"` is an anagram of `"abc def"`, but `"def cab"` and `"adc bef"` are not.



Return _the number of**distinct anagrams** of _`s`. Since the answer may be very large, return it **modulo** `10^9 + 7`.

**Example 1:**
    
    
    **Input:** s = "too hot"
    **Output:** 18
    **Explanation:** Some of the anagrams of the given string are "too hot", "oot hot", "oto toh", "too toh", and "too oht".
    

**Example 2:**
    
    
    **Input:** s = "aa"
    **Output:** 1
    **Explanation:** There is only one anagram possible for the given string.

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists of lowercase English letters and spaces `' '`.
  * There is single space between consecutive words.

---

## ☕ Java Solutions

### 💡 Approach 1: Best Solution for Arrays, DP, String 🚀 in C++, Python and Java || 100% working — [`Solution2514_CountAnagrams_Approach1.java`](./Solution2514_CountAnagrams_Approach1.java)

#### 📝 Explanation

**💡 Intuition**

For each word, count the permutations by dividing the factorial of its length by the factorials of the frequencies of its characters. Use modular arithmetic to handle large numbers. 🚀

**🔮 Approach**

1. Put all numbers in a HashSet (removes duplicates automatically)
2. Loop from 1 to n
3. If number isn't in set, it's missing! ✨

**⏳ Complexity**

- Time: $$O(n)$$ for creating set and checking numbers
- Space: $$O(n)$$ for storing set

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/count-anagrams/solutions/6258712/)_

```java
import java.util.*;

Code
public class Solution2514_CountAnagrams_Approach1 {
    public int countAnagrams(String s) {
        long MOD = 1_000_000_007;
        String[] words = s.split(" ");
        int maxLen = 0;
        for (String word : words) {
            maxLen = Math.max(maxLen, word.length());
        }
        
        long[] fact = new long[maxLen + 1];
        fact[0] = 1;
        for (int i = 1; i <= maxLen; i++) {
            fact[i] = fact[i - 1] * i % MOD;
        }
        
        long ans = 1;
        for (String word : words) {
            long count = fact[word.length()];
            int[] freq = new int[26];
            for (char c : word.toCharArray()) {
                freq[c - 'a']++;
            }
            for (int f : freq) {
                if (f > 1) count = count * modInverse(fact[f], MOD) % MOD;
            }
            ans = ans * count % MOD;
        }
        return (int) ans;
    }
    
    private long modInverse(long x, long mod) {
        long res = 1, pow = mod - 2;
        while (pow > 0) {
            if ((pow & 1) == 1) res = res * x % mod;
            x = x * x % mod;
            pow >>= 1;
        }
        return res;
    }
}
```

### 💡 Approach 2: 🚀Most Optimal O(N+K) Maths Solution || Cpp | Java | Python Code | With crystal-clear explanation ✨✨ — [`Solution2514_CountAnagrams_Approach2.java`](./Solution2514_CountAnagrams_Approach2.java)

#### 📝 Explanation

**Intuition -> 🔍 Problem Statement (Simplified)**

You are given a sentence made up of space-separated words.
For each word, you can rearrange its letters however you want.
Your task is to count how many distinct full-sentence anagrams can be formed by reordering each word independently.

Return the result modulo 10⁹ + 7.

**💡 Key Intuition**

The number of anagrams of a word with repeated characters is given by the multinomial coefficient:

For a word with n letters and character frequencies f₁, f₂, ..., fₖ:

`Total Anagrams = n! / (f₁! × f₂! × ... × fₖ!)`

This handles duplicate letters (e.g., "too" → 3! / 2! = 3).

For a sentence like "too hot":

- Anagrams of "too" = 3
- Anagrams of "hot" = 6
- Total sentence anagrams = 3 * 6 = 18

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

**🚀 Step-by-Step Approach**

**✅ Step 1: Split the sentence into words**
- Use a stringstream to break the input string into individual words.
<!-- Describe your approach to solving the problem. -->

✅ Step 2: Precompute factorials and inverse factorials
- Since factorials grow fast and we must divide under a modulus, we precompute:

This makes factorial-based computations fast and accurate modulo 1e9+7.

**✅ Step 3: For each word, compute number of anagrams**
For word w:
- Count the frequency of each character.

Compute:

- Multiply the result with the total count.

**
✅ Step 4: Multiply all per-word results**
- Since each word is independent, multiply their anagram counts together:

**Complexity**

- Time complexity: O(N + K) — N = total string length, K = max word length
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(K) — For precomputed factorials up to K
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/count-anagrams/solutions/6922919/)_

```java
import java.util.*;

public class Solution2514_CountAnagrams_Approach2 {
    static final int MOD = 1_000_000_007;
    static final int MAX = 100_005;  // Adjust based on constraints
    static long[] fact = new long[MAX];
    static long[] invFact = new long[MAX];

    // Static block to precompute factorials and inverse factorials
    static {
        fact[0] = invFact[0] = 1;
        for (int i = 1; i < MAX; i++) {
            fact[i] = (fact[i - 1] * i) % MOD;
        }

        invFact[MAX - 1] = modInverse(fact[MAX - 1], MOD);
        for (int i = MAX - 2; i >= 1; i--) {
            invFact[i] = (invFact[i + 1] * (i + 1)) % MOD;
        }
    }

    public int countAnagrams(String s) {
        String[] words = s.split(" ");
        long result = 1;

        for (String word : words) {
            int[] freq = new int[26];
            for (char c : word.toCharArray()) {
                freq[c - 'a']++;
            }

            long total = fact[word.length()];
            for (int count : freq) {
                if (count > 1) {
                    total = (total * invFact[count]) % MOD;
                }
            }
            result = (result * total) % MOD;
        }

        return (int) result;
    }

    // Modular inverse using Fermat's little theorem
    private static long modInverse(long a, int mod) {
        return power(a, mod - 2, mod);
    }

    // Fast exponentiation
    private static long power(long base, long exp, int mod) {
        long res = 1;
        base %= mod;
        while (exp > 0) {
            if ((exp & 1) == 1)
                res = (res * base) % mod;
            base = (base * base) % mod;
            exp >>= 1;
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2514_CountAnagrams_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2514_count_anagrams/java/Solution2514_CountAnagrams_Approach1Test.java)
- [`Solution2514_CountAnagrams_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2514_count_anagrams/java/Solution2514_CountAnagrams_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
