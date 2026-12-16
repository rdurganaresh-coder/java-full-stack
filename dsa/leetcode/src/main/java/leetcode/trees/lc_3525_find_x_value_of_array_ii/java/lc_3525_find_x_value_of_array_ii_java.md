<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #3525 — Find X Value of Array II

### *Trees & Tries · Array, Math, Segment Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3525** | 🔴 Hard | Array, Math, Segment Tree | [`Solution3525_FindXValueOfArrayIi_Approach1.java`](./Solution3525_FindXValueOfArrayIi_Approach1.java) · [`Solution3525_FindXValueOfArrayIi_Approach2.java`](./Solution3525_FindXValueOfArrayIi_Approach2.java) · [`Solution3525_FindXValueOfArrayIi_Approach3.java`](./Solution3525_FindXValueOfArrayIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-x-value-of-array-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of **positive** integers `nums` and a **positive** integer `k`. You are also given a 2D array `queries`, where `queries[i] = [index_i, value_i, start_i, x_i]`.

You are allowed to perform an operation **once** on `nums`, where you can remove any **suffix** from `nums` such that `nums` remains **non-empty**.

The **x-value** of `nums` **for a given** `x` is defined as the number of ways to perform this operation so that the **product** of the remaining elements leaves a _remainder_ of `x` **modulo** `k`.

For each query in `queries` you need to determine the **x-value** of `nums` for `x_i` after performing the following actions:

  * Update `nums[index_i]` to `value_i`. Only this step persists for the rest of the queries.
  * **Remove** the prefix `nums[0..(start_i - 1)]` (where `nums[0..(-1)]` will be used to represent the **empty** prefix).



Return an array `result` of size `queries.length` where `result[i]` is the answer for the `i^th` query.

A **prefix** of an array is a subarray that starts from the beginning of the array and extends to any point within it.

A **suffix** of an array is a subarray that starts at any point within the array and extends to the end of the array.

**Note** that the prefix and suffix to be chosen for the operation can be **empty**.

**Note** that x-value has a _different_ definition in this version.

**Example 1:**

**Input:** nums = [1,2,3,4,5], k = 3, queries = [[2,2,0,2],[3,3,3,0],[0,1,0,1]]

**Output:** [2,2,2]

**Explanation:**

  * For query 0, `nums` becomes `[1, 2, 2, 4, 5]`, and the empty prefix **must** be removed. The possible operations are: 
    * Remove the suffix `[2, 4, 5]`. `nums` becomes `[1, 2]`.
    * Remove the empty suffix. `nums` becomes `[1, 2, 2, 4, 5]` with a product 80, which gives remainder 2 when divided by 3.
  * For query 1, `nums` becomes `[1, 2, 2, 3, 5]`, and the prefix `[1, 2, 2]` **must** be removed. The possible operations are: 
    * Remove the empty suffix. `nums` becomes `[3, 5]`.
    * Remove the suffix `[5]`. `nums` becomes `[3]`.
  * For query 2, `nums` becomes `[1, 2, 2, 3, 5]`, and the empty prefix **must** be removed. The possible operations are: 
    * Remove the suffix `[2, 2, 3, 5]`. `nums` becomes `[1]`.
    * Remove the suffix `[3, 5]`. `nums` becomes `[1, 2, 2]`.



**Example 2:**

**Input:** nums = [1,2,4,8,16,32], k = 4, queries = [[0,2,0,2],[0,2,0,1]]

**Output:** [1,0]

**Explanation:**

  * For query 0, `nums` becomes `[2, 2, 4, 8, 16, 32]`. The only possible operation is: 
    * Remove the suffix `[2, 4, 8, 16, 32]`.
  * For query 1, `nums` becomes `[2, 2, 4, 8, 16, 32]`. There is no possible way to perform the operation.



**Example 3:**

**Input:** nums = [1,1,2,1,1], k = 2, queries = [[2,1,0,1]]

**Output:** [5]

**Constraints:**

  * `1 <= nums[i] <= 10^9`
  * `1 <= nums.length <= 10^5`
  * `1 <= k <= 5`
  * `1 <= queries.length <= 2 * 10^4`
  * `queries[i] == [index_i, value_i, start_i, x_i]`
  * `0 <= index_i <= nums.length - 1`
  * `1 <= value_i <= 10^9`
  * `0 <= start_i <= nums.length - 1`
  * `0 <= x_i <= k - 1`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3525_FindXValueOfArrayIi_Approach1.java`](./Solution3525_FindXValueOfArrayIi_Approach1.java)

```java
import java.util.*;

class SegmentTree {

    private static final int MAXK = 6;
    private int k;
    private int n;
    private int[][] tree;

    public SegmentTree(int[] nums, int k) {
        this.k = k;
        this.n = nums.length;
        int size = 2 << Integer.toBinaryString(n).length();
        tree = new int[size][MAXK];
        build(nums, 1, 0, n - 1);
    }

    private void makeLeaf(int o, int value) {
        Arrays.fill(tree[o], 0);
        int r = value % k;
        tree[o][r] = 1;
        tree[o][k] = r;
    }

    private void mergePre(int[] left, int[] right, int[] result) {
        int mulL = left[k];
        int mulR = right[k];
        result[k] = (mulL * mulR) % k;

        for (int x = 0; x < k; x++) {
            result[x] = left[x];
        }
        for (int x = 0; x < k; x++) {
            result[(mulL * x) % k] += right[x];
        }
    }

    private void maintain(int o) {
        mergePre(tree[o * 2], tree[o * 2 + 1], tree[o]);
    }

    private void build(int[] nums, int o, int l, int r) {
        if (l == r) {
            makeLeaf(o, nums[l]);
            return;
        }
        int m = (l + r) / 2;
        build(nums, o * 2, l, m);
        build(nums, o * 2 + 1, m + 1, r);
        maintain(o);
    }

    public void update(int o, int l, int r, int index, int value) {
        if (l == r) {
            makeLeaf(o, value);
            return;
        }
        int m = (l + r) / 2;
        if (index <= m) {
            update(o * 2, l, m, index, value);
        } else {
            update(o * 2 + 1, m + 1, r, index, value);
        }
        maintain(o);
    }

    public int[] query(int o, int l, int r, int L, int R) {
        if (L <= l && r <= R) {
            return tree[o];
        }

        int m = (l + r) / 2;
        if (R <= m) {
            return query(o * 2, l, m, L, R);
        }
        if (L > m) {
            return query(o * 2 + 1, m + 1, r, L, R);
        }

        int[] left = query(o * 2, l, m, L, R);
        int[] right = query(o * 2 + 1, m + 1, r, L, R);
        int[] result = new int[MAXK];
        mergePre(left, right, result);
        return result;
    }
}

public class Solution3525_FindXValueOfArrayIi_Approach1 {

    public int[] resultArray(int[] nums, int k, int[][] queries) {
        int n = nums.length;
        SegmentTree seg = new SegmentTree(nums, k);
        int[] ans = new int[queries.length];

        for (int i = 0; i < queries.length; i++) {
            int[] q = queries[i];
            int index = q[0];
            int value = q[1];
            int start = q[2];
            int x = q[3];

            seg.update(1, 0, n - 1, index, value);
            int[] pre = seg.query(1, 0, n - 1, start, n - 1);
            ans[i] = pre[x];
        }

        return ans;
    }
}
```

### 💡 Approach 2: 415ms | Beats 32.73% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution3525_FindXValueOfArrayIi_Approach2.java`](./Solution3525_FindXValueOfArrayIi_Approach2.java)

#### 📝 Explanation

---

**Approach**

I built a segment tree over the whole array. Every node that represents a contiguous segment stores two pieces of information:

- the product of every element in that segment, taken modulo k
- an array freq of size k where freq[r] tells how many prefixes (starting from the left end of the segment) have product congruent to r modulo k

A leaf that holds a single number v is trivial: total product is v % k and freq[v % k] = 1.

When I merge a left child and a right child I do the following:

- new total product = left.total * right.total % k
- copy all the frequencies that already exist in the left child
- for every remainder r that appears in the right child, the corresponding prefixes of the merged segment are exactly (left.total * r) % k, so I add right.freq[r] to that bucket

An update simply replaces the value at a leaf and rebuilds the path to the root with the same merge rule.

For a query I first perform the required point update, then I ask the segment tree for the node that covers the range [start, n-1]. The answer is simply the frequency of x stored in that node.

Because every merge costs O(k²) work and the tree height is O(log n), the whole solution stays comfortably inside the time limit.

---

_Explanation source: [original post](https://leetcode.com/problems/find-x-value-of-array-ii/solutions/8533775/)_

```java
import java.util.*;

public class Solution3525_FindXValueOfArrayIi_Approach2 {
    static class Node {
        int prod;
        int[] freq;
        Node(int k) {
            prod = 1;
            freq = new int[k];
        }
    }
    
    int k;
    Node[] tree;
    int[] nums;
    
    Node merge(Node L, Node R) {
        Node res = new Node(k);
        res.prod = (int)((1L * L.prod * R.prod) % k);
        System.arraycopy(L.freq, 0, res.freq, 0, k);
        for (int r = 0; r < k; r++) {
            if (R.freq[r] != 0) {
                int nr = (int)((1L * L.prod * r) % k);
                res.freq[nr] += R.freq[r];
            }
        }
        return res;
    }
    
    void build(int v, int tl, int tr) {
        if (tl == tr) {
            tree[v].prod = nums[tl] % k;
            tree[v].freq[tree[v].prod] = 1;
            return;
        }
        int tm = (tl + tr) / 2;
        build(v * 2, tl, tm);
        build(v * 2 + 1, tm + 1, tr);
        tree[v] = merge(tree[v * 2], tree[v * 2 + 1]);
    }
    
    void update(int v, int tl, int tr, int pos, int val) {
        if (tl == tr) {
            tree[v].prod = val % k;
            Arrays.fill(tree[v].freq, 0);
            tree[v].freq[tree[v].prod] = 1;
            return;
        }
        int tm = (tl + tr) / 2;
        if (pos <= tm) update(v * 2, tl, tm, pos, val);
        else update(v * 2 + 1, tm + 1, tr, pos, val);
        tree[v] = merge(tree[v * 2], tree[v * 2 + 1]);
    }
    
    Node query(int v, int tl, int tr, int l, int r) {
        if (l > r) return new Node(k);
        if (l == tl && r == tr) return tree[v];
        int tm = (tl + tr) / 2;
        return merge(query(v * 2, tl, tm, l, Math.min(r, tm)),
                     query(v * 2 + 1, tm + 1, tr, Math.max(l, tm + 1), r));
    }
    
    public int[] resultArray(int[] nums, int k, int[][] queries) {
        this.k = k;
        this.nums = nums;
        int n = nums.length;
        tree = new Node[4 * n];
        for (int i = 0; i < tree.length; i++) tree[i] = new Node(k);
        build(1, 0, n - 1);
        int[] ans = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            int idx = queries[i][0], val = queries[i][1], start = queries[i][2], x = queries[i][3];
            update(1, 0, n - 1, idx, val);
            Node res = query(1, 0, n - 1, start, n - 1);
            ans[i] = res.freq[x];
        }
        return ans;
    }
}
```

### 💡 Approach 3: Beats 100 % ✅ | No BS + Easy explanation With Breakdown💯 | Segment Tree + Modular DP — [`Solution3525_FindXValueOfArrayIi_Approach3.java`](./Solution3525_FindXValueOfArrayIi_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
After removing the prefix before start, we are only interested in the subarray `nums[start ... n-1]`.

Now, we are allowed to remove a suffix. That means the part we finally keep will always be a prefix of this remaining subarray.

So the query is basically asking:

How many prefixes of `nums[start ... n-1]` have `product % k == x?`

The problem is that the array keeps changing because every query updates one position, and that update remains for the next queries. Calculating all prefix products again after every update would be too expensive.

The useful observation is that for a segment, we don't need to remember all the actual products. We only care about their `remainders modulo k`.

So for every segment-tree node, I store two things:

`whole `→ product of the entire segment `modulo k`.
`ways[r]` → number of prefixes of this segment whose product has `remainder r`.

Now suppose I have two consecutive segments: left and right.

There are two types of prefixes in the combined segment:

Prefixes that end somewhere inside left — these are already stored in left.ways.
Prefixes that completely contain left and then continue into right.

For the second case, the product is:

`left.whole × rightPrefixProduct`

So if a right-side prefix has remainder r, its new remainder becomes:

`(left.whole × r) % k`

That's exactly what the merge operation calculates.

This gives us a compact way to represent a whole segment using only` k` states. A segment tree then lets us update one element and query `[start, n)` without rebuilding the entire array.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Build a segment tree over the array.
1. At every leaf, store the remainder of that single element.
1. Merge two nodes by:
- Keeping all prefix states from the left node.
- Extending every prefix from the right node with the complete left segment.
-   Updating the complete product of the combined segment.
4. For every query:
- Update nums[index].
- Query the range [start, n).
- Return ways[x].
5. Since the segment tree is updated in-place, every modification automatically remains active for subsequent queries.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
`O(nk + qk log n)`
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
O(nk)

_Explanation source: [original post](https://leetcode.com/problems/find-x-value-of-array-ii/solutions/8533785/)_

```java
import java.util.*;

public class Solution3525_FindXValueOfArrayIi_Approach3 {
    private static class Info {
        int[] ways;
        int whole;

        Info(int k) {
            ways = new int[k];
            whole = 1;
        }
    }

    private static class SegmentTree {
        int size;
        int mod;
        Info[] tree;

        SegmentTree(int[] nums, int k) {
            mod = k;
            size = 1;

            while (size < nums.length) {
                size <<= 1;
            }

            tree = new Info[size * 2];

            for (int i = 0; i < tree.length; i++) {
                tree[i] = new Info(k);
            }

            for (int i = 0; i < nums.length; i++) {
                int rem = nums[i] % k;

                tree[size + i].ways[rem] = 1;
                tree[size + i].whole = rem;
            }

            for (int i = size - 1; i > 0; i--) {
                tree[i] = combine(tree[i << 1], tree[i << 1 | 1]);
            }
        }

        private Info combine(Info left, Info right) {
            Info merged = new Info(mod);

            for (int r = 0; r < mod; r++) {
                merged.ways[r] = left.ways[r];
            }

            for (int r = 0; r < mod; r++) {
                if (right.ways[r] == 0) {
                    continue;
                }

                int newRem = (left.whole * r) % mod;
                merged.ways[newRem] += right.ways[r];
            }

            merged.whole = (left.whole * right.whole) % mod;

            return merged;
        }

        void update(int index, int value) {
            int pos = size + index;
            int rem = value % mod;

            Arrays.fill(tree[pos].ways, 0);
            tree[pos].ways[rem] = 1;
            tree[pos].whole = rem;

            pos >>= 1;

            while (pos > 0) {
                tree[pos] = combine(
                    tree[pos << 1],
                    tree[pos << 1 | 1]
                );

                pos >>= 1;
            }
        }

        Info query(int left, int right) {
            Info leftPart = new Info(mod);
            Info rightPart = new Info(mod);

            left += size;
            right += size;

            while (left < right) {
                if ((left & 1) != 0) {
                    leftPart = combine(leftPart, tree[left]);
                    left++;
                }

                if ((right & 1) != 0) {
                    right--;
                    rightPart = combine(tree[right], rightPart);
                }

                left >>= 1;
                right >>= 1;
            }

            return combine(leftPart, rightPart);
        }
    }

    public int[] resultArray(int[] nums, int k, int[][] queries) {
        SegmentTree tree = new SegmentTree(nums, k);
        int[] answer = new int[queries.length];

        for (int i = 0; i < queries.length; i++) {
            int index = queries[i][0];
            int value = queries[i][1];
            int start = queries[i][2];
            int x = queries[i][3];

            tree.update(index, value);

            Info result = tree.query(start, nums.length);
            answer[i] = result.ways[x];
        }

        return answer;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3525_FindXValueOfArrayIi_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_3525_find_x_value_of_array_ii/java/Solution3525_FindXValueOfArrayIi_Approach1Test.java)
- [`Solution3525_FindXValueOfArrayIi_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_3525_find_x_value_of_array_ii/java/Solution3525_FindXValueOfArrayIi_Approach2Test.java)
- [`Solution3525_FindXValueOfArrayIi_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_3525_find_x_value_of_array_ii/java/Solution3525_FindXValueOfArrayIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
