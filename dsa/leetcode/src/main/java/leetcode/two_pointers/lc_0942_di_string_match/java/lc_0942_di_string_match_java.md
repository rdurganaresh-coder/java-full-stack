<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #942 — DI String Match

### *Sliding Window & Two Pointers · Array, Two Pointers, String, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#942** | 🟢 Easy | Array, Two Pointers, String, Greedy | [`Solution0942_DiStringMatch_Approach1.java`](./Solution0942_DiStringMatch_Approach1.java) · [`Solution0942_DiStringMatch_Approach2.java`](./Solution0942_DiStringMatch_Approach2.java) | [Open Problem](https://leetcode.com/problems/di-string-match/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A permutation `perm` of `n + 1` integers of all the integers in the range `[0, n]` can be represented as a string `s` of length `n` where:

  * `s[i] == 'I'` if `perm[i] < perm[i + 1]`, and
  * `s[i] == 'D'` if `perm[i] > perm[i + 1]`.



Given a string `s`, reconstruct the permutation `perm` and return it. If there are multiple valid permutations perm, return **any of them**.

**Example 1:**
    
    
    **Input:** s = "IDID"
    **Output:** [0,4,1,3,2]
    

**Example 2:**
    
    
    **Input:** s = "III"
    **Output:** [0,1,2,3]
    

**Example 3:**
    
    
    **Input:** s = "DDI"
    **Output:** [3,2,0,1]
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s[i]` is either `'I'` or `'D'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0942_DiStringMatch_Approach1.java`](./Solution0942_DiStringMatch_Approach1.java)

```java
import java.util.*;

public class Solution0942_DiStringMatch_Approach1 {

    public int[] diStringMatch(String S) {
        int N = S.length();
        int lo = 0, hi = N;
        int[] ans = new int[N + 1];
        for (int i = 0; i < N; ++i) {
            if (S.charAt(i) == 'I') ans[i] = lo++;
            else ans[i] = hi--;
        }

        ans[N] = lo;
        return ans;
    }
}
```

### 💡 Approach 2: CPP / JAVA / PYTHON ||🫅Greedy ||🫅Two Pointers ||👍100% beats ||😊easy to understand — [`Solution0942_DiStringMatch_Approach2.java`](./Solution0942_DiStringMatch_Approach2.java)

#### 📝 Explanation

**Intuition**

The string `s` contains only characters 'I' (increase) and 'D' (decrease). We want to construct a permutation of integers from 0 to n such that:
- if `s[i] == 'I'` then `perm[i] < perm[i+1]`
- if `s[i] == 'D'` then `perm[i] > perm[i+1]`

---
**Approach**

We use a two-pointer approach:
- Start with two pointers: `low = 0` and `high = n`.
- Traverse through the string:
  - If the character is `'I'`, assign the current `low` value and increment it.
  - If it's `'D'`, assign the current `high` value and decrement it.
- At the end, one value will remain (both `low` and `high` will be equal), append it to the result.

---
**Complexity**

- Time complexity: $$O(n)$$ where $$n$$ is the length of the input string `s`
- Space complexity: $$O(n+1)$$ for the output array of size `n+1`

---

_Explanation source: [original post](https://leetcode.com/problems/di-string-match/solutions/6842610/)_

```java
import java.util.*;

public class Solution0942_DiStringMatch_Approach2 {
    public int[] diStringMatch(String s) {
        int n = s.length();
        int[] result = new int[n + 1];
        int low = 0, high = n;
        
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == 'I') {
                result[i] = low++;
            } else {
                result[i] = high--;
            }
        }
        result[n] = low; // low == high at the end
        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0942_DiStringMatch_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0942_di_string_match/java/Solution0942_DiStringMatch_Approach1Test.java)
- [`Solution0942_DiStringMatch_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0942_di_string_match/java/Solution0942_DiStringMatch_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
