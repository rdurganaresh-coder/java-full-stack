[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #3318 — Find X-Sum of All K-Long Subarrays I (Python)

## 📖 Problem Statement

You are given an array `nums` of `n` integers and two integers `k` and `x`.

The **x-sum** of an array is calculated by the following procedure:

  * Count the occurrences of all elements in the array.
  * Keep only the occurrences of the top `x` most frequent elements. If two elements have the same number of occurrences, the element with the **bigger** value is considered more frequent.
  * Calculate the sum of the resulting array.



**Note** that if an array has less than `x` distinct elements, its **x-sum** is the sum of the array.

Return an integer array `answer` of length `n - k + 1` where `answer[i]` is the **x-sum** of the subarray `nums[i..i + k - 1]`.

**Example 1:**

**Input:** nums = [1,1,2,2,3,4,2,3], k = 6, x = 2

**Output:** [6,10,12]

**Explanation:**

  * For subarray `[1, 1, 2, 2, 3, 4]`, only elements 1 and 2 will be kept in the resulting array. Hence, `answer[0] = 1 + 1 + 2 + 2`.
  * For subarray `[1, 2, 2, 3, 4, 2]`, only elements 2 and 4 will be kept in the resulting array. Hence, `answer[1] = 2 + 2 + 2 + 4`. Note that 4 is kept in the array since it is bigger than 3 and 1 which occur the same number of times.
  * For subarray `[2, 2, 3, 4, 2, 3]`, only elements 2 and 3 are kept in the resulting array. Hence, `answer[2] = 2 + 2 + 2 + 3 + 3`.



**Example 2:**

**Input:** nums = [3,8,7,8,7,5], k = 2, x = 2

**Output:** [11,15,15,15,12]

**Explanation:**

Since `k == x`, `answer[i]` is equal to the sum of the subarray `nums[i..i + k - 1]`.

**Constraints:**

  * `1 <= n == nums.length <= 50`
  * `1 <= nums[i] <= 50`
  * `1 <= x <= k <= nums.length`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3318_FindXSumOfAllKLongSubarraysI_Approach1_test.py`](../../../../../../test/python/heaps/lc_3318_find_x_sum_of_all_k_long_subarrays_i/Solution3318_FindXSumOfAllKLongSubarraysI_Approach1_test.py) · [`Solution3318_FindXSumOfAllKLongSubarraysI_Approach2_test.py`](../../../../../../test/python/heaps/lc_3318_find_x_sum_of_all_k_long_subarrays_i/Solution3318_FindXSumOfAllKLongSubarraysI_Approach2_test.py) · [`Solution3318_FindXSumOfAllKLongSubarraysI_Approach3_test.py`](../../../../../../test/python/heaps/lc_3318_find_x_sum_of_all_k_long_subarrays_i/Solution3318_FindXSumOfAllKLongSubarraysI_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3318_FindXSumOfAllKLongSubarraysI_Approach1.py`](./Solution3318_FindXSumOfAllKLongSubarraysI_Approach1.py)

```python
class Solution3318_FindXSumOfAllKLongSubarraysI_Approach1:
    def findXSum(self, nums: List[int], k: int, x: int) -> List[int]:
        n = len(nums)
        ans = list()
        for i in range(n - k + 1):
            cnt = Counter(nums[i : i + k])
            freq = sorted(cnt.items(), key=lambda item: (-item[1], -item[0]))
            xsum = sum(key * value for key, value in freq[:x])
            ans.append(xsum)
        return ans
```

### 🐍 Python 2: sliding window of fixed size||beats 100% — [`Solution3318_FindXSumOfAllKLongSubarraysI_Approach2.py`](./Solution3318_FindXSumOfAllKLongSubarraysI_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
I don't think this question is easy, even the testcases are small.
Provide sliding window's solutions.

A Solution for the hard one [*3321. Find X-Sum of All K-Long Subarrays II*](https://leetcode.com/problems/find-x-sum-of-all-k-long-subarrays-ii/solutions/7327318/sliding-windowhash-mapset-by-anwendeng-o2qt/) is also given.
[This film explains how to implement an acceptable C++ solution for the hard LC 3321; please turn on the English subtitles if necessary]

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Consider the pairs `(freq of z, z)` for `z` in `nums`
define the function `int x_sum( const auto& freq, int k, int x)` as follows to compute the x-sum:

2.  In `vector<int> findXSum(vector<int>& nums, int k, int x)` let `n=|nums|` `sz=n-k+1`
3. Declare `ans(sz)`
4. Declare `array<int2, 51> freq` filling with {0, 0}
5. Let `freq[z]=(freq of z, z)` for z in `nums[0..k-1]`
6. Let `ans[0]=x_sum(freq, k, x)` as the 1st window
7. Proceed the sliding window of fixed length k as follows

8. For reducing Time complexity, `std::nth_element` is used in the function `x_sum`
9.  Add a Python code
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

$O(sz(m\log m+x))\to O(sz(m+x))$ where $m=\max(nums)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(51)$
**Code||0ms**

**nth_element variant for x-sum|0ms**

**Sliding windows of fixed length**

Sliding window has different forms. There are many Leetcode's question which can be solved by sliding window of fixed length, in fact by using a single loop
- [2090. K Radius Subarray Averages](https://leetcode.com/problems/k-radius-subarray-averages/solutions/3658985/w-explanationcpythonc-solutions-sliding-window-beats-9477/)
- [2379. Minimum Recolors to Get K Consecutive Black Blocks](https://leetcode.com/problems/minimum-recolors-to-get-k-consecutive-black-blocks/solutions/6510851/sliding-window-with-fixed-len-beats-100/)
[Please turn on the English English subtitles if necessary]

**Same solution except long long which can pass the hard one 3321. Find X-Sum of All K-Long Subarrays II**

_Explanation source: [original post](https://leetcode.com/problems/find-x-sum-of-all-k-long-subarrays-i/solutions/7324905/)_

```python
class Solution3318_FindXSumOfAllKLongSubarraysI_Approach2:
    def findXSum(self, nums: List[int], k: int, x: int) -> List[int]:
        def x_sum(freq):
            freq2=sorted(freq, reverse=True)
            Sum=0
            for f, num in freq2[:x]:
                if f==0: break
                Sum+=num*f
            return Sum
        n=len(nums)
        sz=n-k+1
        ans=[0]*sz
        freq=[[0, 0] for _ in range(51)]
        for z in nums[:k]:
            freq[z][1]=z
            freq[z][0]+=1
        ans[0]=x_sum(freq)
        for l in range(1, sz):
            L, R=nums[l-1], nums[l+k-1]
            freq[L][0]-=1
            freq[R][0]+=1
            freq[R][1]=R
            ans[l]=x_sum(freq)
        return ans
```

### 🐍 Python 3: 🌟 6ms | Beats 92.97% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution3318_FindXSumOfAllKLongSubarraysI_Approach3.py`](./Solution3318_FindXSumOfAllKLongSubarraysI_Approach3.py)

#### 📝 Explanation

**🌟 Daily LeetCode Solutions + Explanation : [Join Now](https://t.me/code_with_aarzoo)**

---

---

**Approach**

1. I slide a window of size `k` across the array.
2. I keep a frequency map for the current window.

   * Add the new right element.
   * Remove the left element when the window moves.
3. For the current window, I collect all `(value, freq)` pairs, sort them by:

   * higher frequency first, and if tied,
   * higher value first.
4. I take the first `x` pairs from that sorted list and add `value * freq` to the answer.
5. I repeat this for every window.

---

_Explanation source: [original post](https://leetcode.com/problems/find-x-sum-of-all-k-long-subarrays-i/solutions/7324993/)_

```python
from collections import defaultdict
from typing import List

class Solution3318_FindXSumOfAllKLongSubarraysI_Approach3:
    def findXSum(self, nums: List[int], k: int, x: int) -> List[int]:
        n = len(nums)
        freq = defaultdict(int)

        for i in range(k):
            freq[nums[i]] += 1

        def compute_x_sum(freq, x):
            items = [(v, f) for v, f in freq.items()]
            items.sort(key=lambda t: (-t[1], -t[0]))
            total = 0
            for i in range(min(x, len(items))):
                v, f = items[i]
                total += v * f
            return total

        ans = [compute_x_sum(freq, x)]

        for i in range(k, n):
            add = nums[i]
            rem = nums[i - k]
            freq[add] += 1
            freq[rem] -= 1
            if freq[rem] == 0:
                del freq[rem]
            ans.append(compute_x_sum(freq, x))

        return ans
```
