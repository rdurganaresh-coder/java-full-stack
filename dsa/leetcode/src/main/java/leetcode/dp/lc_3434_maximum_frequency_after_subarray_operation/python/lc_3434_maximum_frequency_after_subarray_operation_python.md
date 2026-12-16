[← Back to Dynamic Programming](../../README.md)

# 🧩 #3434 — Maximum Frequency After Subarray Operation (Python)

## 📖 Problem Statement

You are given an array `nums` of length `n`. You are also given an integer `k`.

You perform the following operation on `nums` **once** :

  * Select a subarray `nums[i..j]` where `0 <= i <= j <= n - 1`.
  * Select an integer `x` and add `x` to **all** the elements in `nums[i..j]`.



Find the **maximum** frequency of the value `k` after the operation.

**Example 1:**

**Input:** nums = [1,2,3,4,5,6], k = 1

**Output:** 2

**Explanation:**

After adding -5 to `nums[2..5]`, 1 has a frequency of 2 in `[1, 2, -2, -1, 0, 1]`.

**Example 2:**

**Input:** nums = [10,2,3,4,5,5,4,3,2,2], k = 10

**Output:** 4

**Explanation:**

After adding 8 to `nums[1..9]`, 10 has a frequency of 4 in `[10, 10, 11, 12, 13, 13, 12, 11, 10, 10]`.

**Constraints:**

  * `1 <= n == nums.length <= 10^5`
  * `1 <= nums[i] <= 50`
  * `1 <= k <= 50`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3434_MaximumFrequencyAfterSubarrayOperation_Approach1_test.py`](../../../../../../test/python/dp/lc_3434_maximum_frequency_after_subarray_operation/Solution3434_MaximumFrequencyAfterSubarrayOperation_Approach1_test.py) · [`Solution3434_MaximumFrequencyAfterSubarrayOperation_Approach2_test.py`](../../../../../../test/python/dp/lc_3434_maximum_frequency_after_subarray_operation/Solution3434_MaximumFrequencyAfterSubarrayOperation_Approach2_test.py) · [`Solution3434_MaximumFrequencyAfterSubarrayOperation_Approach3_test.py`](../../../../../../test/python/dp/lc_3434_maximum_frequency_after_subarray_operation/Solution3434_MaximumFrequencyAfterSubarrayOperation_Approach3_test.py)

### 🐍 Python 1: Python Solution | Prefix sums O(n), Beats 100% in Contest — [`Solution3434_MaximumFrequencyAfterSubarrayOperation_Approach1.py`](./Solution3434_MaximumFrequencyAfterSubarrayOperation_Approach1.py)

#### 📝 Explanation

**Approach**

We want to find the interval at which to apply the operation. If the interval is over a subarray where k does not occur, then the mode of that subarray is added to the final result. However, if there are occurences of k in that interval, and the mode is not k in that interval, than those occurences of k will no longer be k after the operation.

Our goal is to find an interval where the net addition to the number of occurences of k is maximized. We do this by keeping track of the first occurence of every element in nums, and everytime we find another occurence, we see how many values of k are between the first and current occurence. Occurences of the other number, minus occurences of k, is equal to our net addition of k occurences after the operation.

However, if net is ever zero or negative, meaning there are more or equal occurences of k than some other element, it is no longer worth it to do the operation over that interval, so we set the "first occurence" to the current index.

Keep a prefix sum of the number of occurences of k by a specific index in the array. This way, we can look up how many occurences of k are between indices i and j in constant time.

**Complexity**

- Time complexity: O(n)

- Space complexity: O(n)

_Explanation source: [original post](https://leetcode.com/problems/maximum-frequency-after-subarray-operation/solutions/6330142/)_

```python
class Solution3434_MaximumFrequencyAfterSubarrayOperation_Approach1:
    def maxFrequency(self, nums: List[int], k: int) -> int:
        freq,first,last = [0]*51,[-1]*51,[-1]*51
        res = 0

        # prefix sum occurences of k
        ps = [0]
        for a in nums: ps.append(ps[-1] + (1 if a ==k else 0)) #i + 1 is number of ks at or before index i

        # for each value you can target, find first, last occurence, and ks inbetween
        for i in range(len(nums)): 
            v = nums[i]
            if v == k: continue
            freq[v] += 1
            if first[v] == -1: first[v] = i
            last[v] = i

            #now calculate if removing ks is worth it
            numberOfKs = ps[last[v]+1] - ps[first[v]+1]#number of ks between first and last occurence
            net = freq[v] - numberOfKs
            if net <= 0: 
                first[v] = i
                freq[v] = 1
            res = max(res,net)

        return res + ps[-1]
```

### 🐍 Python 2: Simplest Python solution O(50*n). Try all numbers only — [`Solution3434_MaximumFrequencyAfterSubarrayOperation_Approach2.py`](./Solution3434_MaximumFrequencyAfterSubarrayOperation_Approach2.py)

```python
class Solution3434_MaximumFrequencyAfterSubarrayOperation_Approach2:
    def maxFrequency(self, nums: List[int], k: int) -> int:
        mxx = 0
        kc = nums.count(k)
        for i in range(1,51):
            if i == k: continue
            mx = 0
            c = 0
            for num in nums:
                if num == i: c += 1
                elif num == k: c -= 1
                mx = max(mx, c)
                c = max(0, c)
            mxx = max(mxx, mx)
        return kc + mxx
```

### 🐍 Python 3: ✅Easy to understand✅ Beats 100% — [`Solution3434_MaximumFrequencyAfterSubarrayOperation_Approach3.py`](./Solution3434_MaximumFrequencyAfterSubarrayOperation_Approach3.py)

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

_Explanation source: [original post](https://leetcode.com/problems/maximum-frequency-after-subarray-operation/solutions/6334053/)_

```python
class Solution3434_MaximumFrequencyAfterSubarrayOperation_Approach3:
    def maxFrequency(self, nums: List[int], k: int) -> int:
        m=0
        c=nums.count(k)
        for i in range(1,51):
            if(i!=k):
                n=0
                v=0
                for j in nums:
                    if(j==k):
                        v-=1
                    elif(j==i):
                        v+=1
                    v=max(v,0)
                    n=max(n,v)
                m=max(m,n)
        return m+c
```
