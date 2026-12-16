<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1869 — Longer Contiguous Segments of Ones than Zeros

### *Strings · String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1869** | 🟢 Easy | String | [`Solution1869_LongerContiguousSegmentsOfOnesThanZeros_Approach1.java`](./Solution1869_LongerContiguousSegmentsOfOnesThanZeros_Approach1.java) · [`Solution1869_LongerContiguousSegmentsOfOnesThanZeros_Approach2.java`](./Solution1869_LongerContiguousSegmentsOfOnesThanZeros_Approach2.java) · [`Solution1869_LongerContiguousSegmentsOfOnesThanZeros_Approach3.java`](./Solution1869_LongerContiguousSegmentsOfOnesThanZeros_Approach3.java) | [Open Problem](https://leetcode.com/problems/longer-contiguous-segments-of-ones-than-zeros/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a binary string `s`, return `true` _if the**longest** contiguous segment of _`1`'_s is**strictly longer** than the **longest** contiguous segment of _`0`'_s in_`s`, or return `false` _otherwise_.

  * For example, in `s = "_11_ 01 _000_ 10"` the longest continuous segment of `1`s has length `2`, and the longest continuous segment of `0`s has length `3`.



Note that if there are no `0`'s, then the longest continuous segment of `0`'s is considered to have a length `0`. The same applies if there is no `1`'s.

**Example 1:**
    
    
    **Input:** s = "1101"
    **Output:** true
    **Explanation:**
    The longest contiguous segment of 1s has length 2: "_11_ 01"
    The longest contiguous segment of 0s has length 1: "11 _0_ 1"
    The segment of 1s is longer, so return true.
    

**Example 2:**
    
    
    **Input:** s = "111000"
    **Output:** false
    **Explanation:**
    The longest contiguous segment of 1s has length 3: "_111_ 000"
    The longest contiguous segment of 0s has length 3: "111 _000_ "
    The segment of 1s is not longer, so return false.
    

**Example 3:**
    
    
    **Input:** s = "110100010"
    **Output:** false
    **Explanation:**
    The longest contiguous segment of 1s has length 2: "_11_ 0100010"
    The longest contiguous segment of 0s has length 3: "1101 _000_ 10"
    The segment of 1s is not longer, so return false.
    

**Constraints:**

  * `1 <= s.length <= 100`
  * `s[i]` is either `'0'` or `'1'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Easy Solution using Java for Beginners — [`Solution1869_LongerContiguousSegmentsOfOnesThanZeros_Approach1.java`](./Solution1869_LongerContiguousSegmentsOfOnesThanZeros_Approach1.java)

```java
import java.util.*;

public class Solution1869_LongerContiguousSegmentsOfOnesThanZeros_Approach1 {
    public boolean checkZeroOnes(String s) {
        int count1 = 0;
        int count0 = 0;
        int max1 = 0;
        int max0 = 0;
        for(char ch: s.toCharArray()){
            if(ch=='1'){
               count1++; 
               count0 = 0;
            }else{
                count0++;
                count1 = 0;
            }
            max1 = Math.max(max1, count1);
            max0 = Math.max(max0, count0);
        }
        return max1>max0;
    }
}
```

### 💡 Approach 2: Find Longest Contiguous Segments of 1s and 0s Using Counters | C++ Java Python — [`Solution1869_LongerContiguousSegmentsOfOnesThanZeros_Approach2.java`](./Solution1869_LongerContiguousSegmentsOfOnesThanZeros_Approach2.java)

#### 📝 Explanation

**Intuition**

The problem asks us to compare the **longest continuous segment of `1`s** with the **longest continuous segment of `0`s`** in a binary string.

A simple idea is:

* Traverse the string once.
* Keep counting the current consecutive `1`s and `0`s.
* Whenever the character changes, reset the other counter.
* Track the **maximum length** of consecutive `1`s and `0`s seen so far.

At the end, we simply check whether the longest segment of `1`s is **strictly greater** than the longest segment of `0`s.

---

**Approach**

1. Initialize four variables:

   * `max1` → longest segment of `1`s.
   * `max0` → longest segment of `0`s.
   * `one` → current consecutive `1`s.
   * `zero` → current consecutive `0`s.

2. Iterate through each character in the string:

   * If the character is `'1'`:

     * Increase `one`.
     * Reset `zero` to `0`.
     * Update `max1` with the maximum value.
   * If the character is `'0'`:

     * Increase `zero`.
     * Reset `one` to `0`.
     * Update `max0`.

3. After traversing the string, compare:

   * If `max1 > max0`, return `true`.
   * Otherwise, return `false`.

✅ This works because we continuously track the **longest streaks** while scanning the string only once.

---

**Complexity**

* **Time complexity:**
  $$O(n)$$
  We scan the string once.

* **Space complexity:**
  $$O(1)$$
  Only a few integer variables are used.

---

_Explanation source: [original post](https://leetcode.com/problems/longer-contiguous-segments-of-ones-than-zeros/solutions/7629552/)_

```java
import java.util.*;

public class Solution1869_LongerContiguousSegmentsOfOnesThanZeros_Approach2 {
    public boolean checkZeroOnes(String s) {
        int max1 = 0, max0 = 0;
        int one = 0, zero = 0;

        for (char ch : s.toCharArray()) {
            if (ch == '1') {
                one++;
                zero = 0;
                max1 = Math.max(max1, one);
            } else {
                zero++;
                one = 0;
                max0 = Math.max(max0, zero);
            }
        }

        return max1 > max0;
    }
}
```

### 💡 Approach 3: 1869. Longer Contiguous Segments of Ones than Zeros — [`Solution1869_LongerContiguousSegmentsOfOnesThanZeros_Approach3.java`](./Solution1869_LongerContiguousSegmentsOfOnesThanZeros_Approach3.java)

#### 📝 Explanation

**Intuition**

- See comments

**Complexity**

- Time complexity: $$O(n)$$

- Space complexity: $$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/longer-contiguous-segments-of-ones-than-zeros/solutions/7628536/)_

```java
import java.util.*;

public class Solution1869_LongerContiguousSegmentsOfOnesThanZeros_Approach3 {
    public boolean checkZeroOnes(String s) {
        int maxOne = 0;
        int maxZero = 0;
        int currentOnes = 0;
        int currentZeros = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '1') {
                currentOnes++;      // Increment ones
                currentZeros = 0;   // Reset zeros
            } else {
                currentZeros++;     // Increment zeros
                currentOnes = 0;    // Reset ones
            }
            
            // Keep track of the best we've seen so far at every step
            maxOne = Math.max(maxOne, currentOnes);
            maxZero = Math.max(maxZero, currentZeros);
        }

        return maxOne > maxZero;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1869_LongerContiguousSegmentsOfOnesThanZeros_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_1869_longer_contiguous_segments_of_ones_than_zeros/java/Solution1869_LongerContiguousSegmentsOfOnesThanZeros_Approach1Test.java)
- [`Solution1869_LongerContiguousSegmentsOfOnesThanZeros_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_1869_longer_contiguous_segments_of_ones_than_zeros/java/Solution1869_LongerContiguousSegmentsOfOnesThanZeros_Approach2Test.java)
- [`Solution1869_LongerContiguousSegmentsOfOnesThanZeros_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_1869_longer_contiguous_segments_of_ones_than_zeros/java/Solution1869_LongerContiguousSegmentsOfOnesThanZeros_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
