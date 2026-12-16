<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #440 — K-th Smallest in Lexicographical Order

### *Trees & Tries · Trie*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#440** | 🔴 Hard | Trie | [`Solution0440_KThSmallestInLexicographicalOrder_Approach1.java`](./Solution0440_KThSmallestInLexicographicalOrder_Approach1.java) · [`Solution0440_KThSmallestInLexicographicalOrder_Approach2.java`](./Solution0440_KThSmallestInLexicographicalOrder_Approach2.java) · [`Solution0440_KThSmallestInLexicographicalOrder_Approach3.java`](./Solution0440_KThSmallestInLexicographicalOrder_Approach3.java) | [Open Problem](https://leetcode.com/problems/k-th-smallest-in-lexicographical-order/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two integers `n` and `k`, return _the_ `k^th` _lexicographically smallest integer in the range_ `[1, n]`.

**Example 1:**
    
    
    **Input:** n = 13, k = 2
    **Output:** 10
    **Explanation:** The lexicographical order is [1, 10, 11, 12, 13, 2, 3, 4, 5, 6, 7, 8, 9], so the second smallest number is 10.
    

**Example 2:**
    
    
    **Input:** n = 1, k = 1
    **Output:** 1
    

**Constraints:**

  * `1 <= k <= n <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0440_KThSmallestInLexicographicalOrder_Approach1.java`](./Solution0440_KThSmallestInLexicographicalOrder_Approach1.java)

```java
import java.util.*;

public class Solution0440_KThSmallestInLexicographicalOrder_Approach1 {

    public int findKthNumber(int n, int k) {
        int curr = 1;
        k--;

        while (k > 0) {
            int step = countSteps(n, curr, curr + 1);
            // If the steps are less than or equal to k, we skip this prefix's subtree
            if (step <= k) {
                // Move to the next prefix and decrease k by the number of steps we skip
                curr++;
                k -= step;
            } else {
                // Move to the next level of the tree and decrement k by 1
                curr *= 10;
                k--;
            }
        }

        return curr;
    }

    // To count how many numbers exist between prefix1 and prefix2
    private int countSteps(int n, long prefix1, long prefix2) {
        int steps = 0;
        while (prefix1 <= n) {
            steps += Math.min(n + 1, prefix2) - prefix1;
            prefix1 *= 10;
            prefix2 *= 10;
        }
        return steps;
    }
}
```

### 💡 Approach 2: 100% beat ||🔍Count children ✂️skip branches 🚀| O((log n)²) | Well explained using sparse tree🌲✨ — [`Solution0440_KThSmallestInLexicographicalOrder_Approach2.java`](./Solution0440_KThSmallestInLexicographicalOrder_Approach2.java)

#### 📝 Explanation

---

**1. 📝 Problem Understanding**

**Rephrase:** Given integers **n** and **k**, list all numbers from **1** to **n** in *lexicographical* (dictionary) order, then return the **kᵗʰ** number in that list.

* **Input:** `n` (upper bound), `k` (target index)
* **Output:** The integer at position `k` when \[`1`, `2`, …, `n`] are sorted lexicographically.

---

**2. 💡 Intuition (WHY i thought this)**

* **Brute Force:** Generate all numbers `[1..n]`, convert to strings, sort ⇒ **O(n log n)**, impossible for `n` up to 10⁹.
* **Key Insight:** The lexicographical sequence corresponds to a **10-ary prefix tree** (Trie) of numbers. Each node `x` has children `x0, x1, …, x9` (if ≤ n).
* We can **count** how many nodes are in each subtree and **skip** entire subtrees when their size < k, jumping quickly to the target.

---
**3. 🧠 Logic Breakdown (HOW i thought this)**

1. **Prefix modeling:** Use `current` to track the current prefix; start at `0` (virtual root).
2. **Sibling iteration:** For each candidate prefix `i` from `max(current,1)` to `current+9`:

   * Compute **subtree size** `count = numOfChildren(i, i+1, n)`.
   * **If** `count < k`, skip entire subtree ⇒ `k -= count`.
   * **Else**, we know the target lies in this subtree:

     1. Consume the node `i` itself ⇒ `k -= 1`.
     2. Recurse with **prefix** `i * 10`.
3. **Base case:** When `k == 0`, we have consumed exactly the target node ⇒ return `current / 10`.

---

**🔄 Recursive Subtree Size Calculation**

To compute the number of children from a prefix `curr` to `next` (exclusive), we do:

Think of this as zooming **one level deeper** in the trie:

---

**📏 Example: Counting Nodes from 1 to 176**

Let’s walk through `numOfChildren(1, 2, 176)` recursively:

---

**🌲 Tree Illustration with Skipping**

Let’s say `n = 176`, `k = 70`.
We start at the root and simulate a **10-ary tree traversal**:

---

**🔄 Recursive Visualization of `numOfChildren`**

For any node `x`, the child count is built like this:

And for `numOfChildren(x, x+1, n)` we do:

* Count `[x, x+1)` at current level
* Then call `numOfChildren(x*10, (x+1)*10, n)` to include children

This creates a **deepening recursion** like:

Total = `1 + 10 + 77 = 88`

---

**4. 🛠️ Code Walkthrough (WHAT this code does)**

* **`numOfChildren`** counts nodes between two sibling prefixes (`curr` to `next`) across all deeper levels.
* **`solve`** picks the correct branch by comparing `k` to subtree sizes, descending or skipping as needed.

---

**5. 🔍 Example Walkthrough (n = 176, k = 70)**

**Sparse 10-ary Tree Sketch (partial)**

**Step-by-Step**

1. **At root** (`current=0`, k=70):

   * Prefix `1`: subtree size = 88 ≥ 70 ⇒ descend
   * Consume `[1]` ⇒ k=69, `current=10`

2. **Under** 1 (`current=10`, k=69):

   * `10`: size=11 ⇒ skip ⇒ k=58
   * `11`: size=11 ⇒ skip ⇒ k=47
   * `12`: size=11 ⇒ skip ⇒ k=36
   * `13`: size=11 ⇒ skip ⇒ k=25
   * `14`: size=11 ⇒ skip ⇒ k=14
   * `15`: size=11 ⇒ skip ⇒ k=3
   * `16`: size=11 ≥ 3 ⇒ descend
   * Consume `[16]` ⇒ k=2, `current=160`

3. **Under** **`16`** (`current=160`, k=2):

   * `160`: size=1 ⇒ skip ⇒ k=1
   * `161`: size=1 ≥ 1 ⇒ descend
   * Consume `[161]` ⇒ k=0 ⇒ **Result = 161**

---

---

**6. ⏱️ Time & Space Complexity**

* **Time Complexity:** Each level checks up to 10 children and each `numOfChildren` runs in O(log₁₀n) depth ⇒ **O((log n)²)**.
* **Space Complexity:** Recursion stack depth = number of digits in `n` ⇒ **O(log n)**.

---

_Explanation source: [original post](https://leetcode.com/problems/k-th-smallest-in-lexicographical-order/solutions/6825168/)_

```java
import java.util.*;

public class Solution0440_KThSmallestInLexicographicalOrder_Approach2 {
    // Entry point
    static public int findKthNumber(int n, int K) {
        long k = K;                    // Use long to avoid overflow
        return solve(0, n, k);        // Start DFS from prefix 0
    }
    
    // Recursive solver
    static int solve(long current, long n, long k) {
        if (k == 0)
            return (int)(current / 10); // Found the kᵗʰ number
    
        // Try each next digit under this prefix
        for (long i = Math.max(current, 1); i < current + 10; i++) {
            long count = numOfChildren(i, i + 1, n);
            if (count >= k) {
                // Descend: consume node i => k-1
                return solve(i * 10, n, k - 1);
            }
            // Skip entire subtree of i
            k -= count;
        }
        return -1;  // Guard, never reached
    }
    
    // Count how many numbers start with prefixes in [curr, next)
    static long numOfChildren(long curr, long next, long n) {
        if (next > n) {
            if (curr > n) return 0;
            // Partial block: [curr … n]
            return n - curr + 1;
        }
        // Full block at this level + deeper blocks
        return (next - curr)
             + numOfChildren(curr * 10, next * 10, n);
    }
}
```

### 💡 Approach 3: CPP / JAVA / PYTHON ||🫅TRIE ||👍100% BEATS ||😊EASY TO UNDERSTAND — [`Solution0440_KThSmallestInLexicographicalOrder_Approach3.java`](./Solution0440_KThSmallestInLexicographicalOrder_Approach3.java)

#### 📝 Explanation

**🫅FOR CPP🫅**

**Intuition**

The task is to find the `k`-th smallest number in the **lexicographical (dictionary) order** from `1` to `n`.

Naively generating all numbers and sorting them lexicographically would take $$O(n \log n)$$ time and is inefficient for large `n` (up to $$10^9$$).

We can treat the lexicographical order as a **prefix tree (Trie)**:
- Each number is a node, and adding a digit forms children (e.g., `1 → 10 → 100`, etc.).
- We can simulate a preorder traversal over this tree.

---
**Approach**

The key is to efficiently count how many numbers exist in the subtree rooted at a given prefix.

**Main steps**

1. Start at prefix `num = 1` (the smallest number).
2. At each step, compute how many numbers exist between `num` and `num + 1` lexicographically using the `check()` function.
3. If the number of elements in this subtree is less than `k`, skip it by incrementing `num` and reducing `k` accordingly.
4. Otherwise, go deeper into the tree by multiplying `num` by 10 (i.e., move to the next lexicographical child).
5. Repeat until `k` steps are taken.

**`check(a, b, n)` function**

- Computes how many numbers lie in the lexicographical range `[a, b)` with an upper limit of `n`.

---
**Complexity**

- **Time complexity**:
  $$O(\log^2 n)$$
  - For each digit level, we may go up to $$\log n$$ levels deep.
  - Each `check()` call takes up to $$\log n$$ time to simulate depth traversal.

- **Space complexity**:
  $$O(1)$$
  - No additional data structures are used except variables.

---
**🫅FOR JAVA🫅**

**Intuition**

We want to find the k-th smallest number in lexicographical order from `1` to `n`.

A naive approach would be to generate all numbers, convert them to strings, sort, and return the k-th — but this is inefficient for large `n` (up to 10⁹).

Instead, we treat the numbers as forming a **10-ary prefix tree (Trie)**, where:
- Each node represents a prefix.
- For example: `1 → 10 → 100` and so on.

We can then simulate a **preorder traversal** on this tree.

---
**Approach**

We start at `curr = 1`, the first number in lexicographical order. Then we simulate moving through the tree:

- At each node `curr`, we compute how many numbers lie in its subtree using a helper function `getCount(prefix, n)`.
- If the count is less than or equal to `k`, skip the whole subtree (`curr++`, go to the next sibling).
- If the count is more than `k`, go deeper in the tree (`curr *= 10`, go to first child).
- Decrease `k` accordingly until we reach the `k-th` number.

**`getCount(prefix, n)`**

Counts the number of integers in the subtree rooted at `prefix` that are ≤ `n`.

---
**Complexity**

- **Time complexity**:
  $$O(\log^2 n)$$
  - Each digit level involves $$O(\log n)$$ operations.
  - The depth of the tree is $$O(\log n)$$.

- **Space complexity**:
  $$O(1)$$
  - Only a constant number of variables are used.

---
**🫅FOR PYTHON🫅**

**Intuition**

To find the k-th smallest number in lexicographical order from 1 to n, we can’t afford to generate all numbers and sort them due to the large constraints (`n` can be up to 10⁹).

Instead, we visualize numbers as a **prefix tree (Trie)** where:
- Each node is a number prefix.
- From node `1`, you can go to `10`, `11`, ..., `19`, then to `100`, `101`, etc.
- The traversal of this tree in **preorder** gives us the lexicographical order.

---
**Approach**

We simulate this preorder traversal by calculating how many numbers fall under a given prefix.

**Steps**

1. Start with `curr = 1`, the first number.
2. Use a helper function `get_count(prefix, n)` to determine how many numbers are under the subtree rooted at `prefix`.
3. If `count <= k`, we skip this entire subtree by moving to the next sibling (`curr += 1`) and decrement `k` by `count`.
4. If `count > k`, we go deeper in the subtree (`curr *= 10`) and decrement `k` by 1 (for the current prefix itself).
5. Repeat until `k == 0`.

**Helper Function - `get_count(prefix, n)`**

Counts how many numbers between `prefix` and `prefix+1` (i.e., in lexicographic order) are less than or equal to `n`.

---
**Complexity**

- **Time complexity**:
  $$O(\log^2 n)$$
  - At most $$\log n$$ levels deep.
  - Each level may involve a logarithmic scan.

- **Space complexity**:
  $$O(1)$$
  - Only a few variables are used.

---

_Explanation source: [original post](https://leetcode.com/problems/k-th-smallest-in-lexicographical-order/solutions/6824729/)_

```java
import java.util.*;

public class Solution0440_KThSmallestInLexicographicalOrder_Approach3 {
    public int findKthNumber(int n, int k) {
        long curr = 1;
        k -= 1; // we already include 1 in our result

        while (k > 0) {
            long count = getCount(curr, n);
            if (count <= k) {
                // skip current prefix subtree
                curr++;
                k -= count;
            } else {
                // go deeper in the tree
                curr *= 10;
                k -= 1;
            }
        }
        return (int) curr;
    }

    private long getCount(long prefix, long n) {
        long count = 0;
        long current = prefix;
        long next = prefix + 1;

        while (current <= n) {
            count += Math.min(n + 1, next) - current;
            current *= 10;
            next *= 10;
        }
        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0440_KThSmallestInLexicographicalOrder_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0440_k_th_smallest_in_lexicographical_order/java/Solution0440_KThSmallestInLexicographicalOrder_Approach1Test.java)
- [`Solution0440_KThSmallestInLexicographicalOrder_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0440_k_th_smallest_in_lexicographical_order/java/Solution0440_KThSmallestInLexicographicalOrder_Approach2Test.java)
- [`Solution0440_KThSmallestInLexicographicalOrder_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_0440_k_th_smallest_in_lexicographical_order/java/Solution0440_KThSmallestInLexicographicalOrder_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
