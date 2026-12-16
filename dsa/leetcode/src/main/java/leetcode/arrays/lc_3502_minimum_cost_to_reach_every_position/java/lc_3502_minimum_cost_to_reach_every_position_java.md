<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3502 — Minimum Cost to Reach Every Position

### *Arrays, Hashing & Greedy · Array*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3502** | 🟢 Easy | Array | [`Solution3502_MinimumCostToReachEveryPosition_Approach1.java`](./Solution3502_MinimumCostToReachEveryPosition_Approach1.java) · [`Solution3502_MinimumCostToReachEveryPosition_Approach2.java`](./Solution3502_MinimumCostToReachEveryPosition_Approach2.java) · [`Solution3502_MinimumCostToReachEveryPosition_Approach3.java`](./Solution3502_MinimumCostToReachEveryPosition_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-cost-to-reach-every-position/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `cost` of size `n`. You are currently at position `n` (at the end of the line) in a line of `n + 1` people (numbered from 0 to `n`).

You wish to move forward in the line, but each person in front of you charges a specific amount to **swap** places. The cost to swap with person `i` is given by `cost[i]`.

You are allowed to swap places with people as follows:

  * If they are in front of you, you **must** pay them `cost[i]` to swap with them.
  * If they are behind you, they can swap with you for free.



Return an array `answer` of size `n`, where `answer[i]` is the **minimum** total cost to reach each position `i` in the line.

**Example 1:**

**Input:** cost = [5,3,4,1,3,2]

**Output:** [5,3,3,1,1,1]

**Explanation:**

We can get to each position in the following way:

  * `i = 0`. We can swap with person 0 for a cost of 5.
  * `i = 1`. We can swap with person 1 for a cost of 3.
  * `i = 2`. We can swap with person 1 for a cost of 3, then swap with person 2 for free.
  * `i = 3`. We can swap with person 3 for a cost of 1.
  * `i = 4`. We can swap with person 3 for a cost of 1, then swap with person 4 for free.
  * `i = 5`. We can swap with person 3 for a cost of 1, then swap with person 5 for free.



**Example 2:**

**Input:** cost = [1,2,4,6,7]

**Output:** [1,1,1,1,1]

**Explanation:**

We can swap with person 0 for a cost of 1, then we will be able to reach any position `i` for free.

**Constraints:**

  * `1 <= n == cost.length <= 100`
  * `1 <= cost[i] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Python3 || 1 line, accumulate ||  T/S: 99% / 97% — [`Solution3502_MinimumCostToReachEveryPosition_Approach1.java`](./Solution3502_MinimumCostToReachEveryPosition_Approach1.java)

#### 📝 Explanation

The problem is is equivalent to this problem: *For each element in cost, determine the minimum value in costs preceding that element.*

[https://leetcode.com/problems/minimum-cost-to-reach-every-position/submissions/1594582551/](https://leetcode.com/problems/minimum-cost-to-reach-every-position/submissions/1594582551/)

I could be wrong, but I think that time complexity is *O*(*N*) and space complexity is *O*(*N*), in which *N* ~ `len(cost)`.

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-to-reach-every-position/solutions/6594544/)_

```java
import java.util.*;

public class Solution3502_MinimumCostToReachEveryPosition_Approach1 {
    public int[] minCosts(int[] cost) {

        int[] res = new int[cost.length];
        
        for (int i = 0; i < res.length; i++) 
            res[i] = Math.min(i > 0 ? res[i - 1] : Integer.MAX_VALUE, cost[i]);
        return res;}
}
```

### 💡 Approach 2: ⌚【2-liner】🚀💻✅BEATS 100%⌛⚡[C++/Java/Py3/JS]🍨| EASY n CLEAN EXPLANATION⭕💌 — [`Solution3502_MinimumCostToReachEveryPosition_Approach2.java`](./Solution3502_MinimumCostToReachEveryPosition_Approach2.java)

#### 📝 Explanation

**Intuition**

The problem requires computing the minimum cost up to each index in the given `cost` array. Essentially, for each index `i`, we need to find the minimum value among all elements from the start to `i`.
To achieve this efficiently, we maintain a running minimum while iterating over the array.

**Approach**

1. Initialize an answer array `ans[]` of the same size as `cost[]`.
2. Iterate over each index `i` in `cost[]`.
3. For each index `i`, compute `ans[i]` as the minimum of:
   - The previous minimum stored in `ans[i-1]` (if `i > 0`).
   - The current `cost[i]`.
4. The first element `ans[0]` is simply `cost[0]` because there's no previous element to compare with.
5. Return the resulting `ans[]`, which contains the minimum cost up to each index.

**Complexity**

- **Time Complexity:** `O(n)`, as we traverse the `cost` array once.
- **Space Complexity:** `O(n)`, since we use an additional array of the same size as `cost`.

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-to-reach-every-position/solutions/6599254/)_

```java
import java.util.*;

public class Solution3502_MinimumCostToReachEveryPosition_Approach2 {
    public int[] minCosts(int[] cost) {
        int[] ans = new int[cost.length];
        for (int i = 0; i < ans.length; i++) 
            ans[i] = Math.min(i > 0 ? ans[i - 1] : Integer.MAX_VALUE, cost[i]);
        return ans;
    }
}
```

### 💡 Approach 3: 100% Beats || Simple Code — [`Solution3502_MinimumCostToReachEveryPosition_Approach3.java`](./Solution3502_MinimumCostToReachEveryPosition_Approach3.java)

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

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-to-reach-every-position/solutions/6633140/)_

```java
import java.util.*;

public class Solution3502_MinimumCostToReachEveryPosition_Approach3 {
    public int[] minCosts(int[] cost) {
        int prev = cost[0];
        for(int i = 1; i < cost.length; i++) {
            if(cost[i] > prev) cost[i] = prev;
            else prev = cost[i]; 
        } 

        return cost;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3502_MinimumCostToReachEveryPosition_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_3502_minimum_cost_to_reach_every_position/java/Solution3502_MinimumCostToReachEveryPosition_Approach1Test.java)
- [`Solution3502_MinimumCostToReachEveryPosition_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_3502_minimum_cost_to_reach_every_position/java/Solution3502_MinimumCostToReachEveryPosition_Approach2Test.java)
- [`Solution3502_MinimumCostToReachEveryPosition_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_3502_minimum_cost_to_reach_every_position/java/Solution3502_MinimumCostToReachEveryPosition_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
