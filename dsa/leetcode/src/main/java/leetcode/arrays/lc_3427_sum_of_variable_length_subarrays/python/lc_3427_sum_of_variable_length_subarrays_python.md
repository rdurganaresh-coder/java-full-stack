[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #3427 — Sum of Variable Length Subarrays (Python)

## 📖 Problem Statement

You are given an integer array `nums` of size `n`. For **each** index `i` where `0 <= i < n`, define a subarray `nums[start ... i]` where `start = max(0, i - nums[i])`.

Return the total sum of all elements from the subarray defined for each index in the array.

**Example 1:**

**Input:** nums = [2,3,1]

**Output:** 11

**Explanation:**

i | Subarray | Sum  
---|---|---  
0 | `nums[0] = [2]` | 2  
1 | `nums[0 ... 1] = [2, 3]` | 5  
2 | `nums[1 ... 2] = [3, 1]` | 4  
**Total Sum** |  | 11  
  
The total sum is 11. Hence, 11 is the output.

**Example 2:**

**Input:** nums = [3,1,1,2]

**Output:** 13

**Explanation:**

i | Subarray | Sum  
---|---|---  
0 | `nums[0] = [3]` | 3  
1 | `nums[0 ... 1] = [3, 1]` | 4  
2 | `nums[1 ... 2] = [1, 1]` | 2  
3 | `nums[1 ... 3] = [1, 1, 2]` | 4  
**Total Sum** |  | 13  
  
The total sum is 13. Hence, 13 is the output.

**Constraints:**

  * `1 <= n == nums.length <= 100`
  * `1 <= nums[i] <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3427_SumOfVariableLengthSubarrays_Approach1_test.py`](../../../../../../test/python/arrays/lc_3427_sum_of_variable_length_subarrays/Solution3427_SumOfVariableLengthSubarrays_Approach1_test.py) · [`Solution3427_SumOfVariableLengthSubarrays_Approach2_test.py`](../../../../../../test/python/arrays/lc_3427_sum_of_variable_length_subarrays/Solution3427_SumOfVariableLengthSubarrays_Approach2_test.py) · [`Solution3427_SumOfVariableLengthSubarrays_Approach3_test.py`](../../../../../../test/python/arrays/lc_3427_sum_of_variable_length_subarrays/Solution3427_SumOfVariableLengthSubarrays_Approach3_test.py)

### 🐍 Python 1: Prefix Sum with Input Array - O(1) Extra Space | C++, Python, Java — [`Solution3427_SumOfVariableLengthSubarrays_Approach1.py`](./Solution3427_SumOfVariableLengthSubarrays_Approach1.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
This is similar to [Range Sum Query - Immutable](https://leetcode.com/problems/range-sum-query-immutable/description/) where we use the prefix sum of `nums` to compute the sum of the range from some indices `nums[j]..nums[i]` where $$j < i$$. At each step we add the previous value in the array which names `nums[i]` equal to the sum of the array up to index $$i$$.

When we need to exclude a range, for example if we need the sum of `nums[j..i]` where `j = max(0, i - nums[i])`, then we subtract `nums[j - 1]` if $$j > 0$$. If for every index $$i$$ `nums[i] == sum(nums[..i])` then `sum(nums[j..i] == nums[i] - nums[j - 1] if j > 0 else 0)`. Note that if $$j = 0$$ then we want `sum(nums[..i])`.
**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/sum-of-variable-length-subarrays/solutions/6302934/)_

```python
class Solution3427_SumOfVariableLengthSubarrays_Approach1:
    def subarraySum(self, nums: List[int]) -> int:
        res = nums[0]
        for i in range(1, len(nums)):
            j = i - nums[i] - 1
            nums[i] += nums[i - 1]
            res += nums[i] - (0 if j < 0 else nums[j])
        return res
```

### 🐍 Python 2: Python Prefix Sum — [`Solution3427_SumOfVariableLengthSubarrays_Approach2.py`](./Solution3427_SumOfVariableLengthSubarrays_Approach2.py)

#### 📝 Explanation

**Intuition**

The subarray sum from a given `start` until the current index `i` is the  sum from the beginning of the subarray (index `0`) until `i` subtracted by the sum from subarray index `0` until `start`

**Approach**

Calculate prefix sum of the array.
For each index `i` of the array, calculate the start value (`max(0, i - nums[i]`)
then add the subarray sum (`prefix[i] - prefix[start]`)

**Complexity**

- Time complexity: $$O(n)$$

- Space complexity: $$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/sum-of-variable-length-subarrays/solutions/6301169/)_

```python
class Solution3427_SumOfVariableLengthSubarrays_Approach2:
    def subarraySum(self, nums: List[int]) -> int:
        pref = [0] * (len(nums) + 1)
        for i in range(1, len(nums) + 1):
            pref[i] += pref[i-1] + nums[i-1]

        res = 0
        for i in range(len(nums)):
            start = max(0, i - nums[i])
            res += pref[i+1] - pref[start]

        return res
```

### 🐍 Python 3: Python Elegant & Short | Brute-Force vs Prefix Sum | O(n) — [`Solution3427_SumOfVariableLengthSubarrays_Approach3.py`](./Solution3427_SumOfVariableLengthSubarrays_Approach3.py)

#### 📝 Explanation

**Brute-force version**

**Complexity**

- Time complexity: $$O(n^2)$$
- Space complexity: $$O(n)$$

**Prefix sum version**

**Complexity**

- Time complexity: $$O(n)$$
- Space complexity: $$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/sum-of-variable-length-subarrays/solutions/6305779/)_

```python
class Solution3427_SumOfVariableLengthSubarrays_Approach3:
    def subarraySum(self, nums: list[int]) -> int:
        total_sum = 0

        for i, num in enumerate(nums):
            total_sum += sum(nums[max(0, i - num):i+1])

        return total_sum
```
