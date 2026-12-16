<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1781 — Sum of Beauty of All Substrings

### *Strings · Hash Table, String, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1781** | 🟡 Medium | Hash Table, String, Counting | [`Solution1781_SumOfBeautyOfAllSubstrings.java`](./Solution1781_SumOfBeautyOfAllSubstrings.java) | [Open Problem](https://leetcode.com/problems/sum-of-beauty-of-all-substrings/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

The **beauty** of a string is the difference in frequencies between the most frequent and least frequent characters.

  * For example, the beauty of `"abaacc"` is `3 - 1 = 2`.



Given a string `s`, return _the sum of**beauty** of all of its substrings._

**Example 1:**
    
    
    **Input:** s = "aabcb"
    **Output:** 5
    **Explanation:** The substrings with non-zero beauty are ["aab","aabc","aabcb","abcb","bcb"], each with beauty equal to 1.

**Example 2:**
    
    
    **Input:** s = "aabcbaa"
    **Output:** 17
    

**Constraints:**

  * `1 <= s.length <=^ 500`
  * `s` consists of only lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Simple O(N^2) Solution with O(1) Space — [`Solution1781_SumOfBeautyOfAllSubstrings.java`](./Solution1781_SumOfBeautyOfAllSubstrings.java)

#### 📝 Explanation

**💡 Intuition**

The problem asks for the "sum of beauty of **all** of its substrings." The phrase "all substrings" is a strong hint that we'll need a nested loop structure to generate every possible substring.

* An outer loop `i` can track the **start** of the substring.
* An inner loop `j` can track the **end** of the substring.

For each substring `s[i...j]` that we generate, we just need to:

1. Keep track of character frequencies.
2. Find the `max` and `min` frequency *among the characters present*.
3. Add `(max_frequency - min_frequency)` to our total sum.

**🪜 Approach**

1. Initialize `totalBeauty = 0`.
2. Start an outer loop with `i` from `0` to `n-1` (this will be the **starting** character of our substrings).
3. Inside this loop, initialize a frequency counter. Since the problem guarantees lowercase English letters, a simple **array of 26 integers** (`freq[26]`) is perfect for this.
4. Start an inner loop with `j` from `i` to `n-1` (this will be the **ending** character).
5. In this inner loop, increment the count for the current character `s[j]` in our `freq` array.
6. Now, we must find the *highest* frequency and *lowest non-zero* frequency for the *current* substring `s[i...j]`.
7. Create two variables, `maxFreq = INT_MIN` and `minFreq = INT_MAX`.
8. Loop from `k = 0` to `25` (representing 'a' to 'z').
9. If `freq[k] > 0` (this check is important, as we only care about characters that actually exist in the substring):
   * Update `maxFreq = max(maxFreq, freq[k])`
   * Update `minFreq = min(minFreq, freq[k])`
10. Add the beauty for this substring, `(maxFreq - minFreq)`, to our `totalBeauty`.
11. After both loops complete, return `totalBeauty`.

**📊 Complexity**

* **Time complexity:** $O(N^2 \cdot 26)$

  We have two nested loops ($O(N^2)$). Inside the inner loop, we iterate 26 times to find the min/max frequency. Since 26 is a constant, this simplifies to **$O(N^2)$**.

* **Space complexity:** $O(26)$

  We only ever use a fixed-size array of 26 integers to store frequencies, regardless of the input string's length. This is considered **$O(1)$** (constant space).

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/sum-of-beauty-of-all-substrings/solutions/7356788/)_

```java
import java.util.*;

public class Solution1781_SumOfBeautyOfAllSubstrings {
    public int beautySum(String s) {
        int totalBeauty = 0;
        int n = s.length();
        for (int i = 0; i < n; i++) {
            // Frequency array for the substring s[i...j]
            int[] freq = new int[26];
            
            for (int j = i; j < n; j++) {
                // Update frequency for the new character
                freq[s.charAt(j) - 'a']++;
                int minFreq = Integer.MAX_VALUE;
                int maxFreq = Integer.MIN_VALUE;
                // Find min and max in the current frequency array
                for (int k = 0; k < 26; k++) {
                    if (freq[k] > 0) { // Only consider present characters
                        minFreq = Math.min(minFreq, freq[k]);
                        maxFreq = Math.max(maxFreq, freq[k]);
                    }
                }
                
                // Add the beauty of the current substring s[i...j]
                totalBeauty += (maxFreq - minFreq);
            }
        }
        
        return totalBeauty;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1781_SumOfBeautyOfAllSubstringsTest.java`](../../../../../../test/java/leetcode/strings/lc_1781_sum_of_beauty_of_all_substrings/java/Solution1781_SumOfBeautyOfAllSubstringsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
