<a id="top"></a>

[← Back to Design & Data Structures](../../README.md)

<div align="center">

# 🧩 #2612 — Minimum Reverse Operations

### *Design & Data Structures · Array, Hash Table, Breadth-First Search, Union-Find, Ordered Set*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2612** | 🔴 Hard | Array, Hash Table, Breadth-First Search, Union-Find, Ordered Set | [`Solution2612_MinimumReverseOperations.java`](./Solution2612_MinimumReverseOperations.java) | [Open Problem](https://leetcode.com/problems/minimum-reverse-operations/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer `n` and an integer `p` representing an array `arr` of length `n` where all elements are set to 0's, except position `p` which is set to 1. You are also given an integer array `banned` containing restricted positions. Perform the following operation on `arr`:

  * Reverse a **subarray** with size `k` if the single 1 is not set to a position in `banned`.



Return an integer array `answer` with `n` results where the `i^th` result is __ the **minimum** number of operations needed to bring the single 1 to position `i` in `arr`, or -1 if it is impossible.

**Example 1:**

**Input:** n = 4, p = 0, banned = [1,2], k = 4

**Output:** [0,-1,-1,1]

**Explanation:**

  * Initially 1 is placed at position 0 so the number of operations we need for position 0 is 0.
  * We can never place 1 on the banned positions, so the answer for positions 1 and 2 is -1.
  * Perform the operation of size 4 to reverse the whole array.
  * After a single operation 1 is at position 3 so the answer for position 3 is 1.



**Example 2:**

**Input:** n = 5, p = 0, banned = [2,4], k = 3

**Output:** [0,-1,-1,-1,-1]

**Explanation:**

  * Initially 1 is placed at position 0 so the number of operations we need for position 0 is 0.
  * We cannot perform the operation on the subarray positions `[0, 2]` because position 2 is in banned.
  * Because 1 cannot be set at position 2, it is impossible to set 1 at other positions in more operations.



**Example 3:**

**Input:** n = 4, p = 2, banned = [0,1,3], k = 1

**Output:** [-1,-1,0,-1]

**Explanation:**

Perform operations of size 1 and 1 never changes its position.

**Constraints:**

  * `1 <= n <= 10^5`
  * `0 <= p <= n - 1`
  * `0 <= banned.length <= n - 1`
  * `0 <= banned[i] <= n - 1`
  * `1 <= k <= n `
  * `banned[i] != p`
  * all values in `banned` are **unique**

---

## ☕ Java Solutions

### 💡 Approach 1: 🚀 [Java] Optimal O(N log N) BFS with Parity Split | Clean Explanation — [`Solution2612_MinimumReverseOperations.java`](./Solution2612_MinimumReverseOperations.java)

#### 📝 Explanation

**Intuition**

In a subarray of length $k$ containing index $i$, reversing maps index $i$ to:
$$j = 2L + k - 1 - i$$
where the subarray start index $L$ ranges from $\max(0, i - k + 1)$ to $\min(i, n - k)$.

Key insights:
1. **Invariant Parity**: Because $L$ increments by 1, $j$ increments by 2. Thus, all reachable destinations from $i$ in a single reverse operation have the exact same parity:
   $$j \equiv (i + k - 1) \pmod 2$$
2. **Continuous Range**: $j$ spans the continuous arithmetic progression $[j_{\min}, j_{\max}]$ with step 2.
3. **BFS Optimization**: Standard BFS checking every possible jump takes $\mathcal{O}(N \cdot K) = \mathcal{O}(N^2)$ (TLE). Since all edges have weight 1, the first time a node is visited gives its shortest distance. By splitting unvisited nodes into two balanced sets by parity (even and odd), we can fetch and remove only unvisited nodes in $\mathcal{O}(\log N)$ amortized time.

**Approach**

1. Populate two `TreeSet`s / `set`s (`unvisited[0]` for even indices, `unvisited[1]` for odd indices) with all non-banned indices (except $p$).
2. Start standard BFS queue from $p$ with $\text{dist}[p] = 0$.
3. At index $i$, calculate:
   - $L_{\min} = \max(0, i - k + 1)$
   - $L_{\max} = \min(i, n - k)$
   - $j_{\min} = 2L_{\min} + k - 1 - i$
   - $j_{\max} = 2L_{\max} + k - 1 - i$
4. Identify target parity: `target_parity = (i + k - 1) % 2`.
5. Using `set.ceiling(j_min)` / `set.lower_bound(j_min)`, iterate through all unvisited nodes in $[j_{\min}, j_{\max}]$, update their distances, enqueue them, and remove them from the set immediately so they are never visited again.

**Complexity**

- Time complexity: $$\mathcal{O}(N \log N)$$ — Each node is inserted into and removed from the balanced set at most once.
- Space complexity: $$\mathcal{O}(N)$$ — For the queue, distance array, and balanced sets.

**Comparison of All Approaches**

| Approach | Time Complexity | Space Complexity | Status |
| :--- | :--- | :--- | :--- |
| Brute Force BFS | $\mathcal{O}(N \cdot K)$ | $\mathcal{O}(N)$ | TLE ($\approx 10^{10}$ ops) |
| BFS + Parity TreeSet / Set | $\mathcal{O}(N \log N)$ | $\mathcal{O}(N)$ | **Accepted (~75ms)** |
| BFS + Parity DSU | $\mathcal{O}(N \alpha(N))$ | $\mathcal{O}(N)$ | **Accepted (~25ms)** |

**Java**

**Edge Cases**

- **$K = 1$:** Reversing length 1 does not change any index. Distance to $p$ is $0$, all others are $-1$.
- **All elements banned:** Filtered out initially, leaving sets empty.
- **Boundary elements ($i = 0, n - 1$):** Bound formulas accurately restrict window boundaries.

**Upvote CTA**

_Explanation source: [original post](https://leetcode.com/problems/minimum-reverse-operations/solutions/8507185/)_

```java
import java.util.*;

public class Solution2612_MinimumReverseOperations {
    public int[] minReverseOperations(int n, int p, int[] banned, int k) {
        int[] dist = new int[n];
        Arrays.fill(dist, -1);

        boolean[] isBanned = new boolean[n];
        for (int b : banned) {
            isBanned[b] = true;
        }

        TreeSet<Integer>[] unvisited = new TreeSet[2];
        unvisited[0] = new TreeSet<>();
        unvisited[1] = new TreeSet<>();

        for (int i = 0; i < n; i++) {
            if (i != p && !isBanned[i]) {
                unvisited[i % 2].add(i);
            }
        }

        Queue<Integer> queue = new ArrayDeque<>();
        queue.offer(p);
        dist[p] = 0;

        while (!queue.isEmpty()) {
            int i = queue.poll();

            int minL = Math.max(0, i - k + 1);
            int maxL = Math.min(i, n - k);

            int jMin = 2 * minL + k - 1 - i;
            int jMax = 2 * maxL + k - 1 - i;

            int targetParity = (i + k - 1) & 1;
            TreeSet<Integer> set = unvisited[targetParity];

            Integer next = set.ceiling(jMin);
            while (next != null && next <= jMax) {
                dist[next] = dist[i] + 1;
                queue.offer(next);
                set.remove(next);
                next = set.ceiling(jMin);
            }
        }

        return dist;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2612_MinimumReverseOperationsTest.java`](../../../../../../test/java/leetcode/design/lc_2612_minimum_reverse_operations/java/Solution2612_MinimumReverseOperationsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
