<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #3006 — Find Beautiful Indices in the Given Array I

### *Binary Search · Two Pointers, String, Binary Search, Rolling Hash, String Matching, Hash Function, Z Algorithm, Knuth–Morris–Pratt Algorithm, Boyer–Moore String-Search Algorithm*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3006** | 🟡 Medium | Two Pointers, String, Binary Search, Rolling Hash, String Matching, Hash Function, Z Algorithm, Knuth–Morris–Pratt Algorithm, Boyer–Moore String-Search Algorithm | [`Solution3006_FindBeautifulIndicesInTheGivenArrayI.java`](./Solution3006_FindBeautifulIndicesInTheGivenArrayI.java) | [Open Problem](https://leetcode.com/problems/find-beautiful-indices-in-the-given-array-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** string `s`, a string `a`, a string `b`, and an integer `k`.

An index `i` is **beautiful** if:

  * `0 <= i <= s.length - a.length`
  * `s[i..(i + a.length - 1)] == a`
  * There exists an index `j` such that: 
    * `0 <= j <= s.length - b.length`
    * `s[j..(j + b.length - 1)] == b`
    * `|j - i| <= k`



Return _the array that contains beautiful indices in**sorted order from smallest to largest**_.

**Example 1:**
    
    
    **Input:** s = "isawsquirrelnearmysquirrelhouseohmy", a = "my", b = "squirrel", k = 15
    **Output:** [16,33]
    **Explanation:** There are 2 beautiful indices: [16,33].
    - The index 16 is beautiful as s[16..17] == "my" and there exists an index 4 with s[4..11] == "squirrel" and |16 - 4| <= 15.
    - The index 33 is beautiful as s[33..34] == "my" and there exists an index 18 with s[18..25] == "squirrel" and |33 - 18| <= 15.
    Thus we return [16,33] as the result.
    

**Example 2:**
    
    
    **Input:** s = "abcd", a = "a", b = "a", k = 4
    **Output:** [0]
    **Explanation:** There is 1 beautiful index: [0].
    - The index 0 is beautiful as s[0..0] == "a" and there exists an index 0 with s[0..0] == "a" and |0 - 0| <= 4.
    Thus we return [0] as the result.
    

**Constraints:**

  * `1 <= k <= s.length <= 10^5`
  * `1 <= a.length, b.length <= 10`
  * `s`, `a`, and `b` contain only lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Easy | Two Pointers + Smart Skipping | O(n) | Beats 100% — [`Solution3006_FindBeautifulIndicesInTheGivenArrayI.java`](./Solution3006_FindBeautifulIndicesInTheGivenArrayI.java)

#### 📝 Explanation

**Intuition**

Instead of collecting all occurrences of a and b, we can process them on the fly using two pointers i and j, representing the current occurrences of a and b.

Key idea:

- If |i - j| <= k, then i is a beautiful index
- If i is too far left (i < j - k), then all earlier i are also invalid → skip forward
- If j is too far left (j < i - k), do the same for j

This allows us to skip entire invalid regions instead of checking every position.

**Complexity**

- Time complexity: O(s.length * (a.length + b.length))
- Space complexity: O(1)

_Explanation source: [original post](https://leetcode.com/problems/find-beautiful-indices-in-the-given-array-i/solutions/7663664/)_

```java
import java.util.*;

public class Solution3006_FindBeautifulIndicesInTheGivenArrayI {
    public List<Integer> beautifulIndices(String s, String a, String b, int k) {
        List<Integer> res = new ArrayList<>();
        int i = s.indexOf(a);
        int j = s.indexOf(b);
        while (i != -1 && j != -1) {
            if (Math.abs(i - j) <= k) {
                res.add(i);
                i = s.indexOf(a, i + 1);
            } else if (i > j) {
                j = s.indexOf(b, i - k);
            } else {
                i = s.indexOf(a, j - k);
            }
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3006_FindBeautifulIndicesInTheGivenArrayITest.java`](../../../../../../test/java/leetcode/binary_search/lc_3006_find_beautiful_indices_in_the_given_array_i/java/Solution3006_FindBeautifulIndicesInTheGivenArrayITest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
