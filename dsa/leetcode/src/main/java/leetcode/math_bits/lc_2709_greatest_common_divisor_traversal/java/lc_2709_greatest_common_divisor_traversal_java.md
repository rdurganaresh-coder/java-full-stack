<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2709 — Greatest Common Divisor Traversal

### *Bit Manipulation & Math · Array, Math, Union-Find, Number Theory, Prime Factorization, Euclidean Algorithm, Greatest Common Divisor*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2709** | 🔴 Hard | Array, Math, Union-Find, Number Theory, Prime Factorization, Euclidean Algorithm, Greatest Common Divisor | [`Solution2709_GreatestCommonDivisorTraversal.java`](./Solution2709_GreatestCommonDivisorTraversal.java) | [Open Problem](https://leetcode.com/problems/greatest-common-divisor-traversal/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`, and you are allowed to **traverse** between its indices. You can traverse between index `i` and index `j`, `i != j`, if and only if `gcd(nums[i], nums[j]) > 1`, where `gcd` is the **greatest common divisor**.

Your task is to determine if for **every pair** of indices `i` and `j` in nums, where `i < j`, there exists a **sequence of traversals** that can take us from `i` to `j`.

Return `true` _if it is possible to traverse between all such pairs of indices,__or_`false` _otherwise._

**Example 1:**
    
    
    **Input:** nums = [2,3,6]
    **Output:** true
    **Explanation:** In this example, there are 3 possible pairs of indices: (0, 1), (0, 2), and (1, 2).
    To go from index 0 to index 1, we can use the sequence of traversals 0 -> 2 -> 1, where we move from index 0 to index 2 because gcd(nums[0], nums[2]) = gcd(2, 6) = 2 > 1, and then move from index 2 to index 1 because gcd(nums[2], nums[1]) = gcd(6, 3) = 3 > 1.
    To go from index 0 to index 2, we can just go directly because gcd(nums[0], nums[2]) = gcd(2, 6) = 2 > 1. Likewise, to go from index 1 to index 2, we can just go directly because gcd(nums[1], nums[2]) = gcd(3, 6) = 3 > 1.
    

**Example 2:**
    
    
    **Input:** nums = [3,9,5]
    **Output:** false
    **Explanation:** No sequence of traversals can take us from index 0 to index 2 in this example. So, we return false.
    

**Example 3:**
    
    
    **Input:** nums = [4,3,12,8]
    **Output:** true
    **Explanation:** There are 6 possible pairs of indices to traverse between: (0, 1), (0, 2), (0, 3), (1, 2), (1, 3), and (2, 3). A valid sequence of traversals exists for each pair, so we return true.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2709_GreatestCommonDivisorTraversal.java`](./Solution2709_GreatestCommonDivisorTraversal.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**DO GIVE IT A LIKE IF THAT WAS HELPFUL\uD83E\uDEE1\uD83D\uDC47**

---

---

**Approaches**

(Also explained in the code)

1. **Prime Factor Mapping:** The solution constructs two mappings: prime2index maps each prime factor to the indices of elements in the array that have that prime factor, and index2prime maps each element index to its prime factors.

1. **DFS Traversal:** It performs a Depth-First Search (DFS) traversal starting from index 0. During the traversal, it tracks visited indices and prime factors to ensure that all pairs can be traversed.

1. **Handling Common Prime Factors:** For each element in the array, it iterates through its prime factors and updates the mappings accordingly. This step ensures that elements sharing common prime factors are correctly mapped.

1. **DFS to Find Connectivity:** The DFS function recursively explores elements connected by sharing common prime factors. It marks visited indices and prime factors to ensure all connected elements are visited.

1. **Final Check:** After DFS traversal, it checks if all indices have been visited. If any index remains unvisited, it returns false, indicating that not all pairs can be traversed. Otherwise, it returns true.

**Complexity**

- Time complexity:
   $$O(n\u221Am)$$

- Space complexity:
   $$O(n+m)$$

**DO GIVE IT A LIKE IF THAT WAS HELPFUL\uD83E\uDEE1\uD83D\uDC47**

---
---

---

_Explanation source: [original post](https://leetcode.com/problems/greatest-common-divisor-traversal/solutions/4778375/)_

```java
import java.util.*;

public class Solution2709_GreatestCommonDivisorTraversal {

    public boolean canTraverseAllPairs(int[] nums) {
        int MAX = 100000;
        int N = nums.length;
        boolean[] has = new boolean[MAX + 1];
        for (int x : nums) {
            has[x] = true;
        }

        // edge cases
        if (N == 1) {
            return true;
        }
        if (has[1]) {
            return false;
        }

        // the general solution
        int[] sieve = new int[MAX + 1];
        for (int d = 2; d <= MAX; d++) {
            if (sieve[d] == 0) {
                for (int v = d; v <= MAX; v += d) {
                    sieve[v] = d;
                }
            }
        }

        DSU union = new DSU(2 * MAX + 1);
        for (int x : nums) {
            int val = x;
            while (val > 1) {
                int prime = sieve[val];
                int root = prime + MAX;
                if (union.find(root) != union.find(x)) {
                    union.merge(root, x);
                }
                while (val % prime == 0) {
                    val /= prime;
                }
            }
        }

        int cnt = 0;
        for (int i = 2; i <= MAX; i++) {
            if (has[i] && union.find(i) == i) {
                cnt++;
            }
        }
        return cnt == 1;
    }
}

class DSU {

    public int[] dsu;
    public int[] size;

    public DSU(int N) {
        dsu = new int[N + 1];
        size = new int[N + 1];
        for (int i = 0; i <= N; i++) {
            dsu[i] = i;
            size[i] = 1;
        }
    }

    public int find(int x) {
        return dsu[x] == x ? x : (dsu[x] = find(dsu[x]));
    }

    public void merge(int x, int y) {
        int fx = find(x);
        int fy = find(y);
        if (fx == fy) {
            return;
        }
        if (size[fx] > size[fy]) {
            int temp = fx;
            fx = fy;
            fy = temp;
        }
        dsu[fx] = fy;
        size[fy] += size[fx];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2709_GreatestCommonDivisorTraversalTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2709_greatest_common_divisor_traversal/java/Solution2709_GreatestCommonDivisorTraversalTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
