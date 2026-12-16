<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #2498 — Frog Jump II

### *Binary Search · Array, Binary Search, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2498** | 🟡 Medium | Array, Binary Search, Greedy | [`Solution2498_FrogJumpIi.java`](./Solution2498_FrogJumpIi.java) | [Open Problem](https://leetcode.com/problems/frog-jump-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `stones` sorted in **strictly increasing order** representing the positions of stones in a river.

A frog, initially on the first stone, wants to travel to the last stone and then return to the first stone. However, it can jump to any stone **at most once**.

The **length** of a jump is the absolute difference between the position of the stone the frog is currently on and the position of the stone to which the frog jumps.

  * More formally, if the frog is at `stones[i]` and is jumping to `stones[j]`, the length of the jump is `|stones[i] - stones[j]|`.



The **cost** of a path is the **maximum length of a jump** among all jumps in the path.

Return _the**minimum** cost of a path for the frog_.

**Example 1:**

![](./images/lc_2498_frog_jump_ii_img1.png)
    
    
    **Input:** stones = [0,2,5,6,7]
    **Output:** 5
    **Explanation:** The above figure represents one of the optimal paths the frog can take.
    The cost of this path is 5, which is the maximum length of a jump.
    Since it is not possible to achieve a cost of less than 5, we return it.
    

**Example 2:**

![](./images/lc_2498_frog_jump_ii_img2.png)
    
    
    **Input:** stones = [0,3,9]
    **Output:** 9
    **Explanation:** 
    The frog can jump directly to the last stone and come back to the first stone. 
    In this case, the length of each jump will be 9. The cost for the path will be max(9, 9) = 9.
    It can be shown that this is the minimum achievable cost.
    

**Constraints:**

  * `2 <= stones.length <= 10^5`
  * `0 <= stones[i] <= 10^9`
  * `stones[0] == 0`
  * `stones` is sorted in a strictly increasing order.

---

## ☕ Java Solutions

### 💡 Approach 1: Trust Me Intuition Finally Clicks (Greedy Skip-One) — [`Solution2498_FrogJumpIi.java`](./Solution2498_FrogJumpIi.java)

#### 📝 Explanation

**Intuition**

I got confused on this too at first, so here is the exact mental model that made it click for me.

The frog must complete a **round trip**: go to last stone and come back. Cost is **not** `min(forward, return)`. Cost is the **single largest jump across both directions combined** (the bottleneck jump).

If we use all stones on the forward path, forward jumps look small, but return path becomes terrible (almost direct long jump), so bottleneck becomes huge. To balance both directions, we should **alternate stones**: one set for going forward, the skipped set for coming back.

That creates a pattern where important gaps are between stones two indices apart: `stones[i] - stones[i-2]`. The answer is the maximum of these gaps.

**Approach**

1. Think in two paths, not one:
- Outward path uses alternating stones (example: indices `0, 2, 4, ...`).
- Return path uses remaining stones (example: indices `..., 5, 3, 1, 0`).

2. Why this is good:
- It avoids wasting all small gaps in only one direction.
- It balances jump difficulty in both directions.
- Balanced bottleneck is smaller than one-direction-easy / one-direction-horrible strategy.

3. What gap should we measure?
- In this alternating layout, consecutive visited stones differ by 2 in index.
- So candidate jump lengths are `stones[i] - stones[i-2]`.

4. Final answer:
- Take max of all those skip-one gaps.
- Also include first jump base (`stones[1] - stones[0]`) for completeness.

Quick example: `stones = [0, 3, 5, 9, 10]`
- Skip-one gaps:
- `stones[2]-stones[0] = 5`
- `stones[3]-stones[1] = 6`
- `stones[4]-stones[2] = 5`
- Max is `6`, so minimum possible trip cost is `6`.

**Complexity**

- **Time complexity**: `O(n)` — one linear scan.
- **Space complexity**: `O(1)` — no extra data structure.

**Additional notes (optional)**

- Common confusion:
- We are minimizing `max(all jumps in full round trip)`, not minimizing forward path alone.

_Explanation source: [original post](https://leetcode.com/problems/frog-jump-ii/solutions/7772397/)_

```java
import java.util.*;

public class Solution2498_FrogJumpIi {
    public int maxJump(int[] stones) {
        // First possible jump contributes to max.
        int ans = stones[1] - stones[0];

        // Check all skip-one gaps.
        for (int i = 2; i < stones.length; i++) {
            ans = Math.max(ans, stones[i] - stones[i - 2]);
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2498_FrogJumpIiTest.java`](../../../../../../test/java/leetcode/binary_search/lc_2498_frog_jump_ii/java/Solution2498_FrogJumpIiTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
