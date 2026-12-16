[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #3560 — Find Minimum Log Transportation Cost (Python)

## 📖 Problem Statement

You are given integers `n`, `m`, and `k`.

There are two logs of lengths `n` and `m` units, which need to be transported in three trucks where each truck can carry one log with length **at most** `k` units.

You may cut the logs into smaller pieces, where the cost of cutting a log of length `x` into logs of length `len1` and `len2` is `cost = len1 * len2` such that `len1 + len2 = x`.

Return the **minimum total cost** to distribute the logs onto the trucks. If the logs don't need to be cut, the total cost is 0.

**Example 1:**

**Input:** n = 6, m = 5, k = 5

**Output:** 5

**Explanation:**

Cut the log with length 6 into logs with length 1 and 5, at a cost equal to `1 * 5 == 5`. Now the three logs of length 1, 5, and 5 can fit in one truck each.

**Example 2:**

**Input:** n = 4, m = 4, k = 6

**Output:** 0

**Explanation:**

The two logs can fit in the trucks already, hence we don't need to cut the logs.

**Constraints:**

  * `2 <= k <= 10^5`
  * `1 <= n, m <= 2 * k`
  * The input is generated such that it is always possible to transport the logs.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3560_FindMinimumLogTransportationCost_Approach1_test.py`](../../../../../../test/python/math_bits/lc_3560_find_minimum_log_transportation_cost/Solution3560_FindMinimumLogTransportationCost_Approach1_test.py) · [`Solution3560_FindMinimumLogTransportationCost_Approach2_test.py`](../../../../../../test/python/math_bits/lc_3560_find_minimum_log_transportation_cost/Solution3560_FindMinimumLogTransportationCost_Approach2_test.py) · [`Solution3560_FindMinimumLogTransportationCost_Approach3_test.py`](../../../../../../test/python/math_bits/lc_3560_find_minimum_log_transportation_cost/Solution3560_FindMinimumLogTransportationCost_Approach3_test.py)

### 🐍 Python 1: ✅Simple O(1) Solution | Explanation | Java | C++ | Python |✨ — [`Solution3560_FindMinimumLogTransportationCost_Approach1.py`](./Solution3560_FindMinimumLogTransportationCost_Approach1.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->

**Step 1: If any dimension is zero (invalid bar or cut), return 0 as no cost is incurred.**

---

**Step 2: Initialize `ans` to store the total cutting cost.**

---

**Step 3: If both `n` and `m` are less than or equal to `k`, the logs already fit — no cut needed.**

---

**Step 4: If only the first log `m` exceeds `k`, calculate the cost for cutting it.**

- Need `(m - k)` cut units to bring length to `k`.
- Each cut costs `k`.

---

**Step 5: If only the second log `n` exceeds `k`, calculate the cost for cutting it similarly.**

---

---

**Step 6: Return the total cost.**

**Complexity**

- Time complexity: O(1)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
**Upvote Buddy If helps...**

_Explanation source: [original post](https://leetcode.com/problems/find-minimum-log-transportation-cost/solutions/6778424/)_

```python
class Solution3560_FindMinimumLogTransportationCost_Approach1:
    def minCuttingCost(self, n: int, m: int, k: int) -> int:

        ans = 0

        if m <= k and n <= k:
            return 0

        if m > k and n <= k:
            ans += (m - k) * k
        if n > k and m <= k:
            ans += (n - k) * k


        return ans
```

### 🐍 Python 2: Simple one line solution.  O(1) — [`Solution3560_FindMinimumLogTransportationCost_Approach2.py`](./Solution3560_FindMinimumLogTransportationCost_Approach2.py)

```python
class Solution3560_FindMinimumLogTransportationCost_Approach2:
    def minCuttingCost(self, n: int, m: int, k: int) -> int:
        return max(n - k, m - k, 0) * k
```

### 🐍 Python 3: ✅ Beats 100% with O(1) Time and Space Complexity — [`Solution3560_FindMinimumLogTransportationCost_Approach3.py`](./Solution3560_FindMinimumLogTransportationCost_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
- We have two logs of lengths n and m.
- Each truck can carry a log of maximum length k.
- If a log's length exceeds k, it must be cut.
- Cutting a log of length x into len1 and len2 costs len1 * len2.
- Goal: Minimize total cutting cost so the logs fit in 3 trucks.

**Approach**

<!-- Describe your approach to solving the problem. -->
- If a log’s length ≤ k, no cuts are needed (cost = 0).
- If a log’s length > k, we estimate the cost using:
- pow(k, n/k) to simulate breaking into equal parts.
- max(1, leftover) to include the remaining piece.
- This is a mathematical approximation, not exhaustive.

**Complexity**

- Time complexity: O(1)
    **Only arithmetic operations, no loops or recursion.**

Space Complexity:
- Space complexity: O(1)
    **No additional data structures used.**
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-minimum-log-transportation-cost/solutions/7967816/)_

```python
class Solution3560_FindMinimumLogTransportationCost_Approach3:
    def minCuttingCost(self, n: int, m: int, k: int) -> int:
        cost = 0

        if n > k:
            parts = n // k
            leftover = n - parts * k
            cost += int(k ** parts) * max(1, leftover)

        if m > k:
            parts = m // k
            leftover = m - parts * k
            cost += int(k ** parts) * max(1, leftover)

        return cost
```
