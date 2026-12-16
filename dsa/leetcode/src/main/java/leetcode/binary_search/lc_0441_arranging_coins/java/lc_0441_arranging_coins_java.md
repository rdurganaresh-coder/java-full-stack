<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #441 — Arranging Coins

### *Binary Search · Math, Binary Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#441** | 🟢 Easy | Math, Binary Search | [`Solution0441_ArrangingCoins_Approach1.java`](./Solution0441_ArrangingCoins_Approach1.java) · [`Solution0441_ArrangingCoins_Approach2.java`](./Solution0441_ArrangingCoins_Approach2.java) · [`Solution0441_ArrangingCoins_Approach3.java`](./Solution0441_ArrangingCoins_Approach3.java) | [Open Problem](https://leetcode.com/problems/arranging-coins/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You have `n` coins and you want to build a staircase with these coins. The staircase consists of `k` rows where the `i^th` row has exactly `i` coins. The last row of the staircase **may be** incomplete.

Given the integer `n`, return _the number of**complete rows** of the staircase you will build_.

**Example 1:**

![](./images/lc_0441_arranging_coins_img1.jpg)
    
    
    **Input:** n = 5
    **Output:** 2
    **Explanation:** Because the 3^rd row is incomplete, we return 2.
    

**Example 2:**

![](./images/lc_0441_arranging_coins_img2.jpg)
    
    
    **Input:** n = 8
    **Output:** 3
    **Explanation:** Because the 4^th row is incomplete, we return 3.
    

**Constraints:**

  * `1 <= n <= 2^31 - 1`

---

## ☕ Java Solutions

### 💡 Approach 1: Beats 100%✅| Binary Search | JAVA/C++/Python/JS | Easy and Beginner's Friendly  — [`Solution0441_ArrangingCoins_Approach1.java`](./Solution0441_ArrangingCoins_Approach1.java)

#### 📝 Explanation

**💡 Intuition**

We need to build a staircase with `n` coins:
- Row 1 → 1 coin
- Row 2 → 2 coins
- Row 3 → 3 coins
- … and so on

This is equivalent to finding the **largest k** such that:

$$
1 + 2 + 3 + ... + k \le n
$$

Sum of first k natural numbers: $$k*(k+1)/2$$.
So we want the **largest k** satisfying $$k*(k+1)/2 \le n$$.
Binary search is perfect for this.

**📝 Approach**

1. Initialize `left = 1`, `right = n`.
2. While `left <= right`:
   - Compute `mid = left + (right - left)/2`.
   - Compute `coins_needed = mid * (mid + 1) / 2`.
   - If `coins_needed == n`, return `mid`.
   - If `coins_needed < n`, move `left = mid + 1`.
   - Else, move `right = mid - 1`.
3. Return `right` → the largest complete row count.

**⏱️ Complexity**

- Time complexity: $$O(\log n)$$ — binary search halves the search space each step.
- Space complexity: $$O(1)$$ — only a few variables used; no extra data structures.

_Explanation source: [original post](https://leetcode.com/problems/arranging-coins/solutions/7714550/)_

```java
import java.util.*;

public class Solution0441_ArrangingCoins_Approach1 {
    public int arrangeCoins(int n) {
        long left = 1, right = n;
        while (left <= right) {
            long mid = left + (right - left) / 2;
            long coins_needed = mid * (mid + 1) / 2;
            if (coins_needed == n) return (int) mid;
            else if (coins_needed < n) left = mid + 1;
            else right = mid - 1;
        }
        return (int) right;
    }
}
```

### 💡 Approach 2: Arranging Coins | 2 Approaches (Binary Search & Math) | 💯% Efficient Java/C++ Solution — [`Solution0441_ArrangingCoins_Approach2.java`](./Solution0441_ArrangingCoins_Approach2.java)

#### 📝 Explanation

**🧠 Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
**The problem asks how many **complete rows of coins** can be formed given **n** coins, where the i-th row requires exactly i coins. This is equivalent to finding the maximum k such that**

**1 + 2 + 3 + ... + k = n -> k * (k + 1) / 2 <= n**
**This is a classic **summation** problem, and we can solve it either via **binary search or direct math**.**

**🚀 Approach**

<!-- Describe your approach to solving the problem. -->
**🔹 Binary Search (O(log n))**

**We search for the largest k such that the total coins needed for k rows is **≤ n**.**

- Start with **l = 0, h = n**.
- Use **mid = l + (h - l) / 2** and check if **mid * (mid + 1) / 2 ≤ n.**
- If **yes**, move **l up**; else, move **h down**.
- Return **l - 1** as the final answer.

**🔹 Math Formula (O(1))**

**We solve the inequality directly using the quadratic formula**

**k * (k + 1) / 2 <= n -> k^2 + k - 2n <= 0**

**Solving this gives**

**floor(-0.5 + sqrt((double)2 * n + 0.25));**

**🕛 Complexity**

**Binary Search**

- Time complexity: **O(logn)**
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: **O(1)**
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Math Formula**

- Time complexity: **O(1)**
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: **O(1)**
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**If you understood my code & the approach, please give an upvote as it will really motivate me:)**

_Explanation source: [original post](https://leetcode.com/problems/arranging-coins/solutions/7146598/)_

```java
import java.util.*;

// O(logn) with Binary Search...
public class Solution0441_ArrangingCoins_Approach2 {
    public int arrangeCoins(int n) {
        int l = 0 , h = n;
        while(l <= h) {
            long mid = l + (h - l) / 2;
            if (n >= (mid * (mid + 1) / 2)) l = (int)mid + 1;
            else h = (int)mid - 1;
        }
        return l - 1;
    }
}

// O(1) Solution with Math...
class Solution {
    public int arrangeCoins(int n) {
        return (int)Math.floor(-0.5 + Math.sqrt(2L * n + 0.25));
    }
}
```

### 💡 Approach 3: Cpp / Java || 🫅Math || 👍100% beats || easy to understand  — [`Solution0441_ArrangingCoins_Approach3.java`](./Solution0441_ArrangingCoins_Approach3.java)

#### 📝 Explanation

**Intuition**

The problem is to determine how many complete rows of coins we can form given `n` coins. Each row must contain exactly one more coin than the previous. This is essentially finding the maximum value `k` such that the sum `1 + 2 + 3 + ... + k <= n`.

This sum can be represented by the formula for the sum of the first `k` natural numbers:
$$\frac{k(k+1)}{2} \leq n$$
We can find the largest `k` satisfying this.

**Approach**

We iterate starting from `i = 1`, and for each `i`, we compute the sum of the first `i` numbers using the formula `sum = i * (i + 1) / 2`. If this sum becomes greater than `n`, it means we can't complete the `i`-th row, so we return `i - 1`.

To prevent integer overflow when calculating the sum, we use a `long` type in C++ and Java.

**Complexity**

- **Time complexity:**
  $$O(\sqrt{n})$$ — The sum of the first `k` natural numbers grows quadratically, so the loop runs roughly `√n` times.

- **Space complexity:**
  $$O(1)$$ — No extra space is used apart from variables.

_Explanation source: [original post](https://leetcode.com/problems/arranging-coins/solutions/6732201/)_

```java
import java.util.*;

public class Solution0441_ArrangingCoins_Approach3 {
    public int arrangeCoins(int n) {
        for (long i = 1; ; i++) {
            long sum = (i * (i + 1)) / 2;
            if (sum > n) return (int)(i - 1);
            if (sum == n) return (int)i;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0441_ArrangingCoins_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0441_arranging_coins/java/Solution0441_ArrangingCoins_Approach1Test.java)
- [`Solution0441_ArrangingCoins_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0441_arranging_coins/java/Solution0441_ArrangingCoins_Approach2Test.java)
- [`Solution0441_ArrangingCoins_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0441_arranging_coins/java/Solution0441_ArrangingCoins_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
