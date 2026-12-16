[← Back to Trees & Tries](../../README.md)

# 🧩 #3420 — Count Non-Decreasing Subarrays After K Operations (Python)

## 📖 Problem Statement

You are given an array `nums` of `n` integers and an integer `k`.

For each subarray of `nums`, you can apply **up to** `k` operations on it. In each operation, you increment any element of the subarray by 1.

**Note** that each subarray is considered independently, meaning changes made to one subarray do not persist to another.

Return the number of subarrays that you can make **non-decreasing** ​​​​​after performing at most `k` operations.

An array is said to be **non-decreasing** if each element is greater than or equal to its previous element, if it exists.

**Example 1:**

**Input:** nums = [6,3,1,2,4,4], k = 7

**Output:** 17

**Explanation:**

Out of all 21 possible subarrays of `nums`, only the subarrays `[6, 3, 1]`, `[6, 3, 1, 2]`, `[6, 3, 1, 2, 4]` and `[6, 3, 1, 2, 4, 4]` cannot be made non-decreasing after applying up to k = 7 operations. Thus, the number of non-decreasing subarrays is `21 - 4 = 17`.

**Example 2:**

**Input:** nums = [6,3,1,3,6], k = 4

**Output:** 12

**Explanation:**

The subarray `[3, 1, 3, 6]` along with all subarrays of `nums` with three or fewer elements, except `[6, 3, 1]`, can be made non-decreasing after `k` operations. There are 5 subarrays of a single element, 4 subarrays of two elements, and 2 subarrays of three elements except `[6, 3, 1]`, so there are `1 + 5 + 4 + 2 = 12` subarrays that can be made non-decreasing.

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`
  * `1 <= k <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3420_CountNonDecreasingSubarraysAfterKOperations_Approach1_test.py`](../../../../../../test/python/trees/lc_3420_count_non_decreasing_subarrays_after_k_operations/Solution3420_CountNonDecreasingSubarraysAfterKOperations_Approach1_test.py) · [`Solution3420_CountNonDecreasingSubarraysAfterKOperations_Approach2_test.py`](../../../../../../test/python/trees/lc_3420_count_non_decreasing_subarrays_after_k_operations/Solution3420_CountNonDecreasingSubarraysAfterKOperations_Approach2_test.py) · [`Solution3420_CountNonDecreasingSubarraysAfterKOperations_Approach3_test.py`](../../../../../../test/python/trees/lc_3420_count_non_decreasing_subarrays_after_k_operations/Solution3420_CountNonDecreasingSubarraysAfterKOperations_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3420_CountNonDecreasingSubarraysAfterKOperations_Approach1.py`](./Solution3420_CountNonDecreasingSubarraysAfterKOperations_Approach1.py)

```python
class Solution3420_CountNonDecreasingSubarraysAfterKOperations_Approach1:
    def countNonDecreasingSubarrays(self, nums: List[int], k: int) -> int:
        n = len(nums)
        ans = 0
        operations = 0
        # Maintain the window maximum with a priority queue
        q = []
        # Record the set of elements covered by this index
        cnt = [[] for _ in range(n)]
        # Index of the first greater-or-equal element to the right
        pos = [n] * n
        # Decreasing monotonic stack
        st = []

        left = 0
        for right in range(n):
            # Maintain the monotonic stack
            while st and nums[right] >= nums[st[-1]]:
                pos[st[-1]] = right
                st.pop()
            # The stack top is the nearest greater element to the left of nums[right]
            if st:
                cnt[st[-1]].append(right)
            st.append(right)

            # The priority queue front is the window maximum
            heapq.heappush(q, (-nums[right], right))
            # Adding nums[right] increases the operation count
            operations += max(0, -q[0][0] - nums[right])

            # The minimum operation count exceeds k; shrink the window
            while operations > k:
                # Removing nums[left] from the window decreases the operation count
                for i in cnt[left]:
                    # Subtract the contribution
                    operations -= (nums[left] - nums[i]) * (
                        min(pos[i], right + 1) - i
                    )
                left += 1

            # Remove elements with indices less than left from the priority queue
            while q and q[0][1] < left:
                heapq.heappop(q)

            # There are right - left + 1 valid contiguous subarrays ending at right
            ans += right - left + 1

        return ans
```

### 🐍 Python 2: ✅ Just Add Water | Sliding Window + Monotonic Deque | One Pass — [`Solution3420_CountNonDecreasingSubarraysAfterKOperations_Approach2.py`](./Solution3420_CountNonDecreasingSubarraysAfterKOperations_Approach2.py)

#### 📝 Explanation

**Intuition**

**Each subarray is a row of bars**
Every subarray gets its own fresh , so judge each one alone. Draw its numbers as bars:
- an operation puts one block ░ on a bar,
- non-decreasing means the bars never get shorter from left to right,
- blocks only add height, so each bar must reach the tallest bar on its left, and exactly that is enough.

The blocks fill every dip like water, into a staircase, and a subarray is good when its water fits in . Three subarrays of the example:

**A shorter subarray holds less water**
Checking every subarray is too slow. But cutting bars off the right end only removes water, so for each left end  we only need the longest good subarray : all  subarrays from  inside it are good too.

**Slide the window from right to left**
A bar's water depends only on the bars to its left, so a bar leaving on the right takes just its own water, while one leaving on the left could drain a whole plateau.

So we grow on the left and shrink on the right, counting water without changing anything:
- a new bar  on the left floods every lower plateau to its right up to : the 6 adds (6 − 3)·3 + (6 − 4)·2 = 13,
- while the water is over , bars leave from the right and take their water with them: 4, 4, 2, 1 take 2 + 2 + 4 + 5, and 6 3 keeps 3.

A new bar never lowers the water, so the right end never has to come back.

**The deque holds the plateaus**
It keeps where each plateau starts: the height is , and the plateau reaches the next start or . Every index enters and leaves it once.

**Approach**

**Window**
The left end  walks from the last index to the first. The right end  starts at the last index and only moves left.

**Plateaus**
A deque of plateau starts, left to right. The plateau that starts at  has height  and runs to the next start, or to  for the last one.

**Flood**
The new bar  floods the plateaus to its right, nearest first, until one is taller: each of their bars gains  blocks. Then  starts its own plateau:

**Shrink**
While the water is over , the bar at  leaves and takes its water with it. If that bar was all that's left of the last plateau, the plateau goes too:

**Count**
Now  is the longest good window from , so all  subarrays from  inside it are good:

Example 1, ,

**Complexity**

$$O(n)$$ Time and $$O(n)$$ Space

_Explanation source: [original post](https://leetcode.com/problems/count-non-decreasing-subarrays-after-k-operations/solutions/8610899/)_

```python
class Solution3420_CountNonDecreasingSubarraysAfterKOperations_Approach2:
    def countNonDecreasingSubarrays(self, nums: list[int], k: int) -> int:
        starts = deque()  # where each plateau starts, left to right
        ans, water, r = 0, 0, len(nums) - 1
        for l in reversed(range(len(nums))):
            x = nums[l]
            while starts and nums[starts[0]] <= x:  # x floods the plateau that starts at starts[0]
                s = starts.popleft()
                end = starts[0] if starts else r + 1
                water += (x - nums[s]) * (end - s)
            starts.appendleft(l)
            while water > k:  # the right end leaves with its water
                water -= nums[starts[-1]] - nums[r]
                if starts[-1] == r:
                    starts.pop()
                r -= 1
            ans += r - l + 1
        return ans
```

### 🐍 Python 3: God is Great 523 — [`Solution3420_CountNonDecreasingSubarraysAfterKOperations_Approach3.py`](./Solution3420_CountNonDecreasingSubarraysAfterKOperations_Approach3.py)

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

_Explanation source: [original post](https://leetcode.com/problems/count-non-decreasing-subarrays-after-k-operations/solutions/8610987/)_

```python
class Solution3420_CountNonDecreasingSubarraysAfterKOperations_Approach3:
    def countNonDecreasingSubarrays(self, A: List[int], k: int) -> int:
        A = A[::-1]
        res = 0
        q = deque()
        i = 0
        for j in range(len(A)):
            while q and A[q[-1]] < A[j]:
                r = q.pop()
                l = q[-1] if q else i - 1
                k -= (r - l) * (A[j] - A[r])
            q.append(j)
            while k < 0:
                k += A[q[0]] - A[i]
                if q[0] == i:
                    q.popleft()
                i += 1
            res += j - i + 1
        return res
```
