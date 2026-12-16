<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1881 — Maximum Value after Insertion

### *Strings · String, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1881** | 🟡 Medium | String, Greedy | [`Solution1881_MaximumValueAfterInsertion_Approach1.java`](./Solution1881_MaximumValueAfterInsertion_Approach1.java) · [`Solution1881_MaximumValueAfterInsertion_Approach2.java`](./Solution1881_MaximumValueAfterInsertion_Approach2.java) | [Open Problem](https://leetcode.com/problems/maximum-value-after-insertion/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a very large integer `n`, represented as a string,​​​​​​ and an integer digit `x`. The digits in `n` and the digit `x` are in the **inclusive** range `[1, 9]`, and `n` may represent a **negative** number.

You want to **maximize**`n`**'s numerical value** by inserting `x` anywhere in the decimal representation of `n`​​​​​​. You **cannot** insert `x` to the left of the negative sign.

  * For example, if `n = 73` and `x = 6`, it would be best to insert it between `7` and `3`, making `n = 763`.
  * If `n = -55` and `x = 2`, it would be best to insert it before the first `5`, making `n = -255`.



Return _a string representing the**maximum** value of _`n` _​​​​​​ after the insertion_.

**Example 1:**
    
    
    **Input:** n = "99", x = 9
    **Output:** "999"
    **Explanation:** The result is the same regardless of where you insert 9.
    

**Example 2:**
    
    
    **Input:** n = "-13", x = 2
    **Output:** "-123"
    **Explanation:** You can make n one of {-213, -123, -132}, and the largest of those three is -123.
    

**Constraints:**

  * `1 <= n.length <= 10^5`
  * `1 <= x <= 9`
  * The digits in `n`​​​ are in the range `[1, 9]`.
  * `n` is a valid representation of an integer.
  * In the case of a negative `n`,​​​​​​ it will begin with `'-'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Easy Java Solution and how to think  — [`Solution1881_MaximumValueAfterInsertion_Approach1.java`](./Solution1881_MaximumValueAfterInsertion_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
According to the question, the number can be of two types:

Positive

Negative

🔹 Positive Case

To maximize a positive number, we should insert x as early as possible, but only when it makes the number larger.

So, we insert x before the first digit that is smaller than x.

Example:
n = "73", x = 6

All possibilities:

"673"

"763"

"736"

The maximum is "763".

So the pattern is:

In a positive number, insert x before the first digit that is smaller than x.

🔹 Negative Case

For negative numbers, to maximize the value, we want the number to be closer to zero (less negative).

So, after the '-' sign, we insert x before the first digit that is greater than x.

Example:
n = "-73", x = 6

All possibilities:

"-673"

"-763"

"-736"

The maximum is "-673" (closest to zero).

So the pattern is:

In a negative number, insert x before the first digit that is greater than x.

**Approach**

<!-- Describe your approach to solving the problem. -->
Convert x to a character.

If the number is negative:

Start from index 1 (skip '-')

Find the first digit greater than x

Insert x before it

If the number is positive:

Start from index 0

Find the first digit smaller than x

Insert x before it

If no such position is found, insert x at the end.

**Complexity**

- Time complexity:O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-value-after-insertion/solutions/7570065/)_

```java
import java.util.*;

public class Solution1881_MaximumValueAfterInsertion_Approach1 {
    public String maxValue(String n, int x) {
        char ch = (char) (x + '0');
        if (n.charAt(0) == '-') {
            int i = 1;
            while (i < n.length() && n.charAt(i) - '0' <= x) {
                i++;
            }
            return n.substring(0, i) + ch + n.substring(i);
        } else {
            int i = 0;
            while (i < n.length() && n.charAt(i) - '0' >= x) {
                i++;
            }
            return n.substring(0, i) + ch + n.substring(i);
        }
    }
}
```

### 💡 Approach 2: Easy Java Solution  — [`Solution1881_MaximumValueAfterInsertion_Approach2.java`](./Solution1881_MaximumValueAfterInsertion_Approach2.java)

#### 📝 Explanation

**Intuition**

- if positive find the index at which num at index is greater than or equal to x
- if  negative find the index at which num at index is less than or equal to x
- Greedily select the index where the constraints are satisfied

**Complexity**

- Time complexity:$$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-value-after-insertion/solutions/6603386/)_

```java
import java.util.*;

public class Solution1881_MaximumValueAfterInsertion_Approach2 {
    public String maxValue(String n, int x) {
        StringBuilder sb = new StringBuilder();
        if(n.charAt(0)=='-'){
            sb.append('-');
            int i=1;
            while(i<n.length()&&(n.charAt(i)-'0')<=x){
                i++;
            }
            sb.append(n.substring(1,i));
            sb.append(Integer.toString(x));
            sb.append(n.substring(i));
        }else{
            int i=0;
            while(i<n.length()&&(n.charAt(i)-'0')>=x){
                i++;
            }
            sb.append(n.substring(0,i));
            sb.append(Integer.toString(x));
            sb.append(n.substring(i));
        }
        return sb.toString();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1881_MaximumValueAfterInsertion_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_1881_maximum_value_after_insertion/java/Solution1881_MaximumValueAfterInsertion_Approach1Test.java)
- [`Solution1881_MaximumValueAfterInsertion_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_1881_maximum_value_after_insertion/java/Solution1881_MaximumValueAfterInsertion_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
