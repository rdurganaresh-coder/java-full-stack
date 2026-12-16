[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #3097 — Shortest Subarray With OR at Least K II (Python)

## 📖 Problem Statement

You are given an array `nums` of **non-negative** integers and an integer `k`.

An array is called **special** if the bitwise `OR` of all of its elements is **at least** `k`.

Return _the length of the**shortest** **special** **non-empty** subarray of_ `nums`, _or return_ `-1` _if no special subarray exists_.

**Example 1:**

**Input:** nums = [1,2,3], k = 2

**Output:** 1

**Explanation:**

The subarray `[3]` has `OR` value of `3`. Hence, we return `1`.

**Example 2:**

**Input:** nums = [2,1,8], k = 10

**Output:** 3

**Explanation:**

The subarray `[2,1,8]` has `OR` value of `11`. Hence, we return `3`.

**Example 3:**

**Input:** nums = [1,2], k = 0

**Output:** 1

**Explanation:**

The subarray `[1]` has `OR` value of `1`. Hence, we return `1`.

**Constraints:**

  * `1 <= nums.length <= 2 * 10^5`
  * `0 <= nums[i] <= 10^9`
  * `0 <= k <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3097_ShortestSubarrayWithOrAtLeastKIi_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_3097_shortest_subarray_with_or_at_least_k_ii/Solution3097_ShortestSubarrayWithOrAtLeastKIi_Approach1_test.py) · [`Solution3097_ShortestSubarrayWithOrAtLeastKIi_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_3097_shortest_subarray_with_or_at_least_k_ii/Solution3097_ShortestSubarrayWithOrAtLeastKIi_Approach2_test.py) · [`Solution3097_ShortestSubarrayWithOrAtLeastKIi_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_3097_shortest_subarray_with_or_at_least_k_ii/Solution3097_ShortestSubarrayWithOrAtLeastKIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3097_ShortestSubarrayWithOrAtLeastKIi_Approach1.py`](./Solution3097_ShortestSubarrayWithOrAtLeastKIi_Approach1.py)

```python
class Solution3097_ShortestSubarrayWithOrAtLeastKIi_Approach1:
    def minimumSubarrayLength(self, nums: List[int], k: int) -> int:
        # Binary search on the length of subarray
        left, right = 1, len(nums)
        min_length = -1

        while left <= right:
            mid = left + (right - left) // 2

            if self._has_valid_subarray(nums, k, mid):
                min_length = mid
                right = mid - 1  # Try to find smaller length
            else:
                left = mid + 1  # Try larger length

        return min_length

    def _has_valid_subarray(
        self, nums: list, target_sum: int, window_size: int
    ) -> bool:
        # Tracks count of set bits at each position
        bit_counts = [0] * 32

        # Sliding window approach
        for right in range(len(nums)):
            # Add current number to window
            self._update_bit_counts(bit_counts, nums[right], 1)

            # Remove leftmost number if window exceeds size
            if right >= window_size:
                self._update_bit_counts(
                    bit_counts, nums[right - window_size], -1
                )

            # Check if current window is valid
            if (
                right >= window_size - 1
                and self._convert_bits_to_num(bit_counts) >= target_sum
            ):
                return True

        return False

    def _update_bit_counts(
        self, bit_counts: list, number: int, delta: int
    ) -> None:
        # Update counts for each set bit in the number
        for pos in range(32):
            if number & (1 << pos):
                bit_counts[pos] += delta

    def _convert_bits_to_num(self, bit_counts: list) -> int:
        # Convert bit counts to number using OR operation
        return sum(1 << pos for pos in range(32) if bit_counts[pos])
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3097_ShortestSubarrayWithOrAtLeastKIi_Approach2.py`](./Solution3097_ShortestSubarrayWithOrAtLeastKIi_Approach2.py)

```python
class Solution3097_ShortestSubarrayWithOrAtLeastKIi_Approach2:
    def minimumSubarrayLength(self, nums: List[int], k: int) -> int:
        min_length = float("inf")
        window_start = window_end = 0
        bit_counts = [0] * 32  # Tracks count of set bits at each position

        # Expand window until end of array
        while window_end < len(nums):
            # Add current number to window
            self._update_bit_counts(bit_counts, nums[window_end], 1)

            # Contract window while OR value is valid
            while (
                window_start <= window_end
                and self._convert_bits_to_num(bit_counts) >= k
            ):
                # Update minimum length found so far
                min_length = min(min_length, window_end - window_start + 1)

                # Remove leftmost number and shrink window
                self._update_bit_counts(bit_counts, nums[window_start], -1)
                window_start += 1

            window_end += 1

        return -1 if min_length == float("inf") else min_length

    def _update_bit_counts(
        self, bit_counts: list, number: int, delta: int
    ) -> None:
        # Update counts for each set bit in the number
        for pos in range(32):
            if number & (1 << pos):
                bit_counts[pos] += delta

    def _convert_bits_to_num(self, bit_counts: list) -> int:
        # Convert bit counts to number using OR operation
        result = 0
        for pos in range(32):
            if bit_counts[pos]:
                result |= 1 << pos
        return result
```

### 🐍 Python 3: ✅ 8 Simple Lines of Code — [`Solution3097_ShortestSubarrayWithOrAtLeastKIi_Approach3.py`](./Solution3097_ShortestSubarrayWithOrAtLeastKIi_Approach3.py)

#### 📝 Explanation

Time complexity: $$O(n)$$. Space complexity: $$O(1)$$.

_Explanation source: [original post](https://leetcode.com/problems/shortest-subarray-with-or-at-least-k-ii/solutions/6030030/)_

```python
class Solution3097_ShortestSubarrayWithOrAtLeastKIi_Approach3:
    def minimumSubarrayLength(self, a: List[int], k: int) -> int:
        res, z, p1 = inf, Counter(), 0
        for p2 in range(len(a)):
            z.update(i for i,c in enumerate(bin(a[p2])[:1:-1]) if c=='1')
            while p1<=p2 and sum(1<<i for i,f in z.items() if f)>=k:
                res = min(res, p2-p1+1)
                z.update({i:-1 for i,c in enumerate(bin(a[p1])[:1:-1]) if c=='1'})
                p1 += 1

        return res==inf and -1 or res
```
