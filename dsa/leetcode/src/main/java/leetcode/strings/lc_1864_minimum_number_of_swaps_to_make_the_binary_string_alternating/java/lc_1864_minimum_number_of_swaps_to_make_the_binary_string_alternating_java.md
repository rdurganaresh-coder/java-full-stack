<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1864 — Minimum Number of Swaps to Make the Binary String Alternating

### *Strings · String, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1864** | 🟡 Medium | String, Greedy | [`Solution1864_MinimumNumberOfSwapsToMakeTheBinaryStringAlternating.java`](./Solution1864_MinimumNumberOfSwapsToMakeTheBinaryStringAlternating.java) | [Open Problem](https://leetcode.com/problems/minimum-number-of-swaps-to-make-the-binary-string-alternating/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a binary string `s`, return _the**minimum** number of character swaps to make it **alternating** , or _`-1` _if it is impossible._

The string is called **alternating** if no two adjacent characters are equal. For example, the strings `"010"` and `"1010"` are alternating, while the string `"0100"` is not.

Any two characters may be swapped, even if they are **not adjacent**.

**Example 1:**
    
    
    **Input:** s = "111000"
    **Output:** 1
    **Explanation:** Swap positions 1 and 4: "1 _1_ 10 _0_ 0" -> "1 _0_ 10 _1_ 0"
    The string is now alternating.
    

**Example 2:**
    
    
    **Input:** s = "010"
    **Output:** 0
    **Explanation:** The string is already alternating, no swaps are needed.
    

**Example 3:**
    
    
    **Input:** s = "1110"
    **Output:** -1
    

**Constraints:**

  * `1 <= s.length <= 1000`
  * `s[i]` is either `'0'` or `'1'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Minimum Swaps to Make Binary String Alternating || 100% Beats — [`Solution1864_MinimumNumberOfSwapsToMakeTheBinaryStringAlternating.java`](./Solution1864_MinimumNumberOfSwapsToMakeTheBinaryStringAlternating.java)

#### 📝 Explanation

**Intuition**

We want to transform a binary string into an alternating string, meaning no two adjacent characters are the same (e.g., "0101" or "1010").
To do that with minimum swaps, we need to consider two possible alternating patterns:

Starts with '0': 010101...

Starts with '1': 101010...

The number of '0's and '1's must differ by at most 1 to be able to form a valid alternating string.
Then, we check how many positions are not matching with each pattern and compute the minimum swaps needed.

**Approach**

Count total number of '0's and '1's.

If the difference between counts of '0' and '1' is more than 1, return -1 (invalid case).

Try placing '0' at even indices:

Count how many mismatches there are when '0' should be at even index.

Try placing '1' at even indices:

Similarly, count mismatches when '1' should be at even index.

Based on the balance between '0's and '1's, return:

If counts are equal → return the minimum of the two mismatch counts.

If one is more than the other → only one of the patterns is valid.

**Complexity**

- Time complexity:
$$O(n)$$
We iterate through the string twice: once to count characters, and once to calculate mismatches.

- Space complexity:
$$O(1)$$
We use only a few integer variables; no extra data structures are used.

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-swaps-to-make-the-binary-string-alternating/solutions/6980334/)_

```java
import java.util.*;

public class Solution1864_MinimumNumberOfSwapsToMakeTheBinaryStringAlternating {
    public int minSwaps(String s) {
        int cnt0=0,cnt1=0,miss0=0,miss1=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='0'){
                cnt0++;
            }
            else{
                cnt1++;
            }
        }
        if(Math.abs(cnt0-cnt1)>1){
            return -1;
        }
        for(int i=0;i<s.length();i+=2){
            if(s.charAt(i)!='0'){
                miss0++;
            }
            else{
                miss1++;
            }
        }
        return cnt0==cnt1?Math.min(miss0,miss1):cnt0>cnt1?miss0:miss1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1864_MinimumNumberOfSwapsToMakeTheBinaryStringAlternatingTest.java`](../../../../../../test/java/leetcode/strings/lc_1864_minimum_number_of_swaps_to_make_the_binary_string_alternating/java/Solution1864_MinimumNumberOfSwapsToMakeTheBinaryStringAlternatingTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
