<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2380 — Time Needed to Rearrange a Binary String

### *Dynamic Programming · String, Dynamic Programming, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2380** | 🟡 Medium | String, Dynamic Programming, Simulation | [`Solution2380_TimeNeededToRearrangeABinaryString.java`](./Solution2380_TimeNeededToRearrangeABinaryString.java) | [Open Problem](https://leetcode.com/problems/time-needed-to-rearrange-a-binary-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a binary string `s`.

In one second, **all** occurrences of `"01"` are **simultaneously** replaced with `"10"`. This process **repeats** until no occurrences of `"01"` exist.

Return the number of seconds needed to complete this process.

**Example 1:**
    
    
    **Input:** s = "0110101"
    **Output:** 4
    **Explanation:** 
    After one second, s becomes "1011010".
    After another second, s becomes "1101100".
    After the third second, s becomes "1110100".
    After the fourth second, s becomes "1111000".
    No occurrence of "01" exists any longer, and the process needed 4 seconds to complete,
    so we return 4.
    

**Example 2:**
    
    
    **Input:** s = "11100"
    **Output:** 0
    **Explanation:**
    No occurrence of "01" exists in s, and the processes needed 0 seconds to complete,
    so we return 0.
    

**Constraints:**

  * `1 <= s.length <= 1000`
  * `s[i]` is either `'0'` or `'1'`.



**Follow up:**

Can you solve this problem in O(n) time complexity?

---

## ☕ Java Solutions

### 💡 Approach 1: Simple Beginner Friendly || C++ Solution O(n^2) | | Cpp + Java — [`Solution2380_TimeNeededToRearrangeABinaryString.java`](./Solution2380_TimeNeededToRearrangeABinaryString.java)

#### 📝 Explanation

**Problem**

Given a binary string `s`, every second all occurrences of `"01"` are replaced simultaneously with `"10"`. Return the number of seconds required until no `"01"` exists in the string.

**Intuition**

The problem simulates a "swap propagation" of zeros and ones:
- Each `"01"` can be swapped to `"10"` in one second.
- Multiple swaps happen simultaneously.
- To find the total time, we can simulate the process iteratively, performing all valid swaps at each second until the string stabilizes.

**Approach**

1. **Check for occurrences:**
   - Use a helper function `check(s)` to detect if `"01"` exists.
   *(Lines 2–6 in the code)*

2. **Simulate swaps:**
   - While `"01"` exists:
     - Increment the seconds counter.
     - Traverse the string:
       - If `"01"` is found at positions `i` and `i+1`, swap them to `"10"`.
       - Move the index by 2 to avoid overlapping swaps.
       - Otherwise, increment index by 1.
   *(Lines 9–21 in the code)*

3. **Return the total seconds:**
   - After the string contains no `"01"`, return the counter.

**Complexity**

- **Time Complexity:** O(N²)
  - N = length of the string.
  - In the worst case, we might check and swap up to N times for N characters.

- **Space Complexity:** O(1)
  - The simulation is done in-place with only a counter and indices.

_Explanation source: [original post](https://leetcode.com/problems/time-needed-to-rearrange-a-binary-string/solutions/7320810/)_

```java
import java.util.*;

public class Solution2380_TimeNeededToRearrangeABinaryString {
    private boolean check(String s) {
        for (int i = 0; i < s.length() - 1; i++)
            if (s.charAt(i) == '0' && s.charAt(i + 1) == '1')
                return true;
        return false;
    }

    public int secondsToRemoveOccurrences(String s) {
        int ans = 0;
        if (s.length() < 2) return 0;
        StringBuilder sb = new StringBuilder(s);
        while (check(sb.toString())) {
            ans++;
            int i = 0;
            while (i < sb.length() - 1) {
                if (sb.charAt(i) == '0' && sb.charAt(i + 1) == '1') {
                    sb.setCharAt(i, '1');
                    sb.setCharAt(i + 1, '0');
                    i += 2;
                } else {
                    i++;
                }
            }
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2380_TimeNeededToRearrangeABinaryStringTest.java`](../../../../../../test/java/leetcode/dp/lc_2380_time_needed_to_rearrange_a_binary_string/java/Solution2380_TimeNeededToRearrangeABinaryStringTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
