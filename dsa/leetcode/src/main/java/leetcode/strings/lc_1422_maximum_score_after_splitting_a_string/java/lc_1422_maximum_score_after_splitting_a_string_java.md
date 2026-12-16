<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1422 — Maximum Score After Splitting a String

### *Strings · String, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1422** | 🟢 Easy | String, Prefix Sum | [`Solution1422_MaximumScoreAfterSplittingAString_Approach1.java`](./Solution1422_MaximumScoreAfterSplittingAString_Approach1.java) · [`Solution1422_MaximumScoreAfterSplittingAString_Approach2.java`](./Solution1422_MaximumScoreAfterSplittingAString_Approach2.java) · [`Solution1422_MaximumScoreAfterSplittingAString_Approach3.java`](./Solution1422_MaximumScoreAfterSplittingAString_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-score-after-splitting-a-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s` of zeros and ones, _return the maximum score after splitting the string into two**non-empty** substrings_ (i.e. **left** substring and **right** substring).

The score after splitting a string is the number of **zeros** in the **left** substring plus the number of **ones** in the **right** substring.

**Example 1:**
    
    
    **Input:** s = "011101"
    **Output:** 5 
    **Explanation:** 
    All possible ways of splitting s into two non-empty substrings are:
    left = "0" and right = "11101", score = 1 + 4 = 5 
    left = "01" and right = "1101", score = 1 + 3 = 4 
    left = "011" and right = "101", score = 1 + 2 = 3 
    left = "0111" and right = "01", score = 1 + 1 = 2 
    left = "01110" and right = "1", score = 2 + 1 = 3
    

**Example 2:**
    
    
    **Input:** s = "00111"
    **Output:** 5
    **Explanation:** When left = "00" and right = "111", we get the maximum score = 2 + 3 = 5
    

**Example 3:**
    
    
    **Input:** s = "1111"
    **Output:** 3
    

**Constraints:**

  * `2 <= s.length <= 500`
  * The string `s` consists of characters `'0'` and `'1'` only.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1422_MaximumScoreAfterSplittingAString_Approach1.java`](./Solution1422_MaximumScoreAfterSplittingAString_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

---
**Intuition**

**To maximize the score, we need to find the optimal split point in the string. The score is calculated by counting the number of zeros on the left side and the number of ones on the right side for each possible split. We want to maximize the sum of these counts.**

---

**Approach**

**We can iterate through the string and maintain two counts: the number of zeros on the left (`count_zeros_left`) and the number of ones on the right (`count_ones_right`). We initialize the right count by calculating the total number of ones in the string.**

---
**Complexity**

- ### Time complexity:
**$$O(n)$$, where $$n$$ is the length of the input string. We iterate through the string once.**

- ### Space complexity:
**$$O(1)$$. We use a constant amount of extra space for the counts and the maximum score variable.**

---

_Explanation source: [original post](https://leetcode.com/problems/maximum-score-after-splitting-a-string/solutions/4438262/)_

```java
import java.util.*;

public class Solution1422_MaximumScoreAfterSplittingAString_Approach1 {
    public int maxScore(String s) {
        int ans = 0;
        
        for (int i = 0; i < s.length() - 1; i++) {
            int curr = 0;
            for (int j = 0; j <= i; j++) {
                if (s.charAt(j) == '0') {
                    curr++;
                }
            }
            
            for (int j = i + 1; j < s.length(); j++) {
                if (s.charAt(j) == '1') {
                    curr++;
                }
            }
            
            ans = Math.max(ans, curr);
        }
        
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1422_MaximumScoreAfterSplittingAString_Approach2.java`](./Solution1422_MaximumScoreAfterSplittingAString_Approach2.java)

```java
import java.util.*;

public class Solution1422_MaximumScoreAfterSplittingAString_Approach2 {
    public int maxScore(String s) {
        int ones = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '1') {
                ones++;
            }
        }
        
        int ans = 0;
        int zeros = 0;
        for (int i = 0; i < s.length() - 1; i++) {
            if (s.charAt(i) == '1') {
                ones--;
            } else {
                zeros++;
            }
            
            ans = Math.max(ans, zeros + ones);
        }
        
        return ans;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1422_MaximumScoreAfterSplittingAString_Approach3.java`](./Solution1422_MaximumScoreAfterSplittingAString_Approach3.java)

```java
import java.util.*;

public class Solution1422_MaximumScoreAfterSplittingAString_Approach3 {
    public int maxScore(String s) {
        int ones = 0;
        int zeros = 0;
        int best = Integer.MIN_VALUE;
        
        for (int i = 0; i < s.length() - 1; i++) {
            if (s.charAt(i) == '1') {
                ones++;
            } else {
                zeros++;
            }
            
            best = Math.max(best, zeros - ones);
        }
        
        if (s.charAt(s.length() - 1) == '1') {
            ones++;
        }
        
        return best + ones;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1422_MaximumScoreAfterSplittingAString_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_1422_maximum_score_after_splitting_a_string/java/Solution1422_MaximumScoreAfterSplittingAString_Approach1Test.java)
- [`Solution1422_MaximumScoreAfterSplittingAString_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_1422_maximum_score_after_splitting_a_string/java/Solution1422_MaximumScoreAfterSplittingAString_Approach2Test.java)
- [`Solution1422_MaximumScoreAfterSplittingAString_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_1422_maximum_score_after_splitting_a_string/java/Solution1422_MaximumScoreAfterSplittingAString_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
