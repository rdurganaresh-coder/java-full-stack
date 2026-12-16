[← Back to Trees & Tries](../../README.md)

# 🧩 #1803 — Count Pairs With XOR in a Range (Python)

## 📖 Problem Statement

Given a **(0-indexed)** integer array `nums` and two integers `low` and `high`, return _the number of**nice pairs**_.

A **nice pair** is a pair `(i, j)` where `0 <= i < j < nums.length` and `low <= (nums[i] XOR nums[j]) <= high`.

**Example 1:**
    
    

    **Input:** nums = [1,4,2,7], low = 2, high = 6

    **Output:** 6

    **Explanation:** All nice pairs (i, j) are as follows:

        - (0, 1): nums[0] XOR nums[1] = 5 

        - (0, 2): nums[0] XOR nums[2] = 3

        - (0, 3): nums[0] XOR nums[3] = 6

        - (1, 2): nums[1] XOR nums[2] = 6

        - (1, 3): nums[1] XOR nums[3] = 3

        - (2, 3): nums[2] XOR nums[3] = 5

    

**Example 2:**
    
    

    **Input:** nums = [9,8,4,2,1], low = 5, high = 14

    **Output:** 8

    **Explanation:** All nice pairs (i, j) are as follows:

    ​​​​​    - (0, 2): nums[0] XOR nums[2] = 13

        - (0, 3): nums[0] XOR nums[3] = 11

        - (0, 4): nums[0] XOR nums[4] = 8

        - (1, 2): nums[1] XOR nums[2] = 12

        - (1, 3): nums[1] XOR nums[3] = 10

        - (1, 4): nums[1] XOR nums[4] = 9

        - (2, 3): nums[2] XOR nums[3] = 6

        - (2, 4): nums[2] XOR nums[4] = 5

**Constraints:**

  * `1 <= nums.length <= 2 * 10^4`
  * `1 <= nums[i] <= 2 * 10^4`
  * `1 <= low <= high <= 2 * 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1803_CountPairsWithXorInARange_test.py`](../../../../../../test/python/trees/lc_1803_count_pairs_with_xor_in_a_range/Solution1803_CountPairsWithXorInARange_test.py)

### 🐍 Python 1: Binary Trie for Counting XOR Pairs — [`Solution1803_CountPairsWithXorInARange.py`](./Solution1803_CountPairsWithXorInARange.py)

#### 📝 Explanation

**Intuition**

We need to count pairs `(i, j)` such that:

`low <= nums[i] XOR nums[j] <= high`

Instead of counting the range directly, we can calculate:

`count(XOR <= high) - count(XOR < low)`

For `count(XOR <= limit)`, we use a **Binary Trie**.

While traversing the bits of a number, we compare its XOR with `limit` from the most significant bit to the least significant bit.

Each Trie node stores `c`, the number of previously inserted numbers passing through that node. This allows us to count how many numbers produce an XOR within the required limit without checking every pair.

**Approach**

1. Define a Binary Trie where each node has:
   - `children[0]` for bit `0`.
   - `children[1]` for bit `1`.
   - `c` representing the number of inserted values passing through the node.
2. For each number `num`, `cle(num, lim)` counts how many previously inserted numbers produce:
   `num XOR x <= lim`.
3. Process bits from the most significant bit to the least significant bit.
4. At each bit:
   - Let `b` be the current bit of `num`.
   - Let `lb` be the current bit of `lim`.
5. If `lb == 1`:
   - We can choose the Trie branch that makes the current XOR bit `0`, because `0 < 1`. All numbers in that branch are automatically smaller than the limit at this bit, so add their count.
   - Then continue through the branch that produces XOR bit `1`, keeping the XOR prefix equal to the limit.
6. If `lb == 0`:
   - We must choose the branch that produces XOR bit `0`; choosing `1` would make the XOR larger than the limit.
7. After processing all bits, add the count at the remaining Trie node because those numbers produce an XOR exactly equal to the limit.
8. Insert the current number into the Trie only **after** counting, ensuring that every pair is counted once.
9. Calculate:
   - `count(high)` → pairs with XOR `<= high`.
   - `count(low - 1)` → pairs with XOR `< low`.
10. Return their difference.

**Complexity**

- **Time complexity:** $$O(n \cdot B)$$
  Where `B` is the number of bits used to represent the numbers. Each number is queried and inserted using `B` bits. With a fixed 16-bit range, this is effectively $$O(n)$$.

- **Space complexity:** $$O(nB)$$
  The Binary Trie can contain up to `O(nB)` nodes.

**⭐ If this solution helped you, please **consider upvoting** it!**

_Explanation source: [original post](https://leetcode.com/problems/count-pairs-with-xor-in-a-range/solutions/8492475/)_

```python
class Node:
    def __init__(self):
        self.children = [None, None]
        self.c = 0


class Trie:
    def __init__(self):
        self.root = Node()

    def insert(self, num):
        node = self.root

        for i in range(15, -1, -1):
            b = (num >> i) & 1

            if node.children[b] is None:
                node.children[b] = Node()

            node = node.children[b]
            node.c += 1

    def cle(self, num, lim):
        node = self.root
        op = 0

        for i in range(15, -1, -1):
            if node is None:
                break

            b = (num >> i) & 1
            lb = (lim >> i) & 1

            if lb == 1:
                if node.children[b] is not None:
                    op += node.children[b].c

                node = node.children[1 - b]

            else:
                node = node.children[b]

        if node is not None:
            op += node.c

        return op


class Solution1803_CountPairsWithXorInARange:
    def countPairs(self, nums: List[int], low: int, high: int) -> int:

        def count(lim):
            if lim < 0:
                return 0

            t = Trie()
            op = 0

            for i in nums:
                op += t.cle(i, lim)
                t.insert(i)

            return op

        return count(high) - count(low - 1)
```
