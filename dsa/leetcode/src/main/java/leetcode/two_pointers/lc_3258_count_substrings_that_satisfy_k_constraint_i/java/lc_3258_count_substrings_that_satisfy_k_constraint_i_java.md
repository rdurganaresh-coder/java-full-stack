<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #3258 — Count Substrings That Satisfy K-Constraint I

### *Sliding Window & Two Pointers · String, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3258** | 🟢 Easy | String, Sliding Window | [`Solution3258_CountSubstringsThatSatisfyKConstraintI.java`](./Solution3258_CountSubstringsThatSatisfyKConstraintI.java) | [Open Problem](https://leetcode.com/problems/count-substrings-that-satisfy-k-constraint-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **binary** string `s` and an integer `k`.

A **binary string** satisfies the **k-constraint** if **either** of the following conditions holds:

  * The number of `0`'s in the string is at most `k`.
  * The number of `1`'s in the string is at most `k`.



Return an integer denoting the number of substrings of `s` that satisfy the **k-constraint**.

**Example 1:**

**Input:** s = "10101", k = 1

**Output:** 12

**Explanation:**

Every substring of `s` except the substrings `"1010"`, `"10101"`, and `"0101"` satisfies the k-constraint.

**Example 2:**

**Input:** s = "1010101", k = 2

**Output:** 25

**Explanation:**

Every substring of `s` except the substrings with a length greater than 5 satisfies the k-constraint.

**Example 3:**

**Input:** s = "11111", k = 1

**Output:** 15

**Explanation:**

All substrings of `s` satisfy the k-constraint.

**Constraints:**

  * `1 <= s.length <= 50 `
  * `1 <= k <= s.length`
  * `s[i]` is either `'0'` or `'1'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Simple Java Solution — [`Solution3258_CountSubstringsThatSatisfyKConstraintI.java`](./Solution3258_CountSubstringsThatSatisfyKConstraintI.java)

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

_Explanation source: [original post](https://leetcode.com/problems/count-substrings-that-satisfy-k-constraint-i/solutions/6901971/)_

```java
import java.util.*;

public class Solution3258_CountSubstringsThatSatisfyKConstraintI {
    public int countKConstraintSubstrings(String s, int k) {
       int count=0;
       int zc=0;
       int oc=0;
       int j=0;
       for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='0'){
                zc++;
            }
            else{
                oc++;
            }
            while(oc>k&&zc>k){
                if(s.charAt(j)=='0'){
                    zc--;
                }
                else{
                    oc--;
                }
                j++;
            }
            count+=(i-j+1);
       }
       return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3258_CountSubstringsThatSatisfyKConstraintITest.java`](../../../../../../test/java/leetcode/two_pointers/lc_3258_count_substrings_that_satisfy_k_constraint_i/java/Solution3258_CountSubstringsThatSatisfyKConstraintITest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
