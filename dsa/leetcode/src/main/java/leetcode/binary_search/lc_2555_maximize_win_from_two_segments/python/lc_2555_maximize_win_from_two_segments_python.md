[← Back to Binary Search](../../README.md)

# 🧩 #2555 — Maximize Win From Two Segments (Python)

## 📖 Problem Statement

There are some prizes on the **X-axis**. You are given an integer array `prizePositions` that is **sorted in non-decreasing order** , where `prizePositions[i]` is the position of the `i^th` prize. There could be different prizes at the same position on the line. You are also given an integer `k`.

You are allowed to select two segments with integer endpoints. The length of each segment must be `k`. You will collect all prizes whose position falls within at least one of the two selected segments (including the endpoints of the segments). The two selected segments may intersect.

  * For example if `k = 2`, you can choose segments `[1, 3]` and `[2, 4]`, and you will win any prize i that satisfies `1 <= prizePositions[i] <= 3` or `2 <= prizePositions[i] <= 4`.



Return _the**maximum** number of prizes you can win if you choose the two segments optimally_.

**Example 1:**
    
    
    **Input:** prizePositions = [1,1,2,2,3,3,5], k = 2
    **Output:** 7
    **Explanation:** In this example, you can win all 7 prizes by selecting two segments [1, 3] and [3, 5].
    

**Example 2:**
    
    
    **Input:** prizePositions = [1,2,3,4], k = 0
    **Output:** 2
    **Explanation:** For this example, **one choice** for the segments is [3, 3] and [4, 4], and you will be able to get 2 prizes. 
    

**Constraints:**

  * `1 <= prizePositions.length <= 10^5`
  * `1 <= prizePositions[i] <= 10^9`
  * `0 <= k <= 10^9 `
  * `prizePositions` is sorted in non-decreasing order.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2555_MaximizeWinFromTwoSegments_Approach1_test.py`](../../../../../../test/python/binary_search/lc_2555_maximize_win_from_two_segments/Solution2555_MaximizeWinFromTwoSegments_Approach1_test.py) · [`Solution2555_MaximizeWinFromTwoSegments_Approach2_test.py`](../../../../../../test/python/binary_search/lc_2555_maximize_win_from_two_segments/Solution2555_MaximizeWinFromTwoSegments_Approach2_test.py)

### 🐍 Python 1: Optimized DP solution 🔥 → Beats 97% — [`Solution2555_MaximizeWinFromTwoSegments_Approach1.py`](./Solution2555_MaximizeWinFromTwoSegments_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

Each segment can collect prizes that lie within a distance $$k$$.
We are allowed to choose two segments, but a prize can be counted only once.

So the idea is:
- Pick one good segment
- Then pick another good segment after it

To do this efficiently:
- We keep track of the best single segment we have seen so far.
- When we form a new segment, we combine it with that best previous one.

This way, we always get the maximum total without double-counting prizes.

---

**Approach**

<!-- Describe your approach to solving the problem. -->

1.	$$Early$$ $$check$$: If two segments together can already cover all prizes, return the total number of prizes.

2.	Use a $$sliding$$ $$window$$
- Move two pointers (`left` and `right`) to form a valid segment where
`prizePositions[right] - prizePositions[left] <= k`
- The size of this window is how many prizes the current segment can collect.

3.	$$Dynamic$$ $$Programming$$ $$(DP)$$
- `dp[i]` stores the maximum prizes we can collect using one segment from the first $$i$$ prizes.
- When we are at index `right`, we update:
    - The best answer by combining the `current segment` with `dp[left]`
    - The $$DP$$ value for future segments

4.	Keep updating the maximum answer as we scan through the array once.

**Why this works**

- The sliding window guarantees each segment is valid.
- The DP ensures we never reuse prizes from the same positions.
- Every prize is processed only once, making the solution fast.

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

---

_Explanation source: [original post](https://leetcode.com/problems/maximize-win-from-two-segments/solutions/7437782/)_

```python
class Solution2555_MaximizeWinFromTwoSegments_Approach1:
    def maximizeWin(self, prizePositions: List[int], k: int) -> int:
        n = len(prizePositions)
        dp = [0] * (n + 1)

        if prizePositions[-1] - prizePositions[0] <= 2 * k:
            return n

        res = 0
        left = 0
        for right in range(n):
            while prizePositions[right] - prizePositions[left] > k:
                left += 1
            window = right - left + 1
            res = max(res, dp[left] + window)
            dp[right + 1] = max(dp[right], window)
        return res
```

### 🐍 Python 2: Sliding window + memoize best segment to left (dp) — [`Solution2555_MaximizeWinFromTwoSegments_Approach2.py`](./Solution2555_MaximizeWinFromTwoSegments_Approach2.py)

#### 📝 Explanation

**Intuition**

What if we just had to choose just one segment? We could very well do with just a sliding window.

Now, we need to choose 2 segments.

What if while sliding our segment window, we kept track of the best segment seen _before_ the start of our current segment?

Then, our best 2 segments at any stop point would be:
`maximum = max(maximum, current_segment + previous_best_segment)`

**Complexity**

- Time complexity: O(n), single scan
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n) for the memo
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximize-win-from-two-segments/solutions/8460563/)_

```python
class Solution2555_MaximizeWinFromTwoSegments_Approach2:
    def maximizeWin(self, prizePositions: List[int], k: int) -> int:
        maximal = 0
        n = len(prizePositions)

        dp = [0] * n # dp[n] => max segment ending at or before n

        start = 0
        for end in range(n):
            while prizePositions[end] - prizePositions[start] > k:
                start += 1 # fit segment to width <= k

            segment_reward = end - start + 1
            dp[end] = max(dp[end-1], segment_reward)

            best_left = 0 if start == 0 else dp[start-1]
            maximal = max(maximal, best_left + segment_reward)

        return maximal
```
