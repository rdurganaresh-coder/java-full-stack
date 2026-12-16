<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #2916 — Subarrays Distinct Element Sum of Squares II

### *Trees & Tries · Array, Hash Table, Binary Indexed Tree, Segment Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2916** | 🔴 Hard | Array, Hash Table, Binary Indexed Tree, Segment Tree | [`Solution2916_SubarraysDistinctElementSumOfSquaresIi_Approach1.java`](./Solution2916_SubarraysDistinctElementSumOfSquaresIi_Approach1.java) · [`Solution2916_SubarraysDistinctElementSumOfSquaresIi_Approach2.java`](./Solution2916_SubarraysDistinctElementSumOfSquaresIi_Approach2.java) · [`Solution2916_SubarraysDistinctElementSumOfSquaresIi_Approach3.java`](./Solution2916_SubarraysDistinctElementSumOfSquaresIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/subarrays-distinct-element-sum-of-squares-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`.

The **distinct count** of a subarray of `nums` is defined as:

  * Let `nums[i..j]` be a subarray of `nums` consisting of all the indices from `i` to `j` such that `0 <= i <= j < nums.length`. Then the number of distinct values in `nums[i..j]` is called the distinct count of `nums[i..j]`.



Return _the sum of the**squares** of **distinct counts** of all subarrays of _`nums`.

Since the answer may be very large, return it **modulo** `10^9 + 7`.

A subarray is a contiguous **non-empty** sequence of elements within an array.

**Example 1:**
    
    
    **Input:** nums = [1,2,1]
    **Output:** 15
    **Explanation:** Six possible subarrays are:
    [1]: 1 distinct value
    [2]: 1 distinct value
    [1]: 1 distinct value
    [1,2]: 2 distinct values
    [2,1]: 2 distinct values
    [1,2,1]: 2 distinct values
    The sum of the squares of the distinct counts in all subarrays is equal to 1^2 + 1^2 + 1^2 + 2^2 + 2^2 + 2^2 = 15.
    

**Example 2:**
    
    
    **Input:** nums = [2,2]
    **Output:** 3
    **Explanation:** Three possible subarrays are:
    [2]: 1 distinct value
    [2]: 1 distinct value
    [2,2]: 1 distinct value
    The sum of the squares of the distinct counts in all subarrays is equal to 1^2 + 1^2 + 1^2 = 3.

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2916_SubarraysDistinctElementSumOfSquaresIi_Approach1.java`](./Solution2916_SubarraysDistinctElementSumOfSquaresIi_Approach1.java)

```java
import java.util.*;

class BIT {

    int size;
    long[] _tree1;
    long[] _tree2;

    public BIT(int n) {
        this.size = n;
        this._tree1 = new long[n + 2];
        this._tree2 = new long[n + 2];
    }

    private int _lowbit(int index) {
        return index & -index;
    }

    public void add(int left, int right, int delta) {
        _add(left, delta);
        _add(right + 1, -delta);
    }

    public long query(int left, int right) {
        return _query(right) - _query(left - 1);
    }

    private void _add(int index, int delta) {
        index += 1;
        long rawIndex = index;
        while (index <= size) {
            _tree1[index] += delta;
            _tree2[index] += rawIndex * delta;
            index += _lowbit(index);
        }
    }

    private long _query(int index) {
        index += 1;
        long rawIndex = index + 1;
        if (index > size) {
            index = size;
        }
        long res = 0;
        while (index > 0) {
            res += rawIndex * _tree1[index] - _tree2[index];
            index -= _lowbit(index);
        }
        return res;
    }
}

public class Solution2916_SubarraysDistinctElementSumOfSquaresIi_Approach1 {

    public int sumCounts(int[] A) {
        int n = A.length;
        long res = 0,
            cur = 0;
        BIT bit = new BIT(n + 10);
        Map<Integer, Integer> seen = new HashMap<>();
        long mod = 1000000007;
        for (int i = 0; i < n; i++) {
            int a = A[i];
            int j = seen.getOrDefault(a, -1) + 1;
            long q = bit.query(j, i);
            cur = (cur + q * 2 + i - j + 1) % mod;
            res = (res + cur) % mod;
            bit.add(j, i, 1);
            seen.put(a, i);
        }
        return (int) res;
    }
}
```

### 💡 Approach 2: ✅ Snowball Subarrays II | Fenwick Tree | O(nlogn) Explained | Beats 100% — [`Solution2916_SubarraysDistinctElementSumOfSquaresIi_Approach2.java`](./Solution2916_SubarraysDistinctElementSumOfSquaresIi_Approach2.java)

#### 📝 Explanation

[Part I](https://leetcode.com/problems/subarrays-distinct-element-sum-of-squares-i/solutions/8573352/snowball-subarrays-grow-right-square-the-gh7k/)

**Intuition**

With $n = 10^5$ there are $5 \cdot 10^9$ subarrays, so we can't visit them one by one. Instead, fix the end  and let $S(R)$ be the sum of $d^2$ over all subarrays ending at . The answer is $S(0) + S(1) + \dots + S(n - 1)$, and each $S$ is the previous one plus a small gain, like a snowball.

Move the end to  and let  be the previous index of  ( if none). Starts at or before  already contain , so they don't change. Every start in  gains a new value, so its $d^2$ grows by $(d + 1)^2 - d^2 = 2d + 1$:
- With no repeats in between, those starts had $d = 0, 1, 2, \dots$, so the gain is $1 + 3 + 5 + \dots = (r - p)^2$.
- Each repeat in between whose previous copy  is also after  lowers $d$ for the $q - p$ starts in , so it takes off $2(q - p)$.
- The gain stays in $S$ for every end from  to , so it counts $n - r$ times.

$ans = \sum_r (n - r)\left[(r - p)^2 - 2\sum_{q > p}(q - p)\right]$

Example: ,
- , : gain $1^2 = 1$, counted 4 times →
- , : gain $2^2 = 4$, counted 3 times →
- , : gain $1^2 = 1$, counted 2 times →
- , : the repeated  has its previous copy at , so the gain is $3^2 - 2 \cdot (1 - 0) = 7$, counted once → . Check: starts  had $d = 1, 1, 0$, so they gain $3 + 3 + 1 = 7$.

Total:  ✅

**Approach: Fenwick Tree | O(n log n)**

The inner sum is $s - p \cdot c$, where  and  are the count and sum of the stored previous copies . Two Fenwick trees give both in $O(\log n)$:
- Cell  holds the sum of the last  boxes up to .
- A prefix sum walks , e.g. .
- An insert walks , e.g. .

Each  goes into box , so "greater than " is the prefix .  lands past the end, so it's never stored.

For each :
1. Find , the previous index of .
2. Read  and  from boxes .
3. Add $(n - r)\left[(r - p)^2 - 2(s - p \cdot c)\right]$ to the answer.
4. Insert  and save  as the last index of .

**Complexity:** $O(n \log n)$ time, $O(n)$ space.

_Explanation source: [original post](https://leetcode.com/problems/subarrays-distinct-element-sum-of-squares-ii/solutions/8574693/)_

```java
import java.util.*;

public class Solution2916_SubarraysDistinctElementSumOfSquaresIi_Approach2 {
    public int sumCounts(int[] nums) {
        final long MOD = 1_000_000_007;
        int n = nums.length;
        long[] cnt = new long[n + 1], tot = new long[n + 1];  // Fenwick trees over previous-copy positions, stored right to left
        Map<Integer, Integer> last = new HashMap<>();
        long ans = 0;
        for (int r = 0; r < n; r++) {
            int p = last.getOrDefault(nums[r], -1);
            long c = 0, s = 0;
            for (int i = n - p - 1; i > 0; i -= i & -i) {  // boxes 1..n-p-1 hold the positions > p
                c += cnt[i];
                s += tot[i];
            }
            long gain = (long) (r - p) * (r - p) - 2 * (s - p * c);  // at most 1e10
            ans = (ans + (n - r) * gain) % MOD;
            for (int i = n - p; i <= n; i += i & -i) {  // insert p; p = -1 lands past the end and is skipped
                cnt[i]++;
                tot[i] += p;
            }
            last.put(nums[r], r);
        }
        return (int) ans;
    }
}
```

### 💡 Approach 3: 594ms | Beats 10.39% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution2916_SubarraysDistinctElementSumOfSquaresIi_Approach3.java`](./Solution2916_SubarraysDistinctElementSumOfSquaresIi_Approach3.java)

#### 📝 Explanation

---

**Approach**

1. Process the array from left to right and store the last occurrence of each number.

2. For each index `r`:
   - Find the previous occurrence `p` of `nums[r]`.
   - Add `1` to the range `[p + 1, r - 1]` because these subarrays now have one more distinct element.
   - Set the value at index `r` to `1` for the new subarray containing only `nums[r]`.

3. Use a segment tree with lazy propagation to handle range updates efficiently. Each node stores the sum of values and the sum of their squares.

4. After each update, query the sum of squares in the range `[0, r]` and add it to the answer modulo \(10^9 + 7\).

5. Update the last occurrence of `nums[r]` and continue until the array ends.

---

_Explanation source: [original post](https://leetcode.com/problems/subarrays-distinct-element-sum-of-squares-ii/solutions/8574583/)_

```java
import java.util.*;

public class Solution2916_SubarraysDistinctElementSumOfSquaresIi_Approach3 {
    static final int MOD = 1000000007;
    static class Node {
        long sum, sumsq, lazy;
    }
    Node[] tree;
    int n;
    void push(int v, int tl, int tr) {
        if (tree[v].lazy != 0 && tl != tr) {
            int mid = (tl + tr) >> 1;
            int llen = mid - tl + 1, rlen = tr - mid;
            long add = tree[v].lazy;
            tree[v << 1].sumsq = (tree[v << 1].sumsq + 2 * add * tree[v << 1].sum + add * add % MOD * llen) % MOD;
            tree[v << 1].sum = (tree[v << 1].sum + add * llen) % MOD;
            tree[v << 1].lazy = (tree[v << 1].lazy + add) % MOD;
            tree[v << 1 | 1].sumsq = (tree[v << 1 | 1].sumsq + 2 * add * tree[v << 1 | 1].sum + add * add % MOD * rlen) % MOD;
            tree[v << 1 | 1].sum = (tree[v << 1 | 1].sum + add * rlen) % MOD;
            tree[v << 1 | 1].lazy = (tree[v << 1 | 1].lazy + add) % MOD;
            tree[v].lazy = 0;
        }
    }
    void update(int v, int tl, int tr, int l, int r, long add) {
        if (l > r) return;
        if (l == tl && r == tr) {
            int len = tr - tl + 1;
            tree[v].sumsq = (tree[v].sumsq + 2 * add * tree[v].sum + add * add % MOD * len) % MOD;
            tree[v].sum = (tree[v].sum + add * len) % MOD;
            tree[v].lazy = (tree[v].lazy + add) % MOD;
            return;
        }
        push(v, tl, tr);
        int mid = (tl + tr) >> 1;
        update(v << 1, tl, mid, l, Math.min(r, mid), add);
        update(v << 1 | 1, mid + 1, tr, Math.max(l, mid + 1), r, add);
        tree[v].sum = (tree[v << 1].sum + tree[v << 1 | 1].sum) % MOD;
        tree[v].sumsq = (tree[v << 1].sumsq + tree[v << 1 | 1].sumsq) % MOD;
    }
    long query(int v, int tl, int tr, int l, int r) {
        if (l > r) return 0;
        if (l == tl && r == tr) return tree[v].sumsq;
        push(v, tl, tr);
        int mid = (tl + tr) >> 1;
        return (query(v << 1, tl, mid, l, Math.min(r, mid)) + query(v << 1 | 1, mid + 1, tr, Math.max(l, mid + 1), r)) % MOD;
    }
    public int sumCounts(int[] nums) {
        n = nums.length;
        tree = new Node[4 * n];
        for (int i = 0; i < tree.length; i++) tree[i] = new Node();
        int[] last = new int[100001];
        Arrays.fill(last, -1);
        long ans = 0;
        for (int r = 0; r < n; r++) {
            int prv = last[nums[r]];
            if (prv + 1 <= r - 1) update(1, 0, n - 1, prv + 1, r - 1, 1);
            update(1, 0, n - 1, r, r, 1);
            ans = (ans + query(1, 0, n - 1, 0, r)) % MOD;
            last[nums[r]] = r;
        }
        return (int) ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2916_SubarraysDistinctElementSumOfSquaresIi_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_2916_subarrays_distinct_element_sum_of_squares_ii/java/Solution2916_SubarraysDistinctElementSumOfSquaresIi_Approach1Test.java)
- [`Solution2916_SubarraysDistinctElementSumOfSquaresIi_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_2916_subarrays_distinct_element_sum_of_squares_ii/java/Solution2916_SubarraysDistinctElementSumOfSquaresIi_Approach2Test.java)
- [`Solution2916_SubarraysDistinctElementSumOfSquaresIi_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_2916_subarrays_distinct_element_sum_of_squares_ii/java/Solution2916_SubarraysDistinctElementSumOfSquaresIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
