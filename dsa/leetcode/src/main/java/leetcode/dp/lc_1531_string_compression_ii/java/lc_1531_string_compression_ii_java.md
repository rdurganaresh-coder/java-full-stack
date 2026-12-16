<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1531 — String Compression II

### *Dynamic Programming · String, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1531** | 🔴 Hard | String, Dynamic Programming | [`Solution1531_StringCompressionIi.java`](./Solution1531_StringCompressionIi.java) | [Open Problem](https://leetcode.com/problems/string-compression-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

[Run-length encoding](http://en.wikipedia.org/wiki/Run-length_encoding) is a string compression method that works by replacing consecutive identical characters (repeated 2 or more times) with the concatenation of the character and the number marking the count of the characters (length of the run). For example, to compress the string `"aabccc"` we replace `"aa"` by `"a2"` and replace `"ccc"` by `"c3"`. Thus the compressed string becomes `"a2bc3"`.

Notice that in this problem, we are not adding `'1'` after single characters.

Given a string `s` and an integer `k`. You need to delete **at most** `k` characters from `s` such that the run-length encoded version of `s` has minimum length.

Find the _minimum length of the run-length encoded version of_`s` _after deleting at most_`k` _characters_.

**Example 1:**
    
    
    **Input:** s = "aaabcccd", k = 2
    **Output:** 4
    **Explanation:** Compressing s without deleting anything will give us "a3bc3d" of length 6. Deleting any of the characters 'a' or 'c' would at most decrease the length of the compressed string to 5, for instance delete 2 'a' then we will have s = "abcccd" which compressed is abc3d. Therefore, the optimal way is to delete 'b' and 'd', then the compressed version of s will be "a3c3" of length 4.

**Example 2:**
    
    
    **Input:** s = "aabbaa", k = 2
    **Output:** 2
    **Explanation:** If we delete both 'b' characters, the resulting compressed string would be "a4" of length 2.
    

**Example 3:**
    
    
    **Input:** s = "aaaaaaaaaaa", k = 0
    **Output:** 3
    **Explanation:** Since k is zero, we cannot delete anything. The compressed string is "a11" of length 3.
    

**Constraints:**

  * `1 <= s.length <= 100`
  * `0 <= k <= s.length`
  * `s` contains only lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution1531_StringCompressionIi.java`](./Solution1531_StringCompressionIi.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**PLEASE UPVOTE IF IT HELPED**

---

---

**Approaches**

(Also explained in the code)

1. **Initialization:**

    - `n` is the length of the string s.
    - `dp` is a 2D vector representing the minimum length for substrings with at most \'k\' deletions.
    - `dp[0][0]` is initialized to 0 representing the base case of having no characters and deletions.
1. **Dynamic Programming:**

    - The nested loops iterate through the string `s` and the maximum number of deletions allowed (`k`).
    - For each character `s[i]`, it calculates the count of the same characters in the range `[i, l]` and the number of deletions.
    - The `dp` array is updated based on the conditions considering the characters and deletions.
1. **Return:**

    - Finally, the function returns `dp[n][k]`, representing the minimum length for `s` with at most `k` deletions.

**Complexity**

- Time complexity:
   $$O(n^2 * k)$$

- Space complexity:
   $$O(n*k)$$

**PLEASE UPVOTE IF IT HELPED**

---
---

---

_Explanation source: [original post](https://leetcode.com/problems/string-compression-ii/solutions/4468632/)_

```java
import java.util.*;

public class Solution1531_StringCompressionIi {
    Map<String, Integer> cache;
   
    public int getLengthOfOptimalCompression(String s, int k) {
        cache = new HashMap<>();
        return count(0, k, '\0', 0, s);
    }
    private int count(int i, int k, char prev, int prev_count, String s){
        String curr_state = i + "," + k + "," + prev + "," + prev_count;

        if(cache.containsKey(curr_state))
            return cache.get(curr_state);
        if(k < 0)
            return Integer.MAX_VALUE;
        if(i == s.length())
            return 0;

        int res = -1;    
        if(s.charAt(i) == prev){
            int incr = (prev_count == 1 || prev_count == 9 || prev_count == 99)? 1: 0;
            res = incr + count(i + 1, k, prev, prev_count + 1, s);
        }
        else{
            res = Math.min(count(i + 1, k - 1, prev, prev_count, s), 
                            1 + count(i + 1, k, s.charAt(i), 1, s));
        }
        cache.put(curr_state, res);
        return res;             
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1531_StringCompressionIiTest.java`](../../../../../../test/java/leetcode/dp/lc_1531_string_compression_ii/java/Solution1531_StringCompressionIiTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
