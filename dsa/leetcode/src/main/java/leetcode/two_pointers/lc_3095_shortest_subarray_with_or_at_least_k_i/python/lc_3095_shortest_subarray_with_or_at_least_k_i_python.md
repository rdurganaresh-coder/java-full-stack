[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #3095 — Shortest Subarray With OR at Least K I (Python)

## 📖 Problem Statement

You are given an array `nums` of **non-negative** integers and an integer `k`.

An array is called **special** if the bitwise `OR` of all of its elements is **at least** `k`.

Return _the length of the**shortest** **special** **non-empty** subarray of_ `nums`, _or return_ `-1` _if no special subarray exists_.

**Example 1:**

**Input:** nums = [1,2,3], k = 2

**Output:** 1

**Explanation:**

The subarray `[3]` has `OR` value of `3`. Hence, we return `1`.

Note that `[2]` is also a special subarray.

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

  * `1 <= nums.length <= 50`
  * `0 <= nums[i] <= 50`
  * `0 <= k < 64`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3095_ShortestSubarrayWithOrAtLeastKI_test.py`](../../../../../../test/python/two_pointers/lc_3095_shortest_subarray_with_or_at_least_k_i/Solution3095_ShortestSubarrayWithOrAtLeastKI_test.py)

### 🐍 Python 1: Optimal Solution beats 100% 😉 — [`Solution3095_ShortestSubarrayWithOrAtLeastKI.py`](./Solution3095_ShortestSubarrayWithOrAtLeastKI.py)

#### 📝 Explanation

**Intuition**

- We want the shortest subarray such the bitwise OR of its elements is ≥ k.
- Since OR accumulates bits permanently and is not reversible, we cannot shrink a sliding window like with sum.
- The simplest approach is to try every possible starting index and expand to the right until the OR reaches or exceeds k.

**Approach**

Initialize ``ans = inf.``
- For each starting index left in nums:
Initialize ``temp = 0.``
- Expand right from left to the end of the array:
Compute temp |= nums[right].
- If temp ≥ k:
Update ans = min(ans, right - left + 1).
Break (no need to expand further from this start).

After checking all starting indices, return ans (or -1 if no subarray satisfies the condition).

**Complexity**

- Time complexity: **O(n²)** — for each start index, we may scan up to n elements.

- Space complexity: **O(1)** — only a few variables (temp, ans, left, right) are used.

_Explanation source: [original post](https://leetcode.com/problems/shortest-subarray-with-or-at-least-k-i/solutions/7188630/)_

```python
class Solution3095_ShortestSubarrayWithOrAtLeastKI:
    def minimumSubarrayLength(self, nums: List[int], k: int) -> int:
        n = len(nums)
        ans = inf

        for left in range(n):
            temp = 0
            for right in range(left,n):
                temp |= nums[right]

                if temp>=k:
                    ans = min(ans,right-left+1)
                    break

        return ans if ans!=inf else -1
```
