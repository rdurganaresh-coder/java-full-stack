<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3376 — Minimum Time to Break Locks I

### *Dynamic Programming · Array, Dynamic Programming, Backtracking, Bit Manipulation, Breadth-First Search, Bitmask*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3376** | 🟡 Medium | Array, Dynamic Programming, Backtracking, Bit Manipulation, Breadth-First Search, Bitmask | [`Solution3376_MinimumTimeToBreakLocksI.java`](./Solution3376_MinimumTimeToBreakLocksI.java) | [Open Problem](https://leetcode.com/problems/minimum-time-to-break-locks-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Bob is stuck in a dungeon and must break `n` locks, each requiring some amount of **energy** to break. The required energy for each lock is stored in an array called `strength` where `strength[i]` indicates the energy needed to break the `i^th` lock.

To break a lock, Bob uses a sword with the following characteristics:

  * The initial energy of the sword is 0.
  * The initial factor `x` by which the energy of the sword increases is 1.
  * Every minute, the energy of the sword increases by the current factor `x`.
  * To break the `i^th` lock, the energy of the sword must reach **at least** `strength[i]`.
  * After breaking a lock, the energy of the sword resets to 0, and the factor `x` increases by a given value `k`.



Your task is to determine the **minimum** time in minutes required for Bob to break all `n` locks and escape the dungeon.

Return the **minimum** time required for Bob to break all `n` locks.

**Example 1:**

**Input:** strength = [3,4,1], k = 1

**Output:** 4

**Explanation:**

Time | Energy | x | Action | Updated x  
---|---|---|---|---  
0 | 0 | 1 | Nothing | 1  
1 | 1 | 1 | Break 3^rd Lock | 2  
2 | 2 | 2 | Nothing | 2  
3 | 4 | 2 | Break 2^nd Lock | 3  
4 | 3 | 3 | Break 1^st Lock | 3  
  
The locks cannot be broken in less than 4 minutes; thus, the answer is 4.

**Example 2:**

**Input:** strength = [2,5,4], k = 2

**Output:** 5

**Explanation:**

Time | Energy | x | Action | Updated x  
---|---|---|---|---  
0 | 0 | 1 | Nothing | 1  
1 | 1 | 1 | Nothing | 1  
2 | 2 | 1 | Break 1^st Lock | 3  
3 | 3 | 3 | Nothing | 3  
4 | 6 | 3 | Break 2^n^d Lock | 5  
5 | 5 | 5 | Break 3^r^d Lock | 7  
  
The locks cannot be broken in less than 5 minutes; thus, the answer is 5.

**Constraints:**

  * `n == strength.length`
  * `1 <= n <= 8`
  * `1 <= k <= 10`
  * `1 <= strength[i] <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: 2ms Beats 100% | Hungarian Algo — [`Solution3376_MinimumTimeToBreakLocksI.java`](./Solution3376_MinimumTimeToBreakLocksI.java)

#### 📝 Explanation

**Complexity**

- Time complexity: $$O(n^3)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n^2)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-time-to-break-locks-i/solutions/7321492/)_

```java
import java.util.*;

public class Solution3376_MinimumTimeToBreakLocksI {
    public int findMinimumTime(List<Integer> strength, int k) {
        int n = strength.size();
        int[][] cost = new int[n + 1][n + 1];
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) cost[i + 1][j + 1] = (strength.get(i) + j * k) / (j * k + 1);
        }
        return hungarian(cost);
    }
    private int hungarian(int[][] cost) {
        int n = cost.length, m = cost[0].length;
        int[] u = new int[n], v = new int[m], p = new int[m], way = new int[m];
        for(int i = 1; i < n; i++) {
            p[0] = i;
            int j0 = 0;
            int[] min = new int[m];
            boolean[] seen = new boolean[m];
            Arrays.fill(min, Integer.MAX_VALUE);
            while(p[j0] != 0) {
                seen[j0] = true;
                int i0 = p[j0], current = Integer.MAX_VALUE, minCol = 0;
                for(int j = 1; j < m; j++) {
                    if(!seen[j]) {
                        int val = cost[i0][j] - u[i0] - v[j];
                        if(val < min[j]) {
                            min[j] = val;
                            way[j] = j0;
                        }
                        if(min[j] < current) {
                            current = min[j];
                            minCol = j;
                        }
                    }
                }
                for(int j = 0; j < m; j++) {
                    if(seen[j]) {
                        u[p[j]] += current;
                        v[j] -= current;
                    }else min[j] -= current;
                }
                j0 = minCol;
            }
            int temp = way[j0];
            p[j0] = p[temp];
            j0 = temp;
            while(j0 != 0) {
                temp = way[j0];
                p[j0] = p[temp];
                j0 = temp;
            }
        }
        return -v[0];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3376_MinimumTimeToBreakLocksITest.java`](../../../../../../test/java/leetcode/dp/lc_3376_minimum_time_to_break_locks_i/java/Solution3376_MinimumTimeToBreakLocksITest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
