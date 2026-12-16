[← Back to Trees & Tries](../../README.md)

# 🧩 #440 — K-th Smallest in Lexicographical Order (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution0440_KThSmallestInLexicographicalOrder_Approach1_test.py`](../../../../../../test/python/trees/lc_0440_k_th_smallest_in_lexicographical_order/Solution0440_KThSmallestInLexicographicalOrder_Approach1_test.py) · [`Solution0440_KThSmallestInLexicographicalOrder_Approach2_test.py`](../../../../../../test/python/trees/lc_0440_k_th_smallest_in_lexicographical_order/Solution0440_KThSmallestInLexicographicalOrder_Approach2_test.py) · [`Solution0440_KThSmallestInLexicographicalOrder_Approach3_test.py`](../../../../../../test/python/trees/lc_0440_k_th_smallest_in_lexicographical_order/Solution0440_KThSmallestInLexicographicalOrder_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0440_KThSmallestInLexicographicalOrder_Approach1.py`](./Solution0440_KThSmallestInLexicographicalOrder_Approach1.py)

```python
class Solution0440_KThSmallestInLexicographicalOrder_Approach1(object):
    def findKthNumber(self, n, k):
        curr = 1
        k -= 1

        while k > 0:
            step = self._count_steps(n, curr, curr + 1)
            # If the steps are less than or equal to k, we skip this prefix's subtree
            if step <= k:
                # Move to the next prefix and decrease k by the number of steps we skip
                curr += 1
                k -= step
            else:
                # Move to the next level of the tree and decrement k by 1
                curr *= 10
                k -= 1

        return curr

    # To count how many numbers exist between prefix1 and prefix2
    def _count_steps(self, n, prefix1, prefix2):
        steps = 0
        while prefix1 <= n:
            steps += min(n + 1, prefix2) - prefix1
            prefix1 *= 10
            prefix2 *= 10
        return steps
```

### 🐍 Python 2: CPP / JAVA / PYTHON ||🫅TRIE ||👍100% BEATS ||😊EASY TO UNDERSTAND — [`Solution0440_KThSmallestInLexicographicalOrder_Approach2.py`](./Solution0440_KThSmallestInLexicographicalOrder_Approach2.py)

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

```python
class Solution0440_KThSmallestInLexicographicalOrder_Approach2(object):
    def findKthNumber(self, n, k):
        """
        :type n: int
        :type k: int
        :rtype: int
        """
        def get_count(prefix, n):
            count = 0
            current = prefix
            next_prefix = prefix + 1
            while current <= n:
                count += min(n + 1, next_prefix) - current
                current *= 10
                next_prefix *= 10
            return count

        curr = 1
        k -= 1  # starting from 1

        while k > 0:
            count = get_count(curr, n)
            if count <= k:
                curr += 1
                k -= count
            else:
                curr *= 10
                k -= 1

        return curr
```

### 🐍 Python 3: 🔥BEATS 💯 % 🎯 |✨SPACE O(1) \ JAVA | C | C++ | PYTHON| JAVASCRIPT | DART — [`Solution0440_KThSmallestInLexicographicalOrder_Approach3.py`](./Solution0440_KThSmallestInLexicographicalOrder_Approach3.py)

#### 📝 Explanation

---

---

**Intuition**

To find the k-th smallest number in lexicographical order among the numbers from 1 to n, we can think of the problem as traversing a tree. Each number can be seen as a prefix that leads to its children (numbers that start with that prefix). We can effectively "navigate" this tree to find the k-th number without generating all numbers.

**Approach**

1. **Prefix Tree Traversal**: Start with the smallest prefix (1) and traverse the tree. For each prefix, count how many numbers exist under it within the limit `n`.

2. **Count Steps**: Use a helper function `countSteps` to count how many numbers fall within the range of the current prefix. If the count is less than or equal to k, move to the next prefix. Otherwise, go deeper into the current prefix (multiply it by 10).

3. **Adjusting k**: As you move down the tree or switch prefixes, adjust k accordingly. This helps in determining how many more steps are needed to reach the k-th number.

4. **Return Result**: Once k reaches zero, the current prefix is the k-th number in lexicographical order.

**Complexity**

- **Time complexity**:
  The time complexity is approximately **O(log(n) * log(k))** due to the logarithmic depth of the tree traversal, as we effectively halve the problem size with each iteration.

- **Space complexity**:
  The space complexity is **O(1)** since we use a constant amount of space.

---

**Code Implementations**

---

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/k-th-smallest-in-lexicographical-order/solutions/6825066/)_

```python
class Solution0440_KThSmallestInLexicographicalOrder_Approach3:
    def findKthNumber(self, n: int, k: int) -> int:
        current = 1
        k -= 1

        while k > 0:
            count = self.countSteps(n, current, current + 1)
            if count <= k:
                current += 1
                k -= count
            else:
                current *= 10
                k -= 1

        return current

    def countSteps(self, n: int, curr: int, next: int) -> int:
        steps = 0
        while curr <= n:
            steps += min(n + 1, next) - curr
            curr *= 10
            next *= 10
        return steps
```
