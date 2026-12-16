<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1553 — Minimum Number of Days to Eat N Oranges

### *Dynamic Programming · Dynamic Programming, Memoization*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1553** | 🔴 Hard | Dynamic Programming, Memoization | [`Solution1553_MinimumNumberOfDaysToEatNOranges_Approach1.java`](./Solution1553_MinimumNumberOfDaysToEatNOranges_Approach1.java) · [`Solution1553_MinimumNumberOfDaysToEatNOranges_Approach2.java`](./Solution1553_MinimumNumberOfDaysToEatNOranges_Approach2.java) | [Open Problem](https://leetcode.com/problems/minimum-number-of-days-to-eat-n-oranges/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are `n` oranges in the kitchen and you decided to eat some of these oranges every day as follows:

  * Eat one orange.
  * If the number of remaining oranges `n` is divisible by `2` then you can eat `n / 2` oranges.
  * If the number of remaining oranges `n` is divisible by `3` then you can eat `2 * (n / 3)` oranges.



You can only choose one of the actions per day.

Given the integer `n`, return _the minimum number of days to eat_ `n` _oranges_.

**Example 1:**
    
    
    **Input:** n = 10
    **Output:** 4
    **Explanation:** You have 10 oranges.
    Day 1: Eat 1 orange,  10 - 1 = 9.  
    Day 2: Eat 6 oranges, 9 - 2*(9/3) = 9 - 6 = 3. (Since 9 is divisible by 3)
    Day 3: Eat 2 oranges, 3 - 2*(3/3) = 3 - 2 = 1. 
    Day 4: Eat the last orange  1 - 1  = 0.
    You need at least 4 days to eat the 10 oranges.
    

**Example 2:**
    
    
    **Input:** n = 6
    **Output:** 3
    **Explanation:** You have 6 oranges.
    Day 1: Eat 3 oranges, 6 - 6/2 = 6 - 3 = 3. (Since 6 is divisible by 2).
    Day 2: Eat 2 oranges, 3 - 2*(3/3) = 3 - 2 = 1. (Since 3 is divisible by 3)
    Day 3: Eat the last orange  1 - 1  = 0.
    You need at least 3 days to eat the 6 oranges.
    

**Constraints:**

  * `1 <= n <= 2 * 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: 1553. Minimum Number of Days to Eat N Oranges — [`Solution1553_MinimumNumberOfDaysToEatNOranges_Approach1.java`](./Solution1553_MinimumNumberOfDaysToEatNOranges_Approach1.java)

#### 📝 Explanation

**1553. Minimum Number of Days to Eat N Oranges**

**Difficulty:** Hard
**Topic:** Dynamic Programming, Memoization, Recursion
**Link:** https://leetcode.com/problems/minimum-number-of-days-to-eat-n-oranges/

**Problem**

There are `n` oranges. Each day you choose exactly one action:

- Eat 1 orange.
- If the remaining count is divisible by 2, eat `n / 2` oranges (the count becomes `n / 2`).
- If the remaining count is divisible by 3, eat `2 * (n / 3)` oranges (the count becomes `n / 3`).

Return the minimum number of days to eat all `n` oranges.

**Constraints:** `1 <= n <= 2 * 10^9`

**Approach: Memoized Recursion with Remainder Steps**

**Idea**
- A plain DP over `1..n` is far too large for `n` up to `2 * 10^9`, but only the states `floor(n / (2^a * 3^b))` are ever needed.
- To use the halving move, the count must be even, so first eat `n % 2` single oranges. To use the thirding move, first eat `n % 3` singles.
- This gives the recurrence below, memoized so each reachable state is computed once.

**Steps**
1. Base case: `n <= 1` returns `n` (0 days for 0 oranges, 1 day for 1).
2. If `n` is cached, return it.
3. Compute `1 + min(n % 2 + dfs(n / 2), n % 3 + dfs(n / 3))`.
4. Cache and return.

**Why only the remainder is eaten first**
- Suppose you eat `r = n % 2` singles to reach an even count, then eat 2 more singles before halving. That costs 2 extra days and ends at `(n - r) / 2 - 1`.
- Halving first and then eating 1 single reaches the same count in 2 days, and the halving costs 1 day, so the alternative is never worse.
- For thirding, eating 3 extra singles before the move is dominated the same way (3 extra days versus 1 move day plus 1 single).
- So an optimal strategy only eats the minimal number of singles needed before each bulk move.
- The base case `dp(1) = 1` and `dp(0) = 0` follow directly. For `n = 2`, the recurrence gives `1 + min(0 + 1, 2 + 0) = 2`.

**Complexity**

| Metric | Value | Reason |
|--------|-------|--------|
| Time | O(log^2 n) | The distinct states are of the form `floor(n / (2^a * 3^b))`, at most a few hundred for `n = 2 * 10^9`, each computed in O(1) |
| Space | O(log^2 n) | Memo map; the recursion depth is only O(log n) (about 31 levels) |

**Java Solution**

**Example Walkthrough**

Input: `n = 10`

- `dp(1) = 1`. `dp(2) = 2`.
- `dp(3) = 1 + min(1 + dp(1), 0 + dp(1)) = 1 + min(2, 1) = 2`.
- `dp(5) = 1 + min(1 + dp(2), 2 + dp(1)) = 1 + min(3, 3) = 4`.
- `dp(10) = 1 + min(0 + dp(5), 1 + dp(3)) = 1 + min(4, 3) = 4`.
- Output: `4`

**Notes**

- The shared `static` map persists across calls on the same JVM. This is safe for a pure function of `n` and speeds up repeated test cases, but `HashMap` is not thread-safe, so concurrent use needs a `ConcurrentHashMap` or a per-call map.
- Alternative: BFS from `n` over the moves `n - 1`, `n / 2` (if even), `n / 3` (if divisible by 3) with a visited set. It is correct and mirrors the graph view of the problem, but it explores many more states than the recurrence, because the `-1` move creates long chains.
- Integer arithmetic is safe: `n <= 2 * 10^9` fits in `int`, and the answer is at most about `2 * log2(n)`.
- The map holds only a few hundred entries for the largest input, so memory is not a concern.

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-days-to-eat-n-oranges/solutions/8590878/)_

```java
import java.util.*;

public class Solution1553_MinimumNumberOfDaysToEatNOranges_Approach1 {
  // Memo: n -> minimum days (the result depends only on n, so it can be shared)
  private static final HashMap<Integer, Integer> dp = new HashMap<>();

  private int dfs(int n) {
    // 0 oranges take 0 days, 1 orange takes 1 day
    if (n <= 1) {
      return n;
    }

    // Return the cached result
    if (dp.containsKey(n)) {
      return dp.get(n);
    }

    // Eat n % 2 (or n % 3) singles first, then take the bulk move
    int result = 1 + Math.min(n % 2 + this.dfs(n / 2), n % 3 + this.dfs(n / 3));

    dp.put(n, result);

    return result;
  }

  public int minDays(int n) {
    return this.dfs(n);
  }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution1553_MinimumNumberOfDaysToEatNOranges_Approach2.java`](./Solution1553_MinimumNumberOfDaysToEatNOranges_Approach2.java)

```java
import java.util.*;

public class Solution1553_MinimumNumberOfDaysToEatNOranges_Approach2 {
    public int minDays(int n) {
        Map<Integer, Integer> dp = new HashMap<>();
        dp.put(0, 0);
        dp.put(1, 1);
        return dfs(n, dp);
    }

    private int dfs(int n, Map<Integer, Integer> dp) {
        if (dp.containsKey(n)) {
            return dp.get(n);
        }
        int optionOne = 1 + n % 2 + dfs(n / 2, dp);
        int optionTwo = 1 + n % 3 + dfs(n / 3, dp);
        dp.put(n, Math.min(optionOne, optionTwo));
        return dp.get(n);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1553_MinimumNumberOfDaysToEatNOranges_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1553_minimum_number_of_days_to_eat_n_oranges/java/Solution1553_MinimumNumberOfDaysToEatNOranges_Approach1Test.java)
- [`Solution1553_MinimumNumberOfDaysToEatNOranges_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1553_minimum_number_of_days_to_eat_n_oranges/java/Solution1553_MinimumNumberOfDaysToEatNOranges_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
