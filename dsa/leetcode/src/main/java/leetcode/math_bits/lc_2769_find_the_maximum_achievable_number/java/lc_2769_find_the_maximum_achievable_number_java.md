<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2769 — Find the Maximum Achievable Number

### *Bit Manipulation & Math · Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2769** | 🟢 Easy | Math | [`Solution2769_FindTheMaximumAchievableNumber_Approach1.java`](./Solution2769_FindTheMaximumAchievableNumber_Approach1.java) · [`Solution2769_FindTheMaximumAchievableNumber_Approach2.java`](./Solution2769_FindTheMaximumAchievableNumber_Approach2.java) | [Open Problem](https://leetcode.com/problems/find-the-maximum-achievable-number/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two integers, `num` and `t`. A **number**`x`**** is**achievable** if it can become equal to `num` after applying the following operation **at most** `t` times:

  * Increase or decrease `x` by `1`, and _simultaneously_ increase or decrease `num` by `1`.



Return the **maximum** possible value of `x`.

**Example 1:**

**Input:** num = 4, t = 1

**Output:** 6

**Explanation:**

Apply the following operation once to make the maximum achievable number equal to `num`:

  * Decrease the maximum achievable number by 1, and increase `num` by 1.



**Example 2:**

**Input:** num = 3, t = 2

**Output:** 7

**Explanation:**

Apply the following operation twice to make the maximum achievable number equal to `num`:

  * Decrease the maximum achievable number by 1, and increase `num` by 1.



**Constraints:**

  * `1 <= num, t <= 50`

---

## ☕ Java Solutions

### 💡 Approach 1: Clean & Efficient ✨ | 100% Beats 💯 | Easy to Understand 🧠 | Beginner-Friendly 👶 — [`Solution2769_FindTheMaximumAchievableNumber_Approach1.java`](./Solution2769_FindTheMaximumAchievableNumber_Approach1.java)

#### 📝 Explanation

**Intuition**

This problem asks us to find the maximum value we can achieve for x through a series of operations. We can perform t operations where each operation allows us to either increment x by 1 or decrement num by 1. To maximize x, we should increment x as much as possible while also decrementing num to make future increments more effective.

**Approach**

We'll use an optimal bidirectional strategy:
1. **Operation analysis**: Each of the t operations can either increase x or decrease num
2. **Maximization strategy**: To maximize final x, we should:
   - Use all t operations to increment x directly (gaining t)
   - Use all t operations to decrement num (effectively gaining another t when we add num to x)
3. **Mathematical insight**: The optimal result is num + 2t
4. **Direct calculation**: Since we can split operations optimally, the maximum achievable x is num + 2t

This approach recognizes that we can effectively "double" our operations by using them strategically on both x and num.

**Complexity**

- Time complexity: $$O(1)$$
  We perform only a single arithmetic calculation regardless of input values.

- Space complexity: $$O(1)$$
  We use only constant space for the calculation.

_Explanation source: [original post](https://leetcode.com/problems/find-the-maximum-achievable-number/solutions/7204370/)_

```java
import java.util.*;

public class Solution2769_FindTheMaximumAchievableNumber_Approach1 {
    public int theMaximumAchievableX(int num, int t) {
        return num + 2 * t;
    }
}
```

### 💡 Approach 2: 🫠 My Brain vs This Problem Statement — [`Solution2769_FindTheMaximumAchievableNumber_Approach2.java`](./Solution2769_FindTheMaximumAchievableNumber_Approach2.java)

#### 📝 Explanation

**Intuition**

When I first opened this problem: "Easy"
After reading the statement once:🤨
Second time:😐😵
Bro... are we solving DSA or IELTS Reading Comprehension?

**Approach**

Each operation can reduce the gap between `x` and `num` by **2**.
- After `t` operations, the maximum initial gap allowed is `2 * t`.
- Therefore, the maximum achievable value is simply:

**Complexity**

- **Time complexity:** `O(1)`

- **Space complexity:** `O(1)`

_Explanation source: [original post](https://leetcode.com/problems/find-the-maximum-achievable-number/solutions/8441376/)_

```java
import java.util.*;

public class Solution2769_FindTheMaximumAchievableNumber_Approach2 {
    public int theMaximumAchievableX(int num, int t) {
        return num + t*2;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2769_FindTheMaximumAchievableNumber_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2769_find_the_maximum_achievable_number/java/Solution2769_FindTheMaximumAchievableNumber_Approach1Test.java)
- [`Solution2769_FindTheMaximumAchievableNumber_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2769_find_the_maximum_achievable_number/java/Solution2769_FindTheMaximumAchievableNumber_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
