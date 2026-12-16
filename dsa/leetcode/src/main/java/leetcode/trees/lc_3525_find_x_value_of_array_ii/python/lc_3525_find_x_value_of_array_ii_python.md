[← Back to Trees & Tries](../../README.md)

# 🧩 #3525 — Find X Value of Array II (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution3525_FindXValueOfArrayIi_Approach1_test.py`](../../../../../../test/python/trees/lc_3525_find_x_value_of_array_ii/Solution3525_FindXValueOfArrayIi_Approach1_test.py) · [`Solution3525_FindXValueOfArrayIi_Approach2_test.py`](../../../../../../test/python/trees/lc_3525_find_x_value_of_array_ii/Solution3525_FindXValueOfArrayIi_Approach2_test.py) · [`Solution3525_FindXValueOfArrayIi_Approach3_test.py`](../../../../../../test/python/trees/lc_3525_find_x_value_of_array_ii/Solution3525_FindXValueOfArrayIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3525_FindXValueOfArrayIi_Approach1.py`](./Solution3525_FindXValueOfArrayIi_Approach1.py)

```python
class SegmentTree:
    def __init__(self, nums: List[int], k: int):
        self.k = k
        n = len(nums)
        size = 2 << n.bit_length()

        # tree[o] = pre + [mul]
        self.tree = [[0] * (k + 1) for _ in range(size)]

        self.build(nums, 1, 0, n - 1)

    def makeLeaf(self, o: int, value: int) -> None:
        info = [0] * (self.k + 1)
        r = value % self.k
        info[r] = 1
        info[self.k] = r  # mul
        self.tree[o] = info

    def mergePre(self, left: List[int], right: List[int]) -> List[int]:
        pre = [0] * (self.k + 1)

        mul_L = left[self.k]
        mul_R = right[self.k]

        # Remainder of the product of the entire interval
        pre[self.k] = (mul_L * mul_R) % self.k

        # Case 1: Entirely within the left interval
        for x in range(self.k):
            pre[x] = left[x]

        # Case 2: Contains the entire left interval, followed by a prefix of the right interval
        for x in range(self.k):
            pre[(mul_L * x) % self.k] += right[x]

        return pre

    def maintain(self, o: int) -> None:
        self.tree[o] = self.mergePre(
            self.tree[o * 2],
            self.tree[o * 2 + 1],
        )

    def build(self, nums: List[int], o: int, l: int, r: int) -> None:
        if l == r:
            self.makeLeaf(o, nums[l])
            return

        m = (l + r) // 2
        self.build(nums, o * 2, l, m)
        self.build(nums, o * 2 + 1, m + 1, r)
        self.maintain(o)

    def update(self, o: int, l: int, r: int, index: int, value: int) -> None:
        if l == r:
            self.makeLeaf(o, value)
            return

        m = (l + r) // 2
        if index <= m:
            self.update(o * 2, l, m, index, value)
        else:
            self.update(o * 2 + 1, m + 1, r, index, value)

        self.maintain(o)

    def query(self, o: int, l: int, r: int, L: int, R: int) -> List[int]:
        if L <= l and r <= R:
            return self.tree[o]

        m = (l + r) // 2
        if R <= m:
            return self.query(o * 2, l, m, L, R)
        if L > m:
            return self.query(o * 2 + 1, m + 1, r, L, R)

        left = self.query(o * 2, l, m, L, R)
        right = self.query(o * 2 + 1, m + 1, r, L, R)
        return self.mergePre(left, right)


class Solution3525_FindXValueOfArrayIi_Approach1:
    def resultArray(
        self, nums: List[int], k: int, queries: List[List[int]]
    ) -> List[int]:
        n = len(nums)
        seg = SegmentTree(nums, k)

        ans = []
        for index, value, start, x in queries:
            seg.update(1, 0, n - 1, index, value)
            pre = seg.query(1, 0, n - 1, start, n - 1)
            ans.append(pre[x])

        return ans
```

### 🐍 Python 2: 415ms | Beats 32.73% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution3525_FindXValueOfArrayIi_Approach2.py`](./Solution3525_FindXValueOfArrayIi_Approach2.py)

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

```python
class Solution3525_FindXValueOfArrayIi_Approach2:
    def resultArray(self, nums: List[int], k: int, queries: List[List[int]]) -> List[int]:
        class Node:
            __slots__ = ('prod', 'freq')
            def __init__(self):
                self.prod = 1
                self.freq = [0] * k

        n = len(nums)
        tree = [Node() for _ in range(4 * n)]

        def merge(L: Node, R: Node) -> Node:
            res = Node()
            res.prod = (L.prod * R.prod) % k
            res.freq = L.freq[:]
            for r in range(k):
                if R.freq[r]:
                    nr = (L.prod * r) % k
                    res.freq[nr] += R.freq[r]
            return res

        def build(v: int, tl: int, tr: int) -> None:
            if tl == tr:
                tree[v].prod = nums[tl] % k
                tree[v].freq[tree[v].prod] = 1
                return
            tm = (tl + tr) // 2
            build(v * 2, tl, tm)
            build(v * 2 + 1, tm + 1, tr)
            tree[v] = merge(tree[v * 2], tree[v * 2 + 1])

        def update(v: int, tl: int, tr: int, pos: int, val: int) -> None:
            if tl == tr:
                tree[v].prod = val % k
                tree[v].freq = [0] * k
                tree[v].freq[tree[v].prod] = 1
                return
            tm = (tl + tr) // 2
            if pos <= tm:
                update(v * 2, tl, tm, pos, val)
            else:
                update(v * 2 + 1, tm + 1, tr, pos, val)
            tree[v] = merge(tree[v * 2], tree[v * 2 + 1])

        def query(v: int, tl: int, tr: int, l: int, r: int) -> Node:
            if l > r:
                return Node()
            if l == tl and r == tr:
                return tree[v]
            tm = (tl + tr) // 2
            return merge(query(v * 2, tl, tm, l, min(r, tm)),
                         query(v * 2 + 1, tm + 1, tr, max(l, tm + 1), r))

        build(1, 0, n - 1)
        ans = []
        for idx, val, start, x in queries:
            update(1, 0, n - 1, idx, val)
            res = query(1, 0, n - 1, start, n - 1)
            ans.append(res.freq[x])
        return ans
```

### 🐍 Python 3: God is Great 471 — [`Solution3525_FindXValueOfArrayIi_Approach3.py`](./Solution3525_FindXValueOfArrayIi_Approach3.py)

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

_Explanation source: [original post](https://leetcode.com/problems/find-x-value-of-array-ii/solutions/8533824/)_

```python
class SegTree:
    def __init__(self, nums: List[int], k: int):
        self.k = k
        self.n = len(nums)
        s = 1
        while s < self.n:
            s <<= 1
        self.s = s
        self.tree = [([0 for _ in range(k)], 1) for _ in range(2 * s)]
        for i in range(self.n):
            a_mod = nums[i] % k
            cnt = [0 for _ in range(k)]
            cnt[a_mod] = 1
            prod = a_mod
            self.tree[s + i] = (cnt, prod)
        for p in range(s - 1, 0, -1):
            self.tree[p] = self.merge(self.tree[2 * p], self.tree[2 * p + 1])

    def merge(self, l, r):
        cnt_a, prod_a = l
        cnt_b, prod_b = r
        k = self.k
        cnt = cnt_a.copy()
        for r_b, c in enumerate(cnt_b):
            if c:
                r = (prod_a * r_b) % k
                cnt[r] += c
        prod = (prod_a * prod_b) % k
        return cnt, prod

    def update(self, idx, val):
        pos = self.s + idx
        a_mod = val % self.k
        cnt = [0] * self.k
        cnt[a_mod] = 1
        prod = a_mod
        self.tree[pos] = (cnt, prod)
        pos //= 2
        while pos:
            self.tree[pos] = self.merge(self.tree[2 * pos], self.tree[2 * pos + 1])
            pos //= 2

    def query(self, l, r):
        l += self.s
        r += self.s
        cnt_l, prod_l = [0]*self.k, 1
        cnt_r, prod_r = [0]*self.k, 1
        while l < r:
            if l & 1:
                cnt_l, prod_l = self.merge((cnt_l, prod_l), self.tree[l])
                l += 1
            if r & 1:
                r -= 1
                cnt_r, prod_r = self.merge(self.tree[r], (cnt_r, prod_r))
            l //= 2
            r //= 2
        return self.merge((cnt_l, prod_l), (cnt_r, prod_r))


class Solution3525_FindXValueOfArrayIi_Approach3:
    def resultArray(self, nums: List[int], k: int, queries: List[List[int]]) -> List[int]:
        st = SegTree(nums, k)
        res = []
        for idx, val, start, x in queries:
            st.update(idx, val)
            cnt_seg, _ = st.query(start, len(nums))
            res.append(cnt_seg[x])
        return res
```
