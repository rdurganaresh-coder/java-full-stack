[← Back to Dynamic Programming](../../README.md)

# 🧩 #2035 — Partition Array Into Two Arrays to Minimize Sum Difference (Python)

## 📖 Problem Statement

You are given an integer array `nums` of `2 * n` integers. You need to partition `nums` into **two** arrays of length `n` to **minimize the absolute difference** of the **sums** of the arrays. To partition `nums`, put each element of `nums` into **one** of the two arrays.

Return _the**minimum** possible absolute difference_.

**Example 1:**

![example-1](../java/images/lc_2035_partition_array_into_two_arrays_to_minimize_sum_difference_img1.png)
    
    
    **Input:** nums = [3,9,7,3]
    **Output:** 2
    **Explanation:** One optimal partition is: [3,9] and [7,3].
    The absolute difference between the sums of the arrays is abs((3 + 9) - (7 + 3)) = 2.
    

**Example 2:**
    
    
    **Input:** nums = [-36,36]
    **Output:** 72
    **Explanation:** One optimal partition is: [-36] and [36].
    The absolute difference between the sums of the arrays is abs((-36) - (36)) = 72.
    

**Example 3:**

![example-3](../java/images/lc_2035_partition_array_into_two_arrays_to_minimize_sum_difference_img2.png)
    
    
    **Input:** nums = [2,-1,0,4,-2,-9]
    **Output:** 0
    **Explanation:** One optimal partition is: [2,4,-9] and [-1,0,-2].
    The absolute difference between the sums of the arrays is abs((2 + 4 + -9) - (-1 + 0 + -2)) = 0.
    

**Constraints:**

  * `1 <= n <= 15`
  * `nums.length == 2 * n`
  * `-10^7 <= nums[i] <= 10^7`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2035_PartitionArrayIntoTwoArraysToMinimizeSumDifference_Approach1_test.py`](../../../../../../test/python/dp/lc_2035_partition_array_into_two_arrays_to_minimize_sum_difference/Solution2035_PartitionArrayIntoTwoArraysToMinimizeSumDifference_Approach1_test.py) · [`Solution2035_PartitionArrayIntoTwoArraysToMinimizeSumDifference_Approach2_test.py`](../../../../../../test/python/dp/lc_2035_partition_array_into_two_arrays_to_minimize_sum_difference/Solution2035_PartitionArrayIntoTwoArraysToMinimizeSumDifference_Approach2_test.py) · [`Solution2035_PartitionArrayIntoTwoArraysToMinimizeSumDifference_Approach3_test.py`](../../../../../../test/python/dp/lc_2035_partition_array_into_two_arrays_to_minimize_sum_difference/Solution2035_PartitionArrayIntoTwoArraysToMinimizeSumDifference_Approach3_test.py)

### 🐍 Python 1: 2035. Partition Array Into Two Arrays to Minimize Sum Difference — [`Solution2035_PartitionArrayIntoTwoArraysToMinimizeSumDifference_Approach1.py`](./Solution2035_PartitionArrayIntoTwoArraysToMinimizeSumDifference_Approach1.py)

#### 📝 Explanation

**💡 Core Concept & Intuition**

We are given an array of size 2n. We need to divide it into two subsets of equal size n such that the absolute difference between their sums is minimized.

Let:
* **S1** = Sum of the first subset.
* **S2** = Sum of the second subset.
* **total** = Sum of all elements.

Since S2 = total - S1, the absolute difference between the two subset sums is:
Difference = |S1 - S2|

Substituting S2 = total - S1:
Difference = |total - 2 * S1|

Our goal is to select exactly n elements such that this difference is minimized.

**Why Standard DP Is Not Ideal**

* **Negative Numbers:** Array-indexed subset-sum DP becomes difficult because sums can be negative.
* **Strict Size Constraint:** We must select exactly n elements, so we need to track both the sum and the number of selected elements.
* **Large Sum Range:** The possible sums can be too large for an efficient DP table.

**Optimization Strategy: Meet-in-the-Middle**

Instead of considering every possible subset of the original array directly, we divide the array into two halves:
* **left:** First n elements.
* **right:** Last n elements.

For each k from 0 to n:
1. Choose exactly k elements from left.
2. Choose exactly n - k elements from right.
3. Combine their subset sums to form a valid subset containing exactly n elements.

We store subset sums grouped by the number of selected elements. After sorting the subset-sum lists, we use a Two-Pointer Search to find a combined sum as close as possible to half of the total sum. This approach significantly reduces the search space.

---

**🔍 Step-by-Step Example Walkthrough**

Consider the following input:
nums = [3, 9, 7, 3]

The array contains 4 elements, so:
n = 4 / 2 = 2

The total sum is:
total = 3 + 9 + 7 + 3 = 22

**Step 1: Split the Array**

* left  = [3, 9]
* right = [7, 3]

We must select exactly 2 elements for the first subset.

**Step 2: Iterate Over the Number of Elements Selected From the Left Half**

**Case 1: k = 0**

Choose 0 elements from left and 2 elements from right.
* leftSums[0]  = [0]
* rightSums[2] = [10]

The combined sum is:
* S1 = 0 + 10 = 10
* Difference = |22 - 2 * 10| = 2

Current minimum:
* ans = 2

**Case 2: k = 1**

Choose 1 element from each half.
* leftSums[1]  = [3, 9]
* rightSums[1] = [3, 7]

Both lists are sorted. Initialize the pointers:
* i = 0
* j = 1

**Iteration 1**
* leftSums[i]  = 3
* rightSums[j] = 7
* S1 = 3 + 7 = 10
* diff = 22 - 2 * 10 = 2

The absolute difference is 2. Since diff > 0, the combined sum is too small. Move i forward to increase the combined sum.
* i = 1
* j = 1

**Iteration 2**
* leftSums[i]  = 9
* rightSums[j] = 7
* S1 = 9 + 7 = 16
* diff = 22 - 2 * 16 = -10

The absolute difference is 10. Since diff < 0, the combined sum is too large. Move j backward.
* i = 1
* j = 0

**Iteration 3**
* leftSums[i]  = 9
* rightSums[j] = 3
* S1 = 9 + 3 = 12
* diff = 22 - 2 * 12 = -2

The absolute difference is 2. Move j backward again. Since j = -1, the loop terminates. The minimum difference remains:
* ans = 2

**Case 3: k = 2**

Choose 2 elements from left and 0 elements from right.
* leftSums[2]  = [12]
* rightSums[0] = [0]

The combined sum is:
* S1 = 12 + 0 = 12
* Difference = |22 - 2 * 12| = 2

The minimum difference remains 2.

**Final Output**

* Output: 2

One optimal partition is:
* Subset 1 = [3, 7] -> Sum = 10
* Subset 2 = [9, 3] -> Sum = 12
* Absolute Difference = |10 - 12| = 2

---

**💻 Multi-Language Solutions**

**1. Python Solution**

**2. C++ Solution**

**3. Java Solution**

📊 Complexity Analysis
Let n be half the length of the original array. The original array contains 2n elements.

Time Complexity: O(n × 2^n)
1. Subset Sum Generation

Each half contains n elements. Generating all subset sums requires O(2^n) operations per half, excluding the cost of summing the selected elements.

2. Sorting

The total number of subset sums across all groups is:

C(n, 0) + C(n, 1) + ... + C(n, n) = 2^n

Sorting the groups takes at most O(n × 2^n) time.

3. Searching

Python and JavaScript use two-pointer traversal for each k.
C++ and Java use binary search for each left-side subset sum.
The overall time complexity is:

O(n × 2^n)

If N is the length of the original array, this can also be written as:

O(N × 2^(N/2))

Since LeetCode 2035 has N <= 30, we have n <= 15, making this approach practical.

Space Complexity: O(2^n)
We store all subset sums of both halves.

Each half generates 2^n subset sums in total, distributed across n + 1 groups.

Therefore, the auxiliary space complexity is:

O(2^n)

_Explanation source: [original post](https://leetcode.com/problems/partition-array-into-two-arrays-to-minimize-sum-difference/solutions/8563853/)_

```python
from itertools import combinations
from typing import List

class Solution2035_PartitionArrayIntoTwoArraysToMinimizeSumDifference_Approach1:
    def minimumDifference(self, nums: List[int]) -> int:
        n = len(nums) // 2
        total = sum(nums)

        left = nums[:n]
        right = nums[n:]

        ans = float("inf")

        for k in range(n + 1):
            leftList = sorted(sum(c) for c in combinations(left, k))
            rightList = sorted(sum(c) for c in combinations(right, n - k))

            i = 0
            j = len(rightList) - 1

            while i < len(leftList) and j >= 0:
                s1 = leftList[i] + rightList[j]
                diff = total - 2 * s1

                ans = min(ans, abs(diff))

                if diff > 0:
                    i += 1
                elif diff < 0:
                    j -= 1
                else:
                    return 0

        return ans
```

### 🐍 Python 2: PYTHON MITM MUST KNOW — [`Solution2035_PartitionArrayIntoTwoArraysToMinimizeSumDifference_Approach2.py`](./Solution2035_PartitionArrayIntoTwoArraysToMinimizeSumDifference_Approach2.py)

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

_Explanation source: [original post](https://leetcode.com/problems/partition-array-into-two-arrays-to-minimize-sum-difference/solutions/8338911/)_

```python
# https://leetcode.com/problems/partition-array-into-two-arrays-to-minimize-sum-difference/
class Solution2035_PartitionArrayIntoTwoArraysToMinimizeSumDifference_Approach2:
    def minimumDifference(self, arr) -> int:
        """
We need to divide the 2n elements into two groups containing exactly n
elements each such that the absolute difference between their sums is
as small as possible

Let the sum of one chosen group be S and the total sum of the array be T

The other group's sum is T - S

The required difference is

|S - (T - S)| = |2S - T|

Therefore, instead of directly thinking about two partitions, the problem
becomes choosing exactly n elements whose sum is as close as possible to
T / 2

Trying all combinations of n elements takes O(C(2n, n)), which is too
expensive

Since the array length is at most 30, split it into two halves of size n

For each half, generate all subset sums and group them by the number of
elements chosen

mp[k] stores all possible sums obtained by selecting exactly k elements
from that half

Suppose we choose k elements from the right half

Then we must choose n - k elements from the left half so that the total
number of selected elements is exactly n

For every sum from the right half, find a compatible sum from the left
half such that their combined sum is as close as possible to T / 2

The left sums are sorted, so binary search can be used to find the
closest candidates efficiently

For each right sum, only the two neighbors around the insertion position
need to be checked because one of them gives the minimum difference

Update the answer using

|T - 2 * (left_sum + right_sum)|

This meet-in-the-middle approach reduces the complexity from exponential
in 2n to roughly O(n * 2^n), which is efficient for n ≤ 15
"""
        n=len(arr)

        def gen(arr):
            max_len=len(arr)
            mp=defaultdict(list)
            for mask in range(1<<max_len):
                total=0
                bit_count=bin(mask)[2:].count('1')
                for i in range(max_len):
                    if mask & (1<<i):
                        total+=arr[i]
                mp[bit_count].append(total)
            return mp
        mid=(len(arr))>>1
        mp_left=gen(arr[:mid])
        mp_right=gen(arr[mid:])
        for k in mp_left:
            mp_left[k].sort()
        for k in mp_right:
            mp_right[k].sort()
        # print(mp_left)
        # print(mp_right)
        ans=float('inf')
        total=sum(arr)
        for val in mp_right:
            #we have one of size val 
            #other one size is n-val
            left_sz=len(arr)//2-val
            #to minimise a-b = 0 -> a+b=s 
            #2a=x+s -> a=(x+s)/2 
            #2s-2b=x+s
            #x=s-2b 
            for value in mp_right[val]:
                idx=bisect.bisect_left(mp_left[left_sz],total//2-value)
                ans=min(ans,abs(total-2*((mp_left[left_sz][idx-1] +value) if idx>0 else float('inf'))),abs(total-2*((mp_left[left_sz][idx]+value if idx<len(mp_left[left_sz]) else float('inf')))))
        return ans
```

### 🐍 Python 3: Partition Array Into Two Arrays to Minimize Sum Difference-Meet-in-the-Middle & Subset Sum Optimized — [`Solution2035_PartitionArrayIntoTwoArraysToMinimizeSumDifference_Approach3.py`](./Solution2035_PartitionArrayIntoTwoArraysToMinimizeSumDifference_Approach3.py)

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

_Explanation source: [original post](https://leetcode.com/problems/partition-array-into-two-arrays-to-minimize-sum-difference/solutions/8149714/)_

```python
class Solution2035_PartitionArrayIntoTwoArraysToMinimizeSumDifference_Approach3:
    def minimumDifference(self, nums: List[int]) -> int:
        N = len(nums) // 2 # Note this is N/2, ie no. of elements required in each.

        def get_sums(nums): # generate all combinations sum of k elements
            ans = {}
            N = len(nums)
            for k in range(1, N+1): # takes k element for nums
                sums = []
                for comb in combinations(nums, k):
                    s = sum(comb)
                    sums.append(s)
                ans[k] = sums
            return ans

        left_part, right_part = nums[:N], nums[N:]
        left_sums, right_sums = get_sums(left_part), get_sums(right_part)
        ans = abs(sum(left_part) - sum(right_part)) # the case when taking all N from left_part for left_ans, and vice versa
        total = sum(nums) 
        half = total // 2 # the best sum required for each, we have to find sum nearest to this
        for k in range(1, N):
            left = left_sums[k] # if taking k no. from left_sums
            right = right_sums[N-k] # then we have to take remaining N-k from right_sums.
            right.sort() # sorting, so that we can binary search the required value
            for x in left:
                r = half - x # required, how much we need to add in x to bring it closer to half.
                p = bisect.bisect_left(right, r) # we are finding index of value closest to r, present in right, using binary search
                for q in [p, p-1]:
                    if 0 <= q < len(right):
                        left_ans_sum = x + right[q]
                        right_ans_sum = total - left_ans_sum
                        diff = abs(left_ans_sum - right_ans_sum)
                        ans = min(ans, diff) 
        return ans
```
