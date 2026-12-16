[← Back to Dynamic Programming](../../README.md)

# 🧩 #2945 — Find Maximum Non-decreasing Array Length (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`.

You can perform any number of operations, where each operation involves selecting a **subarray** of the array and replacing it with the **sum** of its elements. For example, if the given array is `[1,3,5,6]` and you select subarray `[3,5]` the array will convert to `[1,8,6]`.

Return _the_** _maximum_** _length of a_** _non-decreasing_** _array that can be made after applying operations._

A **subarray** is a contiguous **non-empty** sequence of elements within an array.

**Example 1:**
    
    
    **Input:** nums = [5,2,2]
    **Output:** 1
    **Explanation:** This array with length 3 is not non-decreasing.
    We have two ways to make the array length two.
    First, choosing subarray [2,2] converts the array to [5,4].
    Second, choosing subarray [5,2] converts the array to [7,2].
    In these two ways the array is not non-decreasing.
    And if we choose subarray [5,2,2] and replace it with [9] it becomes non-decreasing. 
    So the answer is 1.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3,4]
    **Output:** 4
    **Explanation:** The array is non-decreasing. So the answer is 4.
    

**Example 3:**
    
    
    **Input:** nums = [4,3,2,6]
    **Output:** 3
    **Explanation:** Replacing [3,2] with [5] converts the given array to [4,5,6] that is non-decreasing.
    Because the given array is not non-decreasing, the maximum possible answer is 3.

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2945_FindMaximumNonDecreasingArrayLength_test.py`](../../../../../../test/python/dp/lc_2945_find_maximum_non_decreasing_array_length/Solution2945_FindMaximumNonDecreasingArrayLength_test.py)

### 🐍 Python 1: 🚀 [Java/C++/Python] Optimal O(N) Greedy Monotonic Deque DP | 100% Beat Rate — [`Solution2945_FindMaximumNonDecreasingArrayLength.py`](./Solution2945_FindMaximumNonDecreasingArrayLength.py)

#### 📝 Explanation

**Intuition**

To maximize the number of elements in the non-decreasing array, we must greedily minimize the value of the last merged block.

If the last partition cut was made at index $j$, the last block's sum is:
$$\text{block\_sum} = S[i] - S[j]$$
For the array to remain non-decreasing, this block must be $\ge \text{last}[j]$:
$$S[i] - S[j] \ge \text{last}[j] \iff S[i] \ge S[j] + \text{last}[j]$$

Because $S[j] + \text{last}[j]$ is strictly non-decreasing with $j$, finding the largest valid $j$ can be maintained using a **Monotonic Deque** in amortized $\mathcal{O}(1)$ time.

**Approach**

1. **Prefix Sums**: Compute $S[i] = \sum_{k=0}^{i-1} \text{nums}[k]$ in `long`.
2. **DP Arrays**:
   - `dp[i]`: Maximum length achievable from prefix `nums[0..i-1]`.
   - `last[i]`: Smallest possible value of the last element in that partition.
3. **Monotonic Deque**:
   - Pop elements from the front as long as $S[\text{next}] + \text{last}[\text{next}] \le S[i]$.
   - The front of the deque is our optimal split index $j$.
   - Set $\text{dp}[i] = \text{dp}[j] + 1$ and $\text{last}[i] = S[i] - S[j]$.
   - Before inserting $i$ at the back, maintain monotonicity by popping back elements where $S[\text{back}] + \text{last}[\text{back}] \ge S[i] + \text{last}[i]$.

**Complexity**

- Time complexity: $$\mathcal{O}(N)$$ — Each element enters and leaves the deque at most once. (~25ms in Java).
- Space complexity: $$\mathcal{O}(N)$$ for state arrays.

**Comparison of All Approaches**

| Approach | Time Complexity | Space Complexity | Status |
| :--- | :--- | :--- | :--- |
| Standard DP Search | $\mathcal{O}(N^2)$ | $\mathcal{O}(N)$ | TLE ($10^{10}$ ops) |
| Binary Search + DP | $\mathcal{O}(N \log N)$ | $\mathcal{O}(N)$ | Accepted (~90ms) |
| Monotonic Deque DP | $\mathcal{O}(N)$ | $\mathcal{O}(N)$ | **Accepted (~25ms)** |

**Code (C++)**

**Code (Java)**

**Code (Python)**

**Upvote CTA**

_Explanation source: [original post](https://leetcode.com/problems/find-maximum-non-decreasing-array-length/solutions/8513547/)_

```python
from collections import deque

class Solution2945_FindMaximumNonDecreasingArrayLength:
    def findMaximumLength(self, nums: List[int]) -> int:
        n = len(nums)
        prefix = [0] * (n + 1)
        for i in range(n):
            prefix[i + 1] = prefix[i] + nums[i]

        dp = [0] * (n + 1)
        last = [0] * (n + 1)

        # Deque of indices j
        q = deque([0])

        for i in range(1, n + 1):
            while len(q) > 1 and prefix[q[1]] + last[q[1]] <= prefix[i]:
                q.popleft()

            j = q[0]
            dp[i] = dp[j] + 1
            last[i] = prefix[i] - prefix[j]

            cur_val = prefix[i] + last[i]
            while q and prefix[q[-1]] + last[q[-1]] >= cur_val:
                q.pop()

            q.append(i)

        return dp[n]
```
