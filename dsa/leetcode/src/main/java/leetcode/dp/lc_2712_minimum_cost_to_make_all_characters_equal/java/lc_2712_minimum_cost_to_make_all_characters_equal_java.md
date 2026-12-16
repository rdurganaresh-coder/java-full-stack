<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2712 — Minimum Cost to Make All Characters Equal

### *Dynamic Programming · String, Dynamic Programming, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2712** | 🟡 Medium | String, Dynamic Programming, Greedy | [`Solution2712_MinimumCostToMakeAllCharactersEqual_Approach1.java`](./Solution2712_MinimumCostToMakeAllCharactersEqual_Approach1.java) · [`Solution2712_MinimumCostToMakeAllCharactersEqual_Approach2.java`](./Solution2712_MinimumCostToMakeAllCharactersEqual_Approach2.java) | [Open Problem](https://leetcode.com/problems/minimum-cost-to-make-all-characters-equal/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** binary string `s` of length `n` on which you can apply two types of operations:

  * Choose an index `i` and invert all characters from index `0` to index `i` (both inclusive), with a cost of `i + 1`
  * Choose an index `i` and invert all characters from index `i` to index `n - 1` (both inclusive), with a cost of `n - i`



Return _the**minimum cost** to make all characters of the string **equal**_.

**Invert** a character means if its value is '0' it becomes '1' and vice-versa.

**Example 1:**
    
    
    **Input:** s = "0011"
    **Output:** 2
    **Explanation:** Apply the second operation with i = 2 to obtain s = "0000" for a cost of 2. It can be shown that 2 is the minimum cost to make all characters equal.
    

**Example 2:**
    
    
    **Input:** s = "010101"
    **Output:** 9
    **Explanation:** Apply the first operation with i = 2 to obtain s = "101101" for a cost of 3.
    Apply the first operation with i = 1 to obtain s = "011101" for a cost of 2. 
    Apply the first operation with i = 0 to obtain s = "111101" for a cost of 1. 
    Apply the second operation with i = 4 to obtain s = "111110" for a cost of 2.
    Apply the second operation with i = 5 to obtain s = "111111" for a cost of 1. 
    The total cost to make all characters equal is 9. It can be shown that 9 is the minimum cost to make all characters equal.
    

**Constraints:**

  * `1 <= s.length == n <= 10^5`
  * `s[i]` is either `'0'` or `'1'`

---

## ☕ Java Solutions

### 💡 Approach 1: Easiest Java Solution!!! — [`Solution2712_MinimumCostToMakeAllCharactersEqual_Approach1.java`](./Solution2712_MinimumCostToMakeAllCharactersEqual_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-to-make-all-characters-equal/solutions/8472948/)_

```java
import java.util.*;

public class Solution2712_MinimumCostToMakeAllCharactersEqual_Approach1 {
    public long minimumCost(String s) {
        int n = s.length();
        long res = 0;
        for(int i=1;i<n;i++)
           if(s.charAt(i)!=s.charAt(i-1))
              res+=Math.min(i,n-i);

        return res;
    }
}
```

### 💡 Approach 2: Easy forloop  — [`Solution2712_MinimumCostToMakeAllCharactersEqual_Approach2.java`](./Solution2712_MinimumCostToMakeAllCharactersEqual_Approach2.java)

#### 📝 Explanation

**Intuition**

We only need to flip when the character changes from one to another ('0' to '1' or '1' to '0'). Each flip must make the rest of the string uniform. At each change, we choose the cheaper of the two operations: flip the prefix or flip the suffix.

---

**Approach**

Iterate through the string from left to right. Whenever a character differs from the previous one, it means a flip is required. At that point, calculate the cost of both flipping the prefix (cost = i) and flipping the suffix (cost = s.length() - i). Add the minimum of the two to the total cost.

---

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-to-make-all-characters-equal/solutions/6890065/)_

```java
import java.util.*;

public class Solution2712_MinimumCostToMakeAllCharactersEqual_Approach2 {
    public static long minimumCost(String s) {
        
    	long ans = 0;
    	
        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) != s.charAt(i - 1)) {
            	ans += Math.min(i, s.length() - i);
            }
		}
        
        return ans;
    	
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2712_MinimumCostToMakeAllCharactersEqual_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_2712_minimum_cost_to_make_all_characters_equal/java/Solution2712_MinimumCostToMakeAllCharactersEqual_Approach1Test.java)
- [`Solution2712_MinimumCostToMakeAllCharactersEqual_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_2712_minimum_cost_to_make_all_characters_equal/java/Solution2712_MinimumCostToMakeAllCharactersEqual_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
