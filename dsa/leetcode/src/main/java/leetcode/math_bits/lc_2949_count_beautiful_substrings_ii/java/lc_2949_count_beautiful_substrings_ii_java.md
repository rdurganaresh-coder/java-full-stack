<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2949 — Count Beautiful Substrings II

### *Bit Manipulation & Math · Hash Table, Math, String, Number Theory, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2949** | 🔴 Hard | Hash Table, Math, String, Number Theory, Prefix Sum | [`Solution2949_CountBeautifulSubstringsIi.java`](./Solution2949_CountBeautifulSubstringsIi.java) | [Open Problem](https://leetcode.com/problems/count-beautiful-substrings-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` and a positive integer `k`.

Let `vowels` and `consonants` be the number of vowels and consonants in a string.

A string is **beautiful** if:

  * `vowels == consonants`.
  * `(vowels * consonants) % k == 0`, in other terms the multiplication of `vowels` and `consonants` is divisible by `k`.



Return _the number of**non-empty beautiful substrings** in the given string_ `s`.

A **substring** is a contiguous sequence of characters in a string.

**Vowel letters** in English are `'a'`, `'e'`, `'i'`, `'o'`, and `'u'`.

**Consonant letters** in English are every letter except vowels.

**Example 1:**
    
    
    **Input:** s = "baeyh", k = 2
    **Output:** 2
    **Explanation:** There are 2 beautiful substrings in the given string.
    - Substring "b _aeyh_ ", vowels = 2 (["a",e"]), consonants = 2 (["y","h"]).
    You can see that string "aeyh" is beautiful as vowels == consonants and vowels * consonants % k == 0.
    - Substring "_baey_ h", vowels = 2 (["a",e"]), consonants = 2 (["b","y"]).
    You can see that string "baey" is beautiful as vowels == consonants and vowels * consonants % k == 0.
    It can be shown that there are only 2 beautiful substrings in the given string.
    

**Example 2:**
    
    
    **Input:** s = "abba", k = 1
    **Output:** 3
    **Explanation:** There are 3 beautiful substrings in the given string.
    - Substring "_ab_ ba", vowels = 1 (["a"]), consonants = 1 (["b"]).
    - Substring "ab _ba_ ", vowels = 1 (["a"]), consonants = 1 (["b"]).
    - Substring "_abba_ ", vowels = 2 (["a","a"]), consonants = 2 (["b","b"]).
    It can be shown that there are only 3 beautiful substrings in the given string.
    

**Example 3:**
    
    
    **Input:** s = "bcdf", k = 1
    **Output:** 0
    **Explanation:** There are no beautiful substrings in the given string.
    

**Constraints:**

  * `1 <= s.length <= 5 * 10^4`
  * `1 <= k <= 1000`
  * `s` consists of only English lowercase letters.

---

## ☕ Java Solutions

### 💡 Approach 1: O(n) Solution | 23ms Beats 100% with proof | One Pass — [`Solution2949_CountBeautifulSubstringsIi.java`](./Solution2949_CountBeautifulSubstringsIi.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
For a given subarray of length $x$, if $vowels = consonants$, and $(x / 2) * (x / 2)$ is a multiple of $k$, it is a beautiful subarray.

It can be proven that there is always some minimum number $a$ such that all subarrays of length $1a, 2a, 3a, 4a...$ will be divisible by $k$, and no other subarray lengths are valid. I wont prove that here, because other solutions have very detailed explanations about it, and I figured it out myself through pure trial and error.

I used a method to find $a$ in $O(1)$, as it will only perform a total of 11 iterations max to find $a$.
I'll give a brief description of how it works:

Lets say $k = 600$. If we manually find all lengths that multiply to be divisible by $k$, we find that the lengths are $60, 120, 180, 240, 360...$, meaning the value of $a$ must be 60. How can we find that?

Well, we need to look at the prime factors of $k$, and the prime factors of $a^2$:
$k = 600$
$a^2 = 3600$
The prime factors of 600 are $2^3 * 3^1 * 5^2$
The prime factors of 3600 are $2^4 * 3^2 * 5^2$

We can always find $a^2$ by finding all prime factors of $k$ and incrementing any odd exponents by 1. I won't go into the proof of this, but the implementation is fairly straightforwards.

We will then track the difference between vowels and consonants, and use a hashmap to store the frequency of each pair of $\{vowel Diff, index \% a\}$, because all subarrays with lengths being multiples of $a$ and have valid lengths.
**Approach**

<!-- Describe your approach to solving the problem. -->
- Calculate the smallest valid length of subarray, $a$
- Traverse through the string, and track the frequency of all pairs of $\{vowel Diff, index \% a\}$ (use bit manipulation to store each pair as a single unique integer to save time)
- Add the previous frequency of the current pair to the final answer at each step
**Complexity**

- Time complexity: $O(n)$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $O(n)$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/count-beautiful-substrings-ii/solutions/7251562/)_

```java
import java.util.*;

public class Solution2949_CountBeautifulSubstringsIi {
    private static final int[] primes = {2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31}, vowels = {1, -1, -1, -1, 1, -1, -1, -1, 1, -1, -1, -1, -1, -1, 1, -1, -1, -1, -1, -1, 1, -1, -1, -1, -1, -1};
    public long beautifulSubstrings(String s, int k) {
        int n = s.length(), step = 2 * calcStep(k), bal = 0, len = (int)(Math.log(step) / Math.log(2)) + 1;
        if(step > n) return 0;

        HashMap<Integer, Integer> freq = new HashMap<>(1 << (len + 3));
        freq.put(step - 1, 1);
        long ans = 0;
        for(int i = 0; i < n; i++) {
            bal += vowels[s.charAt(i) - 'a'];
            ans += freq.merge((bal << len) | (i % step), 1, Integer::sum) - 1;
        }
        return ans;
    }
    private static int calcStep(int k) {
        int step = 1;
        for(int i = 0; i < 11 && primes[i] <= k; i++) {
            int count = 0;
            while(k % primes[i] == 0) {
                k /= primes[i];
                step *= primes[i];
                count++;
            }
            if(count % 2 == 1) step *= primes[i];
        }
        step = k * (int)Math.sqrt(step);
        return step;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2949_CountBeautifulSubstringsIiTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2949_count_beautiful_substrings_ii/java/Solution2949_CountBeautifulSubstringsIiTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
