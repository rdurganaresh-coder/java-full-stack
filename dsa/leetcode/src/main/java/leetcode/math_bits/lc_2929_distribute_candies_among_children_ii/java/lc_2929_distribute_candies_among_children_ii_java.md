<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2929 — Distribute Candies Among Children II

### *Bit Manipulation & Math · Math, Combinatorics, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2929** | 🟡 Medium | Math, Combinatorics, Enumeration | [`Solution2929_DistributeCandiesAmongChildrenIi_Approach1.java`](./Solution2929_DistributeCandiesAmongChildrenIi_Approach1.java) · [`Solution2929_DistributeCandiesAmongChildrenIi_Approach2.java`](./Solution2929_DistributeCandiesAmongChildrenIi_Approach2.java) · [`Solution2929_DistributeCandiesAmongChildrenIi_Approach3.java`](./Solution2929_DistributeCandiesAmongChildrenIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/distribute-candies-among-children-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two positive integers `n` and `limit`.

Return _the**total number** of ways to distribute _`n` _candies among_`3` _children such that no child gets more than_`limit` _candies._

**Example 1:**
    
    
    **Input:** n = 5, limit = 2
    **Output:** 3
    **Explanation:** There are 3 ways to distribute 5 candies such that no child gets more than 2 candies: (1, 2, 2), (2, 1, 2) and (2, 2, 1).
    

**Example 2:**
    
    
    **Input:** n = 3, limit = 3
    **Output:** 10
    **Explanation:** There are 10 ways to distribute 3 candies such that no child gets more than 3 candies: (0, 0, 3), (0, 1, 2), (0, 2, 1), (0, 3, 0), (1, 0, 2), (1, 1, 1), (1, 2, 0), (2, 0, 1), (2, 1, 0) and (3, 0, 0).
    

**Constraints:**

  * `1 <= n <= 10^6`
  * `1 <= limit <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2929_DistributeCandiesAmongChildrenIi_Approach1.java`](./Solution2929_DistributeCandiesAmongChildrenIi_Approach1.java)

```java
import java.util.*;

public class Solution2929_DistributeCandiesAmongChildrenIi_Approach1 {

    public long distributeCandies(int n, int limit) {
        long ans = 0;
        for (int i = 0; i <= Math.min(limit, n); i++) {
            if (n - i > 2 * limit) {
                continue;
            }
            ans += Math.min(n - i, limit) - Math.max(0, n - i - limit) + 1;
        }
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2929_DistributeCandiesAmongChildrenIi_Approach2.java`](./Solution2929_DistributeCandiesAmongChildrenIi_Approach2.java)

```java
import java.util.*;

public class Solution2929_DistributeCandiesAmongChildrenIi_Approach2 {

    public long distributeCandies(int n, int limit) {
        return (
            cal(n + 2) -
            3 * cal(n - limit + 1) +
            3 * cal(n - (limit + 1) * 2 + 2) -
            cal(n - 3 * (limit + 1) + 2)
        );
    }

    public long cal(int x) {
        if (x < 0) {
            return 0;
        }
        return ((long) x * (x - 1)) / 2;
    }
}
```

### 💡 Approach 3: Enumeration/Combinatorics |✅With Images |🚶‍♂️Example Walkthrough [C++/Python/Java] — [`Solution2929_DistributeCandiesAmongChildrenIi_Approach3.java`](./Solution2929_DistributeCandiesAmongChildrenIi_Approach3.java)

#### 📝 Explanation

**🚀 Using Enumeration**

- We need to find number of ways of rearrangement such that `A + B + C = n`, where each A, B, C must be `<= limit`.
- As :

- So we just use a for loop from `[0, min(limit, n)]` to traverse through all the possible values that `B` could attain and check accordingly.
- If the candies left can be split into `A` and `C` then we need to find all possible ways to split them.
- So we need to count all the possible ways to pick `A` and `C` in the range :
    - $$max(0, (n - B) − limit) ≤ A ≤ min(limit, (n - B))$$
---
**💻 Implementation**

---
**💡 Using Combinatorics**

- This approach is just a bunch of maths for which you can check out the [editorial](https://leetcode.com/problems/distribute-candies-among-children-ii/editorial/?envType=daily-question&envId=2025-06-01) but you'd be better off **using that time** on solving some **other useful Leetcode problems** instead of solving **Mathcode**.
- The math here won't really teach you things useful for your interviews so i'll just **post some math problems below** you can try instead of understanding the combinatorics solution.
- I'll just post it here still though as $$O(1)$$ time looks cool haha!

---
**🤭 Fun Math Problems to Try Instead**

- [Bulb Switcher](https://leetcode.com/problems/bulb-switcher/description/?envType=problem-list-v2&envId=math)
- [Maximum Number of Consecutive Values You Can Make](https://leetcode.com/problems/maximum-number-of-consecutive-values-you-can-make/description/)
- [Angle Between Hands of a Clock](https://leetcode.com/problems/angle-between-hands-of-a-clock/description/)
- [Alice and Bob Playing Flower Game](https://leetcode.com/problems/alice-and-bob-playing-flower-game/description/)
- [Count of Matches in Tournament](https://leetcode.com/problems/count-of-matches-in-tournament/description/)
- [Minimum Number of Operations to Make Array Empty](https://leetcode.com/problems/minimum-number-of-operations-to-make-array-empty/description/)
- [Tuples with Same Product](https://leetcode.com/problems/tuple-with-same-product/description/)
---

_Explanation source: [original post](https://leetcode.com/problems/distribute-candies-among-children-ii/solutions/6800009/)_

```java
import java.util.*;

public class Solution2929_DistributeCandiesAmongChildrenIi_Approach3 {
    public long distributeCandies(int n, int limit) {
        long res = 0;
        for (int i = 0; i <= Math.min(limit, n); i++) {
            if (n - i <= 2 * limit)
                res += Math.min(n - i, limit) - Math.max(0, n - i - limit) + 1;
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2929_DistributeCandiesAmongChildrenIi_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2929_distribute_candies_among_children_ii/java/Solution2929_DistributeCandiesAmongChildrenIi_Approach1Test.java)
- [`Solution2929_DistributeCandiesAmongChildrenIi_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2929_distribute_candies_among_children_ii/java/Solution2929_DistributeCandiesAmongChildrenIi_Approach2Test.java)
- [`Solution2929_DistributeCandiesAmongChildrenIi_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2929_distribute_candies_among_children_ii/java/Solution2929_DistributeCandiesAmongChildrenIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
