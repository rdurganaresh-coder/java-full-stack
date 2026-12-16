[← Back to Dynamic Programming](../../README.md)

# 🧩 #975 — Odd Even Jump (Python)

## 📖 Problem Statement

You are given an integer array `arr`. From some starting index, you can make a series of jumps. The (1^st, 3^rd, 5^th, ...) jumps in the series are called **odd-numbered jumps** , and the (2^nd, 4^th, 6^th, ...) jumps in the series are called **even-numbered jumps**. Note that the **jumps** are numbered, not the indices.

You may jump forward from index `i` to index `j` (with `i < j`) in the following way:

  * During **odd-numbered jumps** (i.e., jumps 1, 3, 5, ...), you jump to the index `j` such that `arr[i] <= arr[j]` and `arr[j]` is the smallest possible value. If there are multiple such indices `j`, you can only jump to the **smallest** such index `j`.
  * During **even-numbered jumps** (i.e., jumps 2, 4, 6, ...), you jump to the index `j` such that `arr[i] >= arr[j]` and `arr[j]` is the largest possible value. If there are multiple such indices `j`, you can only jump to the **smallest** such index `j`.
  * It may be the case that for some index `i`, there are no legal jumps.



A starting index is **good** if, starting from that index, you can reach the end of the array (index `arr.length - 1`) by jumping some number of times (possibly 0 or more than once).

Return _the number of**good** starting indices_.

**Example 1:**
    
    
    **Input:** arr = [10,13,12,14,15]
    **Output:** 2
    **Explanation:** 
    From starting index i = 0, we can make our 1st jump to i = 2 (since arr[2] is the smallest among arr[1], arr[2], arr[3], arr[4] that is greater or equal to arr[0]), then we cannot jump any more.
    From starting index i = 1 and i = 2, we can make our 1st jump to i = 3, then we cannot jump any more.
    From starting index i = 3, we can make our 1st jump to i = 4, so we have reached the end.
    From starting index i = 4, we have reached the end already.
    In total, there are 2 different starting indices i = 3 and i = 4, where we can reach the end with some number of
    jumps.
    

**Example 2:**
    
    
    **Input:** arr = [2,3,1,1,4]
    **Output:** 3
    **Explanation:** 
    From starting index i = 0, we make jumps to i = 1, i = 2, i = 3:
    During our 1st jump (odd-numbered), we first jump to i = 1 because arr[1] is the smallest value in [arr[1], arr[2], arr[3], arr[4]] that is greater than or equal to arr[0].
    During our 2nd jump (even-numbered), we jump from i = 1 to i = 2 because arr[2] is the largest value in [arr[2], arr[3], arr[4]] that is less than or equal to arr[1]. arr[3] is also the largest value, but 2 is a smaller index, so we can only jump to i = 2 and not i = 3
    During our 3rd jump (odd-numbered), we jump from i = 2 to i = 3 because arr[3] is the smallest value in [arr[3], arr[4]] that is greater than or equal to arr[2].
    We can't jump from i = 3 to i = 4, so the starting index i = 0 is not good.
    In a similar manner, we can deduce that:
    From starting index i = 1, we jump to i = 4, so we reach the end.
    From starting index i = 2, we jump to i = 3, and then we can't jump anymore.
    From starting index i = 3, we jump to i = 4, so we reach the end.
    From starting index i = 4, we are already at the end.
    In total, there are 3 different starting indices i = 1, i = 3, and i = 4, where we can reach the end with some
    number of jumps.
    

**Example 3:**
    
    
    **Input:** arr = [5,1,3,4,2]
    **Output:** 3
    **Explanation:** We can reach the end from starting indices 1, 2, and 4.
    

**Constraints:**

  * `1 <= arr.length <= 2 * 10^4`
  * `0 <= arr[i] < 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0975_OddEvenJump_test.py`](../../../../../../test/python/dp/lc_0975_odd_even_jump/Solution0975_OddEvenJump_test.py)

### 🐍 Python 1: Beats 60%🔥🔥Detailed Explanation✅✅ Monotonic Stack🧠🧠TC: O(N LogN)⚡️⚡️ — [`Solution0975_OddEvenJump.py`](./Solution0975_OddEvenJump.py)

#### 📝 Explanation

@lee215's approach explained in Python

----

The Last Loop Explanation:

**Explanation**

1. **Initialize `higher` and `lower` arrays**:
   - These arrays track whether a jump is possible from index `i` to the end.
   - `higher[i] = 1` means that from index `i`, an odd jump (jump to a higher or equal value) can eventually reach the last index.
   - `lower[i] = 1` means that from index `i`, an even jump (jump to a lower or equal value) can eventually reach the last index.
   - Both arrays are initially set to `0` (meaning not reachable).

2. **Set the last index as always reachable**:

   - The last element is always a valid endpoint, so both `higher` and `lower` at the last index are set to `1`.

3. **Iterate backwards through the array (`i` goes from `n-2` to `0`)**:

   - This ensures that we process each element starting from the second-to-last and moving toward the beginning.

4. **Determine if `i` can reach the end via odd or even jumps**:

   - If `next_higher[i]` is a valid index, then `higher[i]` inherits the value of `lower[next_higher[i]]`. This means:
     - If we land at `next_higher[i]` using an odd jump, we check if an even jump from there can reach the end.
   - Similarly, `lower[i] = higher[next_lower[i]]`:
     - If we land at `next_lower[i]` using an even jump, we check if an odd jump from there can reach the end.

5. **Return the total number of starting indices where an odd jump can reach the end**:

   - Since every valid jump sequence must start with an odd jump, we count how many indices `i` have `higher[i] == 1`.

---

**Summary**

- This loop propagates reachability from the end of the array backward.
- If a position can reach the last index via an odd jump, it contributes to the final count.
- The result is the number of indices where an odd jump can eventually reach the last index.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem requires us to determine how many starting indices in an array allow us to reach the last index by alternating between odd and even jumps.

1. **Odd jumps** must go to the smallest index with a greater or equal value.
2. **Even jumps** must go to the smallest index with a lesser or equal value.

We can solve this efficiently by precomputing the next indices for odd and even jumps using a monotonic stack and then using dynamic programming to count valid starting positions.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. **Precompute jump destinations:**
   - Use sorting and a **monotonic stack** to determine `next_higher[i]` (where odd jumps go) and `next_lower[i]` (where even jumps go).
   - Sort the array by value for `next_higher` and by negative value for `next_lower`, maintaining order of indices.

2. **Use Dynamic Programming to count valid paths:**
   - `higher[i]` tells whether starting from `i` with an odd jump can reach the end.
   - `lower[i]` tells whether starting from `i` with an even jump can reach the end.
   - We iterate **backward** to propagate reachability from the last index.
   - A position is valid if an odd jump (`higher[i]`) can reach the end.

3. **Return the count of indices where `higher[i] == 1`.**

**Complexity**

- **Time complexity:**
  - Sorting takes **O(n log n)**.
  - The stack operations are **O(n)**.
  - The final DP step is **O(n)**.
  - Overall, **O(n log n)**.

- **Space complexity:**
  - We use `next_higher`, `next_lower`, `higher`, and `lower`, each of size **O(n)**.
  - The stack takes **O(n)** in the worst case.
  - Overall, **O(n)**.

_Explanation source: [original post](https://leetcode.com/problems/odd-even-jump/solutions/6604843/)_

```python
class Solution0975_OddEvenJump:
    def oddEvenJumps(self, A):
        n = len(A)
        next_higher, next_lower = [0] * n, [0] * n

        # Compute next_higher using sorted values and monotonic stack
        stack = []
        for a, i in sorted([a, i] for i, a in enumerate(A)):
            while stack and stack[-1] < i:
                next_higher[stack.pop()] = i
            stack.append(i)

        # Compute next_lower using sorted negative values and monotonic stack
        stack = []
        for a, i in sorted([-a, i] for i, a in enumerate(A)):
            while stack and stack[-1] < i:
                next_lower[stack.pop()] = i
            stack.append(i)

        # DP arrays to track valid paths
        higher, lower = [0] * n, [0] * n
        higher[-1] = lower[-1] = 1  # Last index is always reachable

        for i in range(n - 1)[::-1]:
            higher[i] = lower[next_higher[i]] if next_higher[i] else 0
            lower[i] = higher[next_lower[i]] if next_lower[i] else 0

        return sum(higher)
```
