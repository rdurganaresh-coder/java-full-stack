<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1915 — Number of Wonderful Substrings

### *Bit Manipulation & Math · Hash Table, String, Bit Manipulation, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1915** | 🟡 Medium | Hash Table, String, Bit Manipulation, Prefix Sum | [`Solution1915_NumberOfWonderfulSubstrings.java`](./Solution1915_NumberOfWonderfulSubstrings.java) | [Open Problem](https://leetcode.com/problems/number-of-wonderful-substrings/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A **wonderful** string is a string where **at most one** letter appears an **odd** number of times.

  * For example, `"ccjjc"` and `"abab"` are wonderful, but `"ab"` is not.



Given a string `word` that consists of the first ten lowercase English letters (`'a'` through `'j'`), return _the**number of wonderful non-empty substrings** in _`word` _. If the same substring appears multiple times in_`word` _, then count**each occurrence** separately._

A **substring** is a contiguous sequence of characters in a string.

**Example 1:**
    
    
    **Input:** word = "aba"
    **Output:** 4
    **Explanation:** The four wonderful substrings are underlined below:
    - "_**a**_ ba" -> "a"
    - "a _**b**_ a" -> "b"
    - "ab _**a**_ " -> "a"
    - "_**aba**_ " -> "aba"
    

**Example 2:**
    
    
    **Input:** word = "aabb"
    **Output:** 9
    **Explanation:** The nine wonderful substrings are underlined below:
    - "**_a_** abb" -> "a"
    - "_**aa**_ bb" -> "aa"
    - "_**aab**_ b" -> "aab"
    - "_**aabb**_ " -> "aabb"
    - "a _**a**_ bb" -> "a"
    - "a _**abb**_ " -> "abb"
    - "aa _**b**_ b" -> "b"
    - "aa _**bb**_ " -> "bb"
    - "aab _**b**_ " -> "b"
    

**Example 3:**
    
    
    **Input:** word = "he"
    **Output:** 2
    **Explanation:** The two wonderful substrings are underlined below:
    - "**_h_** e" -> "h"
    - "h** _e_** " -> "e"
    

**Constraints:**

  * `1 <= word.length <= 10^5`
  * `word` consists of lowercase English letters from `'a'` to `'j'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1915_NumberOfWonderfulSubstrings.java`](./Solution1915_NumberOfWonderfulSubstrings.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

The idea is similar to:
- [1371. Find the Longest Substring Containing Vowels in Even Counts](https://leetcode.com/problems/find-the-longest-substring-containing-vowels-in-even-counts/discuss/534135/C%2B%2BJava-with-picture).
- [1542. Find Longest Awesome Substring](https://leetcode.com/problems/find-longest-awesome-substring/discuss/779893/C%2B%2BJavaPython3-with-picture-(similar-to-1371))

We can track whether we have an odd (1) or even (0) number of characters using a bit mask. Every time we see a character - we just flip the corresponding bit. Unlike related problems listed above, where we track the minimum position for each bitmask, here we count how many times we arrived at that bitmask (`cnt[mask]`).

In the example above, we have four wonderful substrings: `abab`, `cc`, `ababcc` and `bccb`.

>For simplicity, we only show substrings with all even characters. We will look into counting substrings with one odd character below.

Say we arrive at bitmask `0000000001` at index `i`. That means that the count of all characters in `word[0..i]` is even except for `a`. What if we have seen this bitmask before at index `j`? Same, count for character `a` is odd in `word[0..j]`. Now, it tells us that the count for all characters in `word[j + 1, i]` is even... We have found a wonderful substring!

Final stretch - our substring can have up to one "odd" character. So we mutate our bitmask - one character at a time, and add the count for the mutated bitmask. The substring between the original and mutated mask will have a single "odd" character. In other words, XOR of these two masks will have one bit set.

> This is the same technique as we used in [1542. Find Longest Awesome Substring](https://leetcode.com/problems/find-longest-awesome-substring/discuss/779893/C%2B%2BJavaPython3-with-picture-(similar-to-1371)).

For example, for bitmask `0000000100` (or 4, which correspond to the first `c` in the example above), we will try:
1. `0000000101`
2. `0000000110`
3. `0000000000` -> this matches `ababc` substring in the example above.
4. `0000001100`
\t- and so on...

**C++**
Note that we run the count one more time for the original mask - the shift `1 << 11` is offset by `1023 &` operation.

**Java**

**Python 3**

_Explanation source: [original post](https://leetcode.com/problems/number-of-wonderful-substrings/solutions/1299525/)_

```java
import java.util.*;

public class Solution1915_NumberOfWonderfulSubstrings {
    public long wonderfulSubstrings(String word) {
        int N = word.length();

        // Create the frequency map
        // Key = bitmask, Value = frequency of bitmask key
        Map<Integer, Integer> freq = new HashMap<>();

        // The empty prefix can be the smaller prefix, which is handled like this
        freq.put(0, 1);

        int mask = 0;
        long res = 0L;
        for (int i = 0; i < N; i++) {
            char c = word.charAt(i);
            int bit = c - 'a';

            // Flip the parity of the c-th bit in the running prefix mask
            mask ^= (1 << bit);
            
            // Count smaller prefixes that create substrings with no odd occurring letters
            res += freq.getOrDefault(mask, 0);

            // Increment value associated with mask by 1
            freq.put(mask, freq.getOrDefault(mask, 0) + 1);

            // Loop through every possible letter that can appear an odd number of times in a substring
            for (int odd_c=0; odd_c < 10; odd_c++) {
                res += freq.getOrDefault(mask ^ (1 << odd_c),0);
            }
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1915_NumberOfWonderfulSubstringsTest.java`](../../../../../../test/java/leetcode/math_bits/lc_1915_number_of_wonderful_substrings/java/Solution1915_NumberOfWonderfulSubstringsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
