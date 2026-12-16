<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1529 — Minimum Suffix Flips

### *Strings · String, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1529** | 🟡 Medium | String, Greedy | [`Solution1529_MinimumSuffixFlips.java`](./Solution1529_MinimumSuffixFlips.java) | [Open Problem](https://leetcode.com/problems/minimum-suffix-flips/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** binary string `target` of length `n`. You have another binary string `s` of length `n` that is initially set to all zeros. You want to make `s` equal to `target`.

In one operation, you can pick an index `i` where `0 <= i < n` and flip all bits in the **inclusive** range `[i, n - 1]`. Flip means changing `'0'` to `'1'` and `'1'` to `'0'`.

Return _the minimum number of operations needed to make_`s` _equal to_`target`.

**Example 1:**
    
    
    **Input:** target = "10111"
    **Output:** 3
    **Explanation:** Initially, s = "00000".
    Choose index i = 2: "00 _000_ " -> "00 _111_ "
    Choose index i = 0: "_00111_ " -> "_11000_ "
    Choose index i = 1: "1 _1000_ " -> "1 _0111_ "
    We need at least 3 flip operations to form target.
    

**Example 2:**
    
    
    **Input:** target = "101"
    **Output:** 3
    **Explanation:** Initially, s = "000".
    Choose index i = 0: "_000_ " -> "_111_ "
    Choose index i = 1: "1 _11_ " -> "1 _00_ "
    Choose index i = 2: "10 _0_ " -> "10 _1_ "
    We need at least 3 flip operations to form target.
    

**Example 3:**
    
    
    **Input:** target = "00000"
    **Output:** 0
    **Explanation:** We do not need any operations since the initial s already equals target.
    

**Constraints:**

  * `n == target.length`
  * `1 <= n <= 10^5`
  * `target[i]` is either `'0'` or `'1'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Easy counting way - try this ! — [`Solution1529_MinimumSuffixFlips.java`](./Solution1529_MinimumSuffixFlips.java)

#### 📝 Explanation

**Intuition**

We start with a string s consisting entirely of '0's and want to convert it to the target string using the minimum number of suffix flip operations.
Each flip affects all characters from the chosen index to the end, so we only need to flip when the current bit in target differs from what we expect (based on previous flips).

---

**Approach**

Initialize a variable expected to '0' (since the initial string is all zeros).
Iterate through the target string:

If target[i] differs from expected, it means we need a flip starting at this position.

Increment the flip count and update expected to target[i] since the suffix will now reflect that.

By counting each such change, we get the minimum number of flips required.

---

_Explanation source: [original post](https://leetcode.com/problems/minimum-suffix-flips/solutions/6878019/)_

```java
import java.util.*;

public class Solution1529_MinimumSuffixFlips {
    public static int minFlips(String target) {
        
    	int n =  target.length();
    	
    	int count = 0;
    	char excepted  =  '0';
    	
    	for (int i = 0; i < n; i++) {
			
    		if(target.charAt(i) != excepted) {
    			
    			count ++;
    			excepted = target.charAt(i);
    		}
    		
		}
    	
    	return count;
    	
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1529_MinimumSuffixFlipsTest.java`](../../../../../../test/java/leetcode/strings/lc_1529_minimum_suffix_flips/java/Solution1529_MinimumSuffixFlipsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
