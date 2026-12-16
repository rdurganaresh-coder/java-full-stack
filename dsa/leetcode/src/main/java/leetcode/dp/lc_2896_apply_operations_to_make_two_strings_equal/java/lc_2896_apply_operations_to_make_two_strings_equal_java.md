<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2896 — Apply Operations to Make Two Strings Equal

### *Dynamic Programming · String, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2896** | 🟡 Medium | String, Dynamic Programming | [`Solution2896_ApplyOperationsToMakeTwoStringsEqual.java`](./Solution2896_ApplyOperationsToMakeTwoStringsEqual.java) | [Open Problem](https://leetcode.com/problems/apply-operations-to-make-two-strings-equal/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two **0-indexed** binary strings `s1` and `s2`, both of length `n`, and a positive integer `x`.

You can perform any of the following operations on the string `s1` **any** number of times:

  * Choose two indices `i` and `j`, and flip both `s1[i]` and `s1[j]`. The cost of this operation is `x`.
  * Choose an index `i` such that `i < n - 1` and flip both `s1[i]` and `s1[i + 1]`. The cost of this operation is `1`.



Return _the**minimum** cost needed to make the strings _`s1` _and_`s2` _equal, or return_`-1` _if it is impossible._

**Note** that flipping a character means changing it from `0` to `1` or vice-versa.

**Example 1:**
    
    
    **Input:** s1 = "1100011000", s2 = "0101001010", x = 2
    **Output:** 4
    **Explanation:** We can do the following operations:
    - Choose i = 3 and apply the second operation. The resulting string is s1 = "110 _**11**_ 11000".
    - Choose i = 4 and apply the second operation. The resulting string is s1 = "1101** _00_** 1000".
    - Choose i = 0 and j = 8 and apply the first operation. The resulting string is s1 = "_**0**_ 1010010 _**1**_ 0" = s2.
    The total cost is 1 + 1 + 2 = 4. It can be shown that it is the minimum cost possible.
    

**Example 2:**
    
    
    **Input:** s1 = "10110", s2 = "00011", x = 4
    **Output:** -1
    **Explanation:** It is not possible to make the two strings equal.
    

**Constraints:**

  * `n == s1.length == s2.length`
  * `1 <= n, x <= 500`
  * `s1` and `s2` consist only of the characters `'0'` and `'1'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2896_ApplyOperationsToMakeTwoStringsEqual.java`](./Solution2896_ApplyOperationsToMakeTwoStringsEqual.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Preword**

I notice many complain the first solution is hard to understand,
so I updated a second one,
hope this one is easier to understand.

You can skip the first criticized solution if you want.

Also you can read others solution first,
and well understand the solution with `O(n)` space,
this also will help.
<br>

**Intuition**

We don\'t care the string content,
we only care if `s1[i]` is same to `s2[i]`.

Imagine that we can change input to `0,1` array,
where `1` means different,
`0` means same.

We are going to make the array all `0`.

**Explanation**

`done` means we change the prefix to all `0`.
`one` means we have one `1` in the prefix.
`last` means the last element in the prefix is still `1`.
`two` means we have one `1` in prefix and last `1` at end of prefix.

For case `s1[i] == s2[i]`,
if we are `done`, we are still `done`.
if we have `one`, we still have `one`.
We move the `last` from `A[i - 1]` to `A[1]` with cost is `1`,
so `last++, two++`.

similar for case `s1[i] != s2[i]`,
`done = min(one + x, last + 1)`
`two = one;`
`one = min(done, two + 1)`
`last = min(done, two + x)`
<br>

**Complexity**

Time `O(n)`
Space `O(1)`
<br>

**Java**

**C++**

**Python**

<br>

**Solution 2**

The idea is that, we transform the two operation:
1. flip only `s[i]`, cost is `x / 2`.
2. flip `s[i]` and `s[j]`, cost is `j - i`, where `i < j`.

The first operation is equal to original one,
as long as it will be done in even times,
and we will do a joint order(\u62FC\u591A\u591A).

We use `odd` to count the number of `s1[i] != s2[i]`,
After one operation, the odd/even of difference won\'t change,
so if the number of diff is odd, we return `-1`.

`res` is the current result,
`pre` is the last time result plus the distance.
To keep using integer, we double the cost during calculation.

Then we iterate each pair of `s1[i]` and  `s2[i]`,
we increment `pre += 2`, the double cost of 2nd operation.
We update `res = min(res + x, pre)`,
since we can take the either operation,
and update `pre` to the previous `res`.

Finally, we check if we have `odd` diff,
if so we return `-1`,
otherwise we return `res / 2`, since the cost was doubled.

**Java**

**C++**

**Python**

**More DP problems**

Here is small DP problem list.
Good luck and have fun.
- 2896. [Apply Operations to Make Two Strings Equal](https://leetcode.com/problems/apply-operations-to-make-two-strings-equal/discuss/4144041/JavaC%2B%2BPython-DP-One-Pass-O(1)-Space)
- 2830. [Maximize the Profit as the Salesman](https://leetcode.com/problems/maximize-the-profit-as-the-salesman/discuss/3934188/JavaC%2B%2BPython-DP)
- 2008. [Maximum Earnings From Taxi](https://leetcode.com/problems/maximum-earnings-from-taxi/discuss/1470941/JavaC%2B%2BPython-DP-solution)
- 1751. [Maximum Number of Events That Can Be Attended II](https://leetcode.com/problems/maximum-number-of-events-that-can-be-attended-ii/discuss/1052581/Python-DP)
- 1235. [Maximum Profit in Job Scheduling](https://leetcode.com/problems/maximum-profit-in-job-scheduling/discuss/409009/Python-DP-Solution)
<br>

_Explanation source: [original post](https://leetcode.com/problems/apply-operations-to-make-two-strings-equal/solutions/4144041/)_

```java
import java.util.*;

public class Solution2896_ApplyOperationsToMakeTwoStringsEqual {
    public int minOperations(String s1, String s2, int x) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2896_ApplyOperationsToMakeTwoStringsEqualTest.java`](../../../../../../test/java/leetcode/dp/lc_2896_apply_operations_to_make_two_strings_equal/java/Solution2896_ApplyOperationsToMakeTwoStringsEqualTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
