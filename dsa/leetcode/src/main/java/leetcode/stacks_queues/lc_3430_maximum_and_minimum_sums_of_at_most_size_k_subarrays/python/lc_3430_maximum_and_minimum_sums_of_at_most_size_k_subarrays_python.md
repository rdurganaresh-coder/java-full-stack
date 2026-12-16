[← Back to Stacks & Queues](../../README.md)

# 🧩 #3430 — Maximum and Minimum Sums of at Most Size K Subarrays (Python)

## 📖 Problem Statement

You are given an integer array `nums` and a **positive** integer `k`. Return the sum of the **maximum** and **minimum** elements of all subarrays with **at most** `k` elements.

**Example 1:**

**Input:** nums = [1,2,3], k = 2

**Output:** 20

**Explanation:**

The subarrays of `nums` with at most 2 elements are:

**Subarray** | Minimum | Maximum | Sum  
---|---|---|---  
`[1]` | 1 | 1 | 2  
`[2]` | 2 | 2 | 4  
`[3]` | 3 | 3 | 6  
`[1, 2]` | 1 | 2 | 3  
`[2, 3]` | 2 | 3 | 5  
**Final Total** |  |  | 20  
  
The output would be 20.

**Example 2:**

**Input:** nums = [1,-3,1], k = 2

**Output:** -6

**Explanation:**

The subarrays of `nums` with at most 2 elements are:

**Subarray** | Minimum | Maximum | Sum  
---|---|---|---  
`[1]` | 1 | 1 | 2  
`[-3]` | -3 | -3 | -6  
`[1]` | 1 | 1 | 2  
`[1, -3]` | -3 | 1 | -2  
`[-3, 1]` | -3 | 1 | -2  
**Final Total** |  |  | -6  
  
The output would be -6.

**Constraints:**

  * `1 <= nums.length <= 80000`
  * `1 <= k <= nums.length`
  * `-10^6 <= nums[i] <= 10^6`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3430_MaximumAndMinimumSumsOfAtMostSizeKSubarrays_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_3430_maximum_and_minimum_sums_of_at_most_size_k_subarrays/Solution3430_MaximumAndMinimumSumsOfAtMostSizeKSubarrays_Approach1_test.py) · [`Solution3430_MaximumAndMinimumSumsOfAtMostSizeKSubarrays_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_3430_maximum_and_minimum_sums_of_at_most_size_k_subarrays/Solution3430_MaximumAndMinimumSumsOfAtMostSizeKSubarrays_Approach2_test.py) · [`Solution3430_MaximumAndMinimumSumsOfAtMostSizeKSubarrays_Approach3_test.py`](../../../../../../test/python/stacks_queues/lc_3430_maximum_and_minimum_sums_of_at_most_size_k_subarrays/Solution3430_MaximumAndMinimumSumsOfAtMostSizeKSubarrays_Approach3_test.py)

### 🐍 Python 1: Similar to "2104. Sum of Subarray Ranges" but with atmost k | Beginner Friendly | Visual Explanation — [`Solution3430_MaximumAndMinimumSumsOfAtMostSizeKSubarrays_Approach1.py`](./Solution3430_MaximumAndMinimumSumsOfAtMostSizeKSubarrays_Approach1.py)

#### 📝 Explanation

**Intuition**

- Prerequisite : Solve [907 - Sum of Subarray Minimums](https://leetcode.com/problems/sum-of-subarray-minimums/description/) and [2104 - Sum of Subarray Ranges](https://leetcode.com/problems/sum-of-subarray-ranges/description/) to get better idea for this.

- Whenever problem demands minimum or maximum for **sub-arrays** then go with **monotonic queue/stack**

- **Critical Observation**

- **Pop Operation**:
  - When we pop a value from the stack, it indicates that this value is no longer valid for subarrays beyond the current position.
  - The popped value's range of influence (where it is the **minimum** or **maximum**) is defined by:
    - **Left Bound**: The next smaller or larger element to the left.
    - **Right Bound**: The next smaller or larger element to the right.
  - Using this range, we determine all subarrays where the element contributes as the minimum or maximum.

- For each element, its total contribution can be calculated as:
**(number of sub_arrays of size atmost k where element is minimum) * element** + **(number of sub_arrays of size atmost k where element is maximum) * element**

**How It Works**

**1. `find_number_of_subarrays(l, r, k)`**

Calculates the number of subarrays where the current element contributes as either the minimum or maximum.

- **Parameters**:
  - `l`: Number of valid subarrays to the **left** of the element.
  - `r`: Number of valid subarrays to the **right** of the element.
  - `k`: Maximum subarray size.
- **Combinatorial Logic**:
  - Counts contributions for subarrays constrained by \( k \).
  - Uses precomputed formulas for efficiency.
- **Returns**: Total number of subarrays influenced by the current element.

- Here we face 3 cases for counting sub-array. Cases are represented in c1, c2, c3.

- For more explanation about C3 case, please refer this [comment](https://leetcode.com/problems/maximum-and-minimum-sums-of-at-most-size-k-subarrays/solutions/6302129/similar-to-2104-sum-of-subarray-ranges-b-te6k/comments/2817957)

---

**2. `sum_of_subarray_mins_or_maxs_atmostK(arr, k, isMinSubarrSumRequired)`**

Calculates the total contribution of elements as either the **minimum** or **maximum** for subarrays of size at most \( k \).

- **Parameters**:
  - `arr`: The input array.
  - `k`: Maximum subarray size.
  - `isMinSubarrSumRequired`: Boolean flag (`True` for minimum, `False` for maximum).
- **Key Steps**:
  - Traverse the array using a **monotonic stack** to maintain the sequence of elements.
  - For each element, calculate valid subarray bounds and contributions using `find_combs`.
- **Returns**: Total contribution for the chosen condition (minimum/maximum).

---

**3. `minMaxSubarraySum(arr, k)`**

Combines the results of minimum and maximum contributions.

- **Parameters**:
  - `arr`: The input array.
  - `k`: Maximum subarray size.
- **Key Steps**:
  - Call `sum_of_subarray_mins_or_maxs_atmostK` twice:
    - Once for minimum contributions.
    - Once for maximum contributions.
  - Add the two results.
- **Returns**: Total sum of contributions.

---

**Time Complexity: O(n)**

**Space Complexity: O(n)**

_Explanation source: [original post](https://leetcode.com/problems/maximum-and-minimum-sums-of-at-most-size-k-subarrays/solutions/6302129/)_

```python
class Solution3430_MaximumAndMinimumSumsOfAtMostSizeKSubarrays_Approach1:
    def find_number_of_subarrays(self, l, r, k):
        l = l - 1
        r = min(k, r)

        c1 = r

        c2_elements = k - r if l >= k - r else l
        c2 = r * c2_elements

        left_sub_arr_remain_elements = l - c2_elements if l >= c2_elements else 0

        c3 = max(((r - 1) * (r) // 2) - ((r - left_sub_arr_remain_elements - 1) * (r- left_sub_arr_remain_elements) // 2), 0)

        if left_sub_arr_remain_elements >= r - 1:
            c3 = (r - 1) * (r) // 2

        return c1 + c2 + c3

    def sum_of_subarray_mins_or_maxs_atmostK(self, arr, k, isMinSubarrSum):
        monotonic_stack = []
        ans = 0
        for ind, num in enumerate(arr):
            while monotonic_stack and (arr[monotonic_stack[-1]] > num if isMinSubarrSum else arr[monotonic_stack[-1]] < num):
                poppedInd = monotonic_stack.pop()
                val = arr[poppedInd]
                leftCertainInd = monotonic_stack[-1] + 1 if monotonic_stack else 0
                left_sub_array = (poppedInd + 1 - leftCertainInd)
                right_sub_array = ind  - poppedInd 

                ans += self.find_number_of_subarrays(left_sub_array, right_sub_array, k) * arr[poppedInd]

            monotonic_stack.append(ind)

        while monotonic_stack:
            poppedInd = monotonic_stack.pop()
            val = arr[poppedInd]
            leftCertainInd = monotonic_stack[-1] + 1 if monotonic_stack else 0
            left_sub_array = (poppedInd + 1 - leftCertainInd)
            right_sub_array = len(arr)  - poppedInd 

            ans += self.find_number_of_subarrays(left_sub_array, right_sub_array, k) * arr[poppedInd]

        return ans

    def minMaxSubarraySum(self, arr: List[int], k: int) -> int:
        return self.sum_of_subarray_mins_or_maxs_atmostK(arr, k, True) + self.sum_of_subarray_mins_or_maxs_atmostK(arr, k, False)
```

### 🐍 Python 2: slicing window  to track of minimum values in a window of k, O(n) — [`Solution3430_MaximumAndMinimumSumsOfAtMostSizeKSubarrays_Approach2.py`](./Solution3430_MaximumAndMinimumSumsOfAtMostSizeKSubarrays_Approach2.py)

#### 📝 Explanation

**Intuition**

For each ending index `i`, keep track of a slicing window of size k for the minimum value in range `[j, i] where i - k + 1 <= j <= i`.

If we have such slicing window and we can efficiently update such slicing window, for each advance of i in the interation, the answer is added by `sum(slicing_window)`.

**Approach**

Naviely, updating such slicing window takes `O(k)` of time. And the solution becomes `O(nk)` which is bad. We can use a mono queue to update that slicing window, so that the complexity would be amortizing `O(1)` for each advance of `i`.

let's say the numbers are

`1 8 2 5 3 7 6 9 11`

The slicing window is

`1 2 2 3 3 6 6 9 11`

Instead of listing every element out, we can aggregate them into a mono queue

`(1, 1), (2, 2), (3, 2), (6, 2), (9, 1), (11, 1)`

For each advance of `i`, we maintain the mono queue so that the total number of elements represent by this mono queue less or equal then k. (in other words `sum(q[1] for q in queue)) <= k`), and when we maintaining such mono queue, including removing head and updating tail, we also keep track of the sum of the queue (in other words `sum(q[0] for q in queue))`).

In the above example, if `k=3`, we will have

**Complexity**

- Time complexity:
$$O(n)$$

- Space complexity:
$$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/maximum-and-minimum-sums-of-at-most-size-k-subarrays/solutions/6304224/)_

```python
class Solution3430_MaximumAndMinimumSumsOfAtMostSizeKSubarrays_Approach2:
    @staticmethod
    def get_min_sum(nums, k):
        min_sum = curr_sum = 0
        queue = deque()
        for i, num in enumerate(nums):
            if i >= k:
                queue[0][1] -= 1
                curr_sum -= queue[0][0]
                if queue[0][1] == 0:
                    queue.popleft()
            curr_len = 1
            curr_sum += num
            while queue and queue[-1][0] > num:
                prev_num, prev_len = queue.pop()
                curr_sum += num * prev_len - prev_num * prev_len
                curr_len += prev_len
            queue.append([num, curr_len])
            min_sum += curr_sum            
        return min_sum

    def minMaxSubarraySum(self, nums: List[int], k: int) -> int:
        min_sum = self.get_min_sum(nums, k)
        max_sum = -self.get_min_sum([-x for x in nums], k)
        return min_sum + max_sum
```

### 🐍 Python 3: [Python] Stack — [`Solution3430_MaximumAndMinimumSumsOfAtMostSizeKSubarrays_Approach3.py`](./Solution3430_MaximumAndMinimumSumsOfAtMostSizeKSubarrays_Approach3.py)

#### 📝 Explanation

**Intuition**

Find the contribution of `A[i]`

**Approach**

1. Find left and right boundary for `A[i]` as max
2. Find the number of subarray of length <= k
3. Write a helper to find the sum of `max(a - ki, 0)` with `1 <= ki <= k`

**Complexity**

- Time complexity: $$O(n)$$

- Space complexity: $$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/maximum-and-minimum-sums-of-at-most-size-k-subarrays/solutions/6350768/)_

```python
class Solution3430_MaximumAndMinimumSumsOfAtMostSizeKSubarrays_Approach3:
    def minMaxSubarraySum(self, A: List[int], k: int) -> int:
        def f(a):
            # Find the sum of max(a - ki, 0) with 1 <= ki <= k
            if a <= k:
                return a * (a - 1) // 2
            return ((a - 1) + (a - k)) * k // 2

        def check(A):
            # Find left and right boundary for A[i] as max
            n = len(A)
            left = [-1] * n
            right = [n] * n
            s = []
            for i in range(n):
                while s and A[s[-1]] < A[i]:
                    right[s.pop()] = i
                left[i] = s[-1] if s else -1
                s.append(i)
            # Find the number of subarray of length <= k
            res = 0
            for i in range(n):
                l, r = left[i], right[i]
                res += (f(r - l) - f(i - l) - f(r - i)) * A[i]
            return res
        return check(A) - check([-a for a in A])
```
