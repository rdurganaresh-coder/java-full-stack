<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1569 — Number of Ways to Reorder Array to Get Same BST

### *Trees & Tries · Array, Math, Divide and Conquer, Dynamic Programming, Tree, Union-Find, Binary Search Tree, Memoization, Combinatorics, Binary Tree, Fermat's Little Theorem*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1569** | 🔴 Hard | Array, Math, Divide and Conquer, Dynamic Programming, Tree, Union-Find, Binary Search Tree, Memoization, Combinatorics, Binary Tree, Fermat's Little Theorem | [`Solution1569_NumberOfWaysToReorderArrayToGetSameBst_Approach1.java`](./Solution1569_NumberOfWaysToReorderArrayToGetSameBst_Approach1.java) · [`Solution1569_NumberOfWaysToReorderArrayToGetSameBst_Approach2.java`](./Solution1569_NumberOfWaysToReorderArrayToGetSameBst_Approach2.java) · [`Solution1569_NumberOfWaysToReorderArrayToGetSameBst_Approach3.java`](./Solution1569_NumberOfWaysToReorderArrayToGetSameBst_Approach3.java) | [Open Problem](https://leetcode.com/problems/number-of-ways-to-reorder-array-to-get-same-bst/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array `nums` that represents a permutation of integers from `1` to `n`. We are going to construct a binary search tree (BST) by inserting the elements of `nums` in order into an initially empty BST. Find the number of different ways to reorder `nums` so that the constructed BST is identical to that formed from the original array `nums`.

  * For example, given `nums = [2,1,3]`, we will have 2 as the root, 1 as a left child, and 3 as a right child. The array `[2,3,1]` also yields the same BST but `[3,2,1]` yields a different BST.



Return _the number of ways to reorder_ `nums` _such that the BST formed is identical to the original BST formed from_ `nums`.

Since the answer may be very large, **return it modulo**`10^9 + 7`.

**Example 1:**

![](./images/lc_1569_number_of_ways_to_reorder_array_to_get_same_bst_img1.png)
    
    
    **Input:** nums = [2,1,3]
    **Output:** 1
    **Explanation:** We can reorder nums to be [2,3,1] which will yield the same BST. There are no other ways to reorder nums which will yield the same BST.
    

**Example 2:**

![](./images/lc_1569_number_of_ways_to_reorder_array_to_get_same_bst_img2.png)
    
    
    **Input:** nums = [3,4,5,1,2]
    **Output:** 5
    **Explanation:** The following 5 arrays will yield the same BST: 
    [3,1,2,4,5]
    [3,1,4,2,5]
    [3,1,4,5,2]
    [3,4,1,2,5]
    [3,4,1,5,2]
    

**Example 3:**

![](./images/lc_1569_number_of_ways_to_reorder_array_to_get_same_bst_img3.png)
    
    
    **Input:** nums = [1,2,3]
    **Output:** 0
    **Explanation:** There are no other orderings of nums that will yield the same BST.
    

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `1 <= nums[i] <= nums.length`
  * All integers in `nums` are **distinct**.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1569_NumberOfWaysToReorderArrayToGetSameBst_Approach1.java`](./Solution1569_NumberOfWaysToReorderArrayToGetSameBst_Approach1.java)

```java
import java.util.*;

public class Solution1569_NumberOfWaysToReorderArrayToGetSameBst_Approach1 {
    private long mod = (long)1e9 + 7;
    private long[][] table;

    public int numOfWays(int[] nums) {
        int m = nums.length;
        
        // Table of Pascal's triangle
        table = new long[m][m];
        for (int i = 0; i < m; ++i) {
            table[i][0] = table[i][i] = 1;
        }
        for (int i = 2; i < m; i++) {
            for (int j = 1; j < i; j++) {
                table[i][j] = (table[i - 1][j - 1] + table[i - 1][j]) % mod;
            }
        }
        List<Integer> arrList = Arrays.stream(nums).boxed().collect(Collectors.toList());
        return (int)((dfs(arrList) - 1) % mod);
    }

    private long dfs(List<Integer> nums) {
        int m = nums.size();
        if (m < 3) {
            return 1;
        }

        List<Integer> leftNodes = new ArrayList<>();
        List<Integer> rightNodes = new ArrayList<>();
        for (int i = 1; i < m; ++i) {
            if (nums.get(i) < nums.get(0)) {
                leftNodes.add(nums.get(i));
            } else {
                rightNodes.add(nums.get(i));
            }
        }
        long leftWays = dfs(leftNodes) % mod;
        long rightWays = dfs(rightNodes) % mod;

        return (((leftWays * rightWays) % mod) * table[m - 1][leftNodes.size()]) % mod;
    }
}
```

### 💡 Approach 2: ✅ Shuffle Two Piles | Walls + Monotonic Stack | O(n) Explained | Beats 100% — [`Solution1569_NumberOfWaysToReorderArrayToGetSameBst_Approach2.java`](./Solution1569_NumberOfWaysToReorderArrayToGetSameBst_Approach2.java)

#### 📝 Explanation

**Intuition**

**Two piles of cards.** The first value becomes the root. Smaller values always turn left, larger ones turn right, and a left value is never compared with a right one. So a good order is the root first, then a good left order and a good right order shuffled together like two piles of cards, each pile keeping its own order. Choosing which of the $L + R$ spots after the root go to the left pile gives $\binom{L+R}{L}$ shuffles.

**Each subtree is a range between two walls.** At the top, the walls are  and . Going left from a root  narrows them to , and going right narrows them to . Inside a range, the root is the value that was inserted first:

The answer is , because the original order doesn't count. This version is $O(n^2)$, but it already holds the whole idea.

**The product collapses.** Write the binomial with factorials and divide both sides by $size!$:

$$\frac{ways(T)}{size(T)!} = \frac{ways(L)}{L!} \cdot \frac{ways(R)}{R!} \cdot \frac{1}{size(T)}$$

So $ways = \dfrac{n!}{\prod_v size(v)}$, where  is the size of 's range. In words: a random order works when every value comes first in its own subtree, and that's a $1$ in $size$ chance for each value.

Example:
- : root , size $5$
- : root , size $2$
- : root , size $1$
- : root , size $2$
- : root , size $1$

$\dfrac{5!}{5 \cdot 2 \cdot 1 \cdot 2 \cdot 1} = 6$, so the answer is $6 - 1 = 5$ ✅

**Approach: Walls + Monotonic Stack | O(n)**

The recursion makes one call per value . In that call  is the first-inserted value of its range, and the walls are the nearest values on each side that were inserted **before** . One pass finds the walls of every value:
1. Save each value's insertion time in . The walls  and  get , older than everything.
2. Scan  with a stack of values whose insertion times increase.
3. While  is older than the top ,  is 's right wall and the value just below  is its left wall. Multiply  into the product and pop . The wall  pops whatever is left.
4. Return $n! / \prod size - 1$. Python divides exact big integers. C++ and Java multiply $n!$ by the modular inverse of the product.

**Complexity:** $O(n)$ time and $O(n)$ space, since every value is pushed and popped once.

**Pure O(n) python | 7ms -> 5ms**

[@Stefan Pochmann](/u/StefanPochmann) noted in the comments that the Python version above isn't really $O(n)$. Python integers never overflow, so  and  grow huge ($1000!$ alone has $>1000$ digits). Every multiplication then costs time proportional to their length, which makes the whole thing roughly quadratic.

The fix is what the C++ and Java versions already do: keep every number modulo $p = 10^9 + 7$, so each operation is $O(1)$.

_Explanation source: [original post](https://leetcode.com/problems/number-of-ways-to-reorder-array-to-get-same-bst/solutions/8577411/)_

```java
import java.util.*;

public class Solution1569_NumberOfWaysToReorderArrayToGetSameBst_Approach2 {
    private static final long MOD = 1_000_000_007L;

    public int numOfWays(int[] nums) {
        int n = nums.length;
        int[] born = new int[n + 2];  // insertion time of each value; the walls 0 and n + 1 come before everything
        Arrays.fill(born, -1);
        for (int i = 0; i < n; i++) born[nums[i]] = i;

        long fact = 1, sizes = 1;  // n! and the product of subtree sizes, mod p
        for (int k = 2; k <= n; k++) fact = fact * k % MOD;
        int[] stack = new int[n + 2];  // values with increasing insertion times; stack[0] = 0 is the left wall
        int top = 0;
        for (int v = 1; v <= n + 1; v++) {
            while (born[stack[top]] > born[v]) {  // v is the right wall of the value on top
                top--;
                sizes = sizes * (v - stack[top] - 1) % MOD;  // and the value below it is the left wall
            }
            stack[++top] = v;
        }
        return (int) ((fact * power(sizes, MOD - 2) - 1 + MOD) % MOD);  // n! / sizes - 1
    }

    private long power(long b, long e) {
        long r = 1;
        for (b %= MOD; e > 0; e >>= 1, b = b * b % MOD)
            if ((e & 1) == 1) r = r * b % MOD;
        return r;
    }
}
```

### 💡 Approach 3: ✅ Beats 74% 🚀 | Divide and Conquer🔥 | Java, C++, Python, JS — [`Solution1569_NumberOfWaysToReorderArrayToGetSameBst_Approach3.java`](./Solution1569_NumberOfWaysToReorderArrayToGetSameBst_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
**→**The first element is the `root`, and every later element goes `left (smaller)` or `right (larger)`.
→Each element is compared only with its `ancestors`, never with nodes on the other side of the tree.
→So the left group and the right group do not affect each other.
→To get the same BST, the root stays first and each group keeps its own internal order.
→The two groups can be interleaved in any way, like merging two queues into one line.
→With `L left` and `R right` elements, the interleavings number `C(L+R, L)`, and the subtrees are counted recursively and multiplied.
→The count includes the original array, so the answer is `ways - 1`.
**Approach**

<!-- Describe your approach to solving the problem. -->

1. Precompute Pascal’s triangle `C[i][j]` `mod 10⁹+7` up to `n`.
1. Define `ways(arr)`; if `len(arr) <= 2, return 1`.
Take `arr[0]` as the root.
1. Build `left (values smaller than root)` and `right (values larger)`, keeping the original order.
1. Return `C[L+R][L] × ways(left) × ways(right) mod 10⁹+7`.
1. Call `ways(nums)` on the full array.
1. Return `(ways(nums) - 1 + MOD) % MOD`.

**Example:-**

**Test case:** `nums = [2,1,3]` → **Output: 1**

| Subarray | Root | Left | Right | $\binom{L+R}{L}$ | ways |
|---|---|---|---|---|---|
| $[2,1,3]$ | $2$ | $[1]$ | $[3]$ | $\binom{2}{1} = 2$ | $2 \times 1 \times 1 = 2$ |
| $[1]$ | $1$ | none | none | base case | $1$ |
| $[3]$ | $3$ | none | none | base case | $1$ |
| **Final** | | | | | $2 - 1 = 1$ |

**Valid orderings (root $2$ stays first)**

| Slot pattern | Array | Note |
|---|---|---|
| $L\ R$ | $[2,1,3]$ | Original, excluded |
| $R\ L$ | $[2,3,1]$ | The one other valid reorder |
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
`O(n²)`
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
`O(n²)`

_Explanation source: [original post](https://leetcode.com/problems/number-of-ways-to-reorder-array-to-get-same-bst/solutions/8577137/)_

```java
import java.util.*;

public class Solution1569_NumberOfWaysToReorderArrayToGetSameBst_Approach3 {
    private static final long MOD = 1_000_000_007L;
    private long[][] C;

    private long ways(List<Integer> a) {
        int n = a.size();
        if (n <= 2) return 1;
        List<Integer> l = new ArrayList<>(), r = new ArrayList<>();
        int root = a.get(0);
        for (int i = 1; i < n; i++) {
            if (a.get(i) < root) l.add(a.get(i));
            else r.add(a.get(i));
        }
        return C[n - 1][l.size()] * ways(l) % MOD * ways(r) % MOD;
    }

    public int numOfWays(int[] nums) {
        int n = nums.length;
        C = new long[n + 1][n + 1];
        for (int i = 0; i <= n; i++) {
            C[i][0] = 1;
            for (int j = 1; j <= i; j++)
                C[i][j] = (C[i - 1][j - 1] + C[i - 1][j]) % MOD;
        }
        List<Integer> list = new ArrayList<>();
        for (int x : nums) list.add(x);
        return (int) ((ways(list) - 1 + MOD) % MOD);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1569_NumberOfWaysToReorderArrayToGetSameBst_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_1569_number_of_ways_to_reorder_array_to_get_same_bst/java/Solution1569_NumberOfWaysToReorderArrayToGetSameBst_Approach1Test.java)
- [`Solution1569_NumberOfWaysToReorderArrayToGetSameBst_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_1569_number_of_ways_to_reorder_array_to_get_same_bst/java/Solution1569_NumberOfWaysToReorderArrayToGetSameBst_Approach2Test.java)
- [`Solution1569_NumberOfWaysToReorderArrayToGetSameBst_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_1569_number_of_ways_to_reorder_array_to_get_same_bst/java/Solution1569_NumberOfWaysToReorderArrayToGetSameBst_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
