[← Back to Binary Search](../../README.md)

# 🧩 #3346 — Maximum Frequency of an Element After Performing Operations I (Python)

## 📖 Problem Statement

You are given an integer array `nums` and two integers `k` and `numOperations`.

You must perform an **operation** `numOperations` times on `nums`, where in each operation you:

  * Select an index `i` that was **not** selected in any previous operations.
  * Add an integer in the range `[-k, k]` to `nums[i]`.



Return the **maximum** possible frequency of any element in `nums` after performing the **operations**.

**Example 1:**

**Input:** nums = [1,4,5], k = 1, numOperations = 2

**Output:** 2

**Explanation:**

We can achieve a maximum frequency of two by:

  * Adding 0 to `nums[1]`. `nums` becomes `[1, 4, 5]`.
  * Adding -1 to `nums[2]`. `nums` becomes `[1, 4, 4]`.



**Example 2:**

**Input:** nums = [5,11,20,20], k = 5, numOperations = 1

**Output:** 2

**Explanation:**

We can achieve a maximum frequency of two by:

  * Adding 0 to `nums[1]`.



**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^5`
  * `0 <= k <= 10^5`
  * `0 <= numOperations <= nums.length`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3346_MaximumFrequencyOfAnElementAfterPerformingOperationsI_Approach1_test.py`](../../../../../../test/python/binary_search/lc_3346_maximum_frequency_of_an_element_after_performing_operations_i/Solution3346_MaximumFrequencyOfAnElementAfterPerformingOperationsI_Approach1_test.py) · [`Solution3346_MaximumFrequencyOfAnElementAfterPerformingOperationsI_Approach2_test.py`](../../../../../../test/python/binary_search/lc_3346_maximum_frequency_of_an_element_after_performing_operations_i/Solution3346_MaximumFrequencyOfAnElementAfterPerformingOperationsI_Approach2_test.py) · [`Solution3346_MaximumFrequencyOfAnElementAfterPerformingOperationsI_Approach3_test.py`](../../../../../../test/python/binary_search/lc_3346_maximum_frequency_of_an_element_after_performing_operations_i/Solution3346_MaximumFrequencyOfAnElementAfterPerformingOperationsI_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3346_MaximumFrequencyOfAnElementAfterPerformingOperationsI_Approach1.py`](./Solution3346_MaximumFrequencyOfAnElementAfterPerformingOperationsI_Approach1.py)

```python
class Solution3346_MaximumFrequencyOfAnElementAfterPerformingOperationsI_Approach1:
    def maxFrequency(self, nums: List[int], k: int, numOperations: int) -> int:
        nums.sort()
        ans = 0
        num_count = {}
        last_num_index = 0
        for i in range(len(nums)):
            if nums[i] != nums[last_num_index]:
                num_count[nums[last_num_index]] = i - last_num_index
                ans = max(ans, i - last_num_index)
                last_num_index = i

        num_count[nums[last_num_index]] = len(nums) - last_num_index
        ans = max(ans, len(nums) - last_num_index)

        for i in range(nums[0], nums[-1] + 1):
            l = bisect.bisect_left(nums, i - k)
            r = bisect.bisect_right(nums, i + k) - 1
            if i in num_count:
                temp_ans = min(r - l + 1, num_count[i] + numOperations)
            else:
                temp_ans = min(r - l + 1, numOperations)
            ans = max(ans, temp_ans)

        return ans
```

### 🐍 Python 2: Maximum Freq of Element After Operations | Most Efficient | Java | C++ | C | C | C# | Go | Python3 — [`Solution3346_MaximumFrequencyOfAnElementAfterPerformingOperationsI_Approach2.py`](./Solution3346_MaximumFrequencyOfAnElementAfterPerformingOperationsI_Approach2.py)

#### 📝 Explanation

**Intuition**

- We want to maximize the frequency of any number after performing a limited number of operations.
- Each operation allows us to change a number `nums[i]` by ±`k`, and each element can be used at most once.
Thus, an element can be shifted within a range `[nums[i] - k, nums[i] + k]`.
- Our goal is to find which target value `t` can gather the most numbers (including those shifted) within its range using at most `numOperations` operations.

**Approach**

- Frequency Count
  - Find the frequency `f[x]` of each element `x` in `nums`.
  - Determine the maximum possible value in `nums`, `mx`, and create an array `f` up to `mx + k` (since elements can increase by `k`).

- Prefix Sum
  - Build a prefix sum array `pre` so that `pre[i]` gives the total number of elements ≤ `i`.

- Iterate Possible Targets
  - For each possible target value `t`:
    - Determine how many numbers can be converted into `t` (within `[t - k, t + k]`).
    - The total count in that range is `tot = pre[r] - pre[l - 1]`.
    - `adj = tot - f[t]` is the number of other numbers that can be turned into `t`.
    - We can only adjust up to `ops` numbers, so the possible frequency for `t` is `f[t] + min(ops, adj)`.

- Maximize Answer
  - Track the maximum possible frequency among all target values `t`.

**Complexity**

- Time complexity:$$O(n + mx + k)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(mx + k)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-frequency-of-an-element-after-performing-operations-i/solutions/7289410/)_

```python
class Solution3346_MaximumFrequencyOfAnElementAfterPerformingOperationsI_Approach2:
    def maxFrequency(self, nums: List[int], k: int, numOperations: int) -> int:
        mx = max(nums)
        n = mx + k + 2
        f = [0] * n
        for x in nums:
            f[x] += 1

        pre = [0] * n
        pre[0] = f[0]
        for i in range(1, n):
            pre[i] = pre[i - 1] + f[i]

        ans = 0
        for t in range(n):
            if f[t] == 0 and numOperations == 0:
                continue
            l, r = max(0, t - k), min(n - 1, t + k)
            tot = pre[r] - (pre[l - 1] if l > 0 else 0)
            adj = tot - f[t]
            val = f[t] + min(numOperations, adj)
            ans = max(ans, val)
        return ans
```

### 🐍 Python 3: Line sweep vs Prefix Sum+sliding window||Beats 99.51% — [`Solution3346_MaximumFrequencyOfAnElementAfterPerformingOperationsI_Approach3.py`](./Solution3346_MaximumFrequencyOfAnElementAfterPerformingOperationsI_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
There are different ways to solve this questions.
Use line sweep to solve. **The hard [3347. Maximum Frequency of an Element After Performing Operations II](https://leetcode.com/problems/maximum-frequency-of-an-element-after-performing-operations-ii/solutions/7291594/line-sweep-vs-sliding-windows-for-interv-yrif/) is also solved!**
[This film shows how to implement Python solution by using line sweep; this film will have the English subtitles later]
**Approach**

<!-- Describe your approach to solving the problem. -->
1. let ` N=1e5+2`
2. declare `freq[N]={0}, sweep[N]={0}, mm=N, MM=0`
3. Proceed the 1st loop of line sweep process as follows:

4. Set `ans=0, cnt=0`
5. Proceed the 2nd loop of line sweep to obtain the answer

6. return ans
7. Add a Python code
8. 2nd C++ uses Frequency count & partial sum then Silding window of fixed window size which is faster & runs in 2ms
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n+M)$ where $M=\max(nums)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(M)$
**Code|Line Sweep C++ 11ms**

**Python code**

**C++ Freq count+ partial_sum+ sliding window|2ms beats 99.51%**

_Explanation source: [original post](https://leetcode.com/problems/maximum-frequency-of-an-element-after-performing-operations-i/solutions/7289403/)_

```python
class Solution3346_MaximumFrequencyOfAnElementAfterPerformingOperationsI_Approach3:
    def maxFrequency(self, nums: List[int], k: int, numOperations: int) -> int:
        M=max(nums)+2
        freq, sweep=[0]*M, [0]*M
        mm=M
        for x in nums:
            freq[x]+=1
            s, t=max(1, x-k), min(M-1, x+k+1)
            sweep[s]+=1
            sweep[t]-=1
            mm=min(mm, s)
        ans, cnt=0, 0
        for x in range(mm, M):
            cnt+=sweep[x]
            ans=max(ans, freq[x]+min(numOperations, cnt-freq[x]))
        return ans
```
