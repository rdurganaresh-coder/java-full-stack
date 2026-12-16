<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1758 — Minimum Changes To Make Alternating Binary String

### *Strings · String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1758** | 🟢 Easy | String | [`Solution1758_MinimumChangesToMakeAlternatingBinaryString_Approach1.java`](./Solution1758_MinimumChangesToMakeAlternatingBinaryString_Approach1.java) · [`Solution1758_MinimumChangesToMakeAlternatingBinaryString_Approach2.java`](./Solution1758_MinimumChangesToMakeAlternatingBinaryString_Approach2.java) · [`Solution1758_MinimumChangesToMakeAlternatingBinaryString_Approach3.java`](./Solution1758_MinimumChangesToMakeAlternatingBinaryString_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-changes-to-make-alternating-binary-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` consisting only of the characters `'0'` and `'1'`. In one operation, you can change any `'0'` to `'1'` or vice versa.

The string is called alternating if no two adjacent characters are equal. For example, the string `"010"` is alternating, while the string `"0100"` is not.

Return _the**minimum** number of operations needed to make_ `s` _alternating_.

**Example 1:**
    
    
    **Input:** s = "0100"
    **Output:** 1
    **Explanation:** If you change the last character to '1', s will be "0101", which is alternating.
    

**Example 2:**
    
    
    **Input:** s = "10"
    **Output:** 0
    **Explanation:** s is already alternating.
    

**Example 3:**
    
    
    **Input:** s = "1111"
    **Output:** 2
    **Explanation:** You need two operations to reach "0101" or "1010".
    

**Constraints:**

  * `1 <= s.length <= 10^4`
  * `s[i]` is either `'0'` or `'1'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1758_MinimumChangesToMakeAlternatingBinaryString_Approach1.java`](./Solution1758_MinimumChangesToMakeAlternatingBinaryString_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

---

To find minimum operations to convert $s$ into an alternating sequence:

First, we make the binary string $s$ alternating, then compare the difference:

  - We can either generate alternating $pattern$ to compare against the original string $s$.

  - Or maybe we can evaluate the pattern directly.

Conveniently, the $parity$ of the $index$ itself already have alternating pattern of $0$'s and $1$'s:

<div align = center>

</div>

---

Using bitwise $\text{XOR}$, we can check if each integer value of character '$1$' or '$0$' differs from its index parity.

This will $count$ the mismatches for the main alternating sequence:

<div align = center>

</div>

The total mismatch $count$ is the same as the minimum operations.

---

We can write each mismatch $count$ as as:

$$
\begin{aligned}
\text{count} = \underbrace{(s[i]~\&~1)}_{\text{int (0 or 1)}}~\oplus \underbrace{(i~\&~1)}_{\text{index}~parity}\\
\end{aligned}
$$

or simply:

$$
\begin{aligned}
\text{count} = (s[i]~\oplus~i)~\&~1\\
\end{aligned}
$$

which evaluates to: no mismatch $(0)$, or mismatch $(1)$.

The array $op$ automatically computes the $minimum~operation$ for both patterns:

$op[0]~- $ against the pattern $101...$
$op[1]~-$  against the pattern $010...$

---

There are only two valid alternating patterns:

<div align = center>

</div>

Simply $return$ the $minimum$ of these two pattern.

---

**PLEASE UPVOTE**

_Explanation source: [original post](https://leetcode.com/problems/minimum-changes-to-make-alternating-binary-string/solutions/7625775/)_

```java
import java.util.*;

public class Solution1758_MinimumChangesToMakeAlternatingBinaryString_Approach1 {
    public int minOperations(String s) {
        int start0 = 0;
        int start1 = 0;
        
        for (int i = 0; i < s.length(); i++) {
            if (i % 2 == 0) {
                if (s.charAt(i) == '0') {
                    start1++;
                } else {
                    start0++;
                }
            } else {
                if (s.charAt(i) == '1') {
                    start1++;
                } else {
                    start0++;
                }
            }
        }
        
        return Math.min(start0, start1);
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1758_MinimumChangesToMakeAlternatingBinaryString_Approach2.java`](./Solution1758_MinimumChangesToMakeAlternatingBinaryString_Approach2.java)

```java
import java.util.*;

public class Solution1758_MinimumChangesToMakeAlternatingBinaryString_Approach2 {
    public int minOperations(String s) {
        int start0 = 0;
        
        for (int i = 0; i < s.length(); i++) {
            if (i % 2 == 0) {
                if (s.charAt(i) == '1') {
                    start0++;
                }
            } else {
                if (s.charAt(i) == '0') {
                    start0++;
                }
            }
        }
        
        return Math.min(start0, s.length() - start0);
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution1758_MinimumChangesToMakeAlternatingBinaryString_Approach3.java`](./Solution1758_MinimumChangesToMakeAlternatingBinaryString_Approach3.java)

```java
import java.util.*;

public class Solution1758_MinimumChangesToMakeAlternatingBinaryString_Approach3 {
    public int minOperations(String s) {
        int count = 0;

        for(int i = 0; i < s.length(); i++){
            if(i % 2 == 1)
                count += (s.charAt(i) == '0')? 1: 0;    
            else
                count += (s.charAt(i) == '1')? 1: 0;
        }
        return Math.min(count, s.length() - count);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1758_MinimumChangesToMakeAlternatingBinaryString_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_1758_minimum_changes_to_make_alternating_binary_string/java/Solution1758_MinimumChangesToMakeAlternatingBinaryString_Approach1Test.java)
- [`Solution1758_MinimumChangesToMakeAlternatingBinaryString_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_1758_minimum_changes_to_make_alternating_binary_string/java/Solution1758_MinimumChangesToMakeAlternatingBinaryString_Approach2Test.java)
- [`Solution1758_MinimumChangesToMakeAlternatingBinaryString_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_1758_minimum_changes_to_make_alternating_binary_string/java/Solution1758_MinimumChangesToMakeAlternatingBinaryString_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
