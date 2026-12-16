<a id="top"></a>

[← Back to Backtracking](../../README.md)

<div align="center">

# 🧩 #3211 — Generate Binary Strings Without Adjacent Zeros

### *Backtracking · String, Backtracking, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3211** | 🟡 Medium | String, Backtracking, Bit Manipulation | [`Solution3211_GenerateBinaryStringsWithoutAdjacentZeros.java`](./Solution3211_GenerateBinaryStringsWithoutAdjacentZeros.java) | [Open Problem](https://leetcode.com/problems/generate-binary-strings-without-adjacent-zeros/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a positive integer `n`.

A binary string `x` is **valid** if all substrings of `x` of length 2 contain **at least** one `"1"`.

Return all **valid** strings with length `n`**,** in _any_ order.

**Example 1:**

**Input:** n = 3

**Output:** ["010","011","101","110","111"]

**Explanation:**

The valid strings of length 3 are: `"010"`, `"011"`, `"101"`, `"110"`, and `"111"`.

**Example 2:**

**Input:** n = 1

**Output:** ["0","1"]

**Explanation:**

The valid strings of length 1 are: `"0"` and `"1"`.

**Constraints:**

  * `1 <= n <= 18`

---

## ☕ Java Solutions

### 💡 Approach 1: Mohan's Solution🔥|| Generate Binary Strings Without Consecutive Zeros || Backtracking in Java — [`Solution3211_GenerateBinaryStringsWithoutAdjacentZeros.java`](./Solution3211_GenerateBinaryStringsWithoutAdjacentZeros.java)

#### 📝 Explanation

**Intuition**

We need to generate all binary strings of length n such that no two consecutive characters are '0'.
This is a classic backtracking problem where we build the string step by step and ensure
the constraint (no consecutive zeros) is never violated.

The key idea is:
- We can always add '1'.
- We can add '0' only if the previous character is not '0'.

---

**Approach**

1. Use a recursive helper function that builds strings character by character.
2. The helper takes:
   - n: required length of the string
   - val: current string being built
   - ans: list to store valid strings
3. Base case:
   - If the length of val becomes n, add it to the answer list and return.
4. Recursive steps:
   - Always try adding '1' to the current string.
   - Add '0' only if the last character of the current string is not '0'.
5. Start recursion with both possible starting characters: "0" and "1".
6. Return the list of all valid strings.

---

**Complexity**

- Time complexity: O(2^n)
  (In the worst case, we explore all possible binary combinations)

- Space complexity: O(n)
  (Due to recursion stack depth; output list not counted)

---

_Explanation source: [original post](https://leetcode.com/problems/generate-binary-strings-without-adjacent-zeros/solutions/7430696/)_

```java
import java.util.*;

public class Solution3211_GenerateBinaryStringsWithoutAdjacentZeros {
    private void helper(int n,String val,List<String> ans){
        if(val.length()==n){
            ans.add(val);
            return;
        }
        helper(n,val+"1",ans);
        if(val.charAt(val.length()-1)!='0'){
            helper(n,val+"0",ans);
        }
    }
    public List<String> validStrings(int n) {
        List<String> ans=new ArrayList<>();
        helper(n,"0",ans);
        helper(n,"1",ans);
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3211_GenerateBinaryStringsWithoutAdjacentZerosTest.java`](../../../../../../test/java/leetcode/backtracking/lc_3211_generate_binary_strings_without_adjacent_zeros/java/Solution3211_GenerateBinaryStringsWithoutAdjacentZerosTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
