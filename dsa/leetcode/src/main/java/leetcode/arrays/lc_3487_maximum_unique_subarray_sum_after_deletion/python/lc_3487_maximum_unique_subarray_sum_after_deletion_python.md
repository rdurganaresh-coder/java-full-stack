[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #3487 — Maximum Unique Subarray Sum After Deletion (Python)

## 📖 Problem Statement

You are given an integer array `nums`.

You are allowed to delete any number of elements from `nums` without making it **empty**. After performing the deletions, select a subarray of `nums` such that:

  1. All elements in the subarray are **unique**.
  2. The sum of the elements in the subarray is **maximized**.



Return the **maximum sum** of such a subarray.

**Example 1:**

**Input:** nums = [1,2,3,4,5]

**Output:** 15

**Explanation:**

Select the entire array without deleting any element to obtain the maximum sum.

**Example 2:**

**Input:** nums = [1,1,0,1,1]

**Output:** 1

**Explanation:**

Delete the element `nums[0] == 1`, `nums[1] == 1`, `nums[2] == 0`, and `nums[3] == 1`. Select the entire array `[1]` to obtain the maximum sum.

**Example 3:**

**Input:** nums = [1,2,-1,-2,1,0,-1]

**Output:** 3

**Explanation:**

Delete the elements `nums[2] == -1` and `nums[3] == -2`, and select the subarray `[2, 1]` from `[1, 2, 1, 0, -1]` to obtain the maximum sum.

**Constraints:**

  * `1 <= nums.length <= 100`
  * `-100 <= nums[i] <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3487_MaximumUniqueSubarraySumAfterDeletion_Approach1_test.py`](../../../../../../test/python/arrays/lc_3487_maximum_unique_subarray_sum_after_deletion/Solution3487_MaximumUniqueSubarraySumAfterDeletion_Approach1_test.py) · [`Solution3487_MaximumUniqueSubarraySumAfterDeletion_Approach2_test.py`](../../../../../../test/python/arrays/lc_3487_maximum_unique_subarray_sum_after_deletion/Solution3487_MaximumUniqueSubarraySumAfterDeletion_Approach2_test.py) · [`Solution3487_MaximumUniqueSubarraySumAfterDeletion_Approach3_test.py`](../../../../../../test/python/arrays/lc_3487_maximum_unique_subarray_sum_after_deletion/Solution3487_MaximumUniqueSubarraySumAfterDeletion_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3487_MaximumUniqueSubarraySumAfterDeletion_Approach1.py`](./Solution3487_MaximumUniqueSubarraySumAfterDeletion_Approach1.py)

```python
class Solution3487_MaximumUniqueSubarraySumAfterDeletion_Approach1:
    def maxSum(self, nums: List[int]) -> int:
        positiveNumsSet = set([num for num in nums if num > 0])
        return max(nums) if len(positiveNumsSet) == 0 else sum(positiveNumsSet)
```

### 🐍 Python 2: Double Pass to Single Pass Code Transit, Diagram - Dry Runs, NO GPT || Easy, Intuit Code [Beginner] — [`Solution3487_MaximumUniqueSubarraySumAfterDeletion_Approach2.py`](./Solution3487_MaximumUniqueSubarraySumAfterDeletion_Approach2.py)

#### 📝 Explanation

**Video Explanation**

[ Video is in Hindi, English Audio can be changable from setting, in few hours ]

**Lecture Notes & Thinking Analogy**

**Edge Case**

> Time complexity: `O( 2*N )` Space complexity: `O( 100 )`

> Time complexity: `O( N )` Space complexity: `O( 100 )`

_Explanation source: [original post](https://leetcode.com/problems/maximum-unique-subarray-sum-after-deletion/solutions/7001503/)_

```python
class Solution3487_MaximumUniqueSubarraySumAfterDeletion_Approach2:
    def maxSum(self, nums: List[int]) -> int:

        # check if all are negative
        mn = float('-inf')
        pos = False
        for val in nums:
            if val > 0:
                pos = True
                break
            mn = max(mn, val)

        if not pos:
            return mn

        # else answer will always a positive number or 0
        seen = set()
        sum_ = 0

        for val in nums:
            if val >= 0:
                if val not in seen:
                    if val >= 0:
                        sum_ += val
                seen.add(val)

        return sum_
```

### 🐍 Python 3: bitset or bitmask seen vs 1-liner||C++ Py3 beats 100% — [`Solution3487_MaximumUniqueSubarraySumAfterDeletion_Approach3.py`](./Solution3487_MaximumUniqueSubarraySumAfterDeletion_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
an easy problem; it can be done by using bitset or bitmask

Add a 1-liner Python code; 1 pass solution is added thanks to @Sergei.
**why an easy question with low acceptance rate?**

There may be negative numbers; if all numbers are negative,what is the answer? In this case, it can not be 0.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. let `M=max(nums)`
2. if `M<=0` return M
3. Declare `seen` as `bitset<101>`
4. Take the sum of x for x in nums if x>=0 and not `seen`
5. return `ans`
6. Pyhon has no bitset, so the implementation is using bitmask.
7. Python 1-line code uses `set`
8. Add C++ 1 pass solution
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(101)$
**Code||C++, Py3 0ms**

**Python 1-liner|0ms**

**C++ 1 pass ||0ms**

_Explanation source: [original post](https://leetcode.com/problems/maximum-unique-subarray-sum-after-deletion/solutions/7000841/)_

```python
class Solution3487_MaximumUniqueSubarraySumAfterDeletion_Approach3:
    def maxSum(self, nums: List[int]) -> int:
        M=max(nums)
        if M<=0: return M
        seen, Sum=0, 0
        for x in nums:
            if x>=0 and (seen>>x)&1==0:
                Sum+=x
                seen|=(1<<x)
        return Sum
```
