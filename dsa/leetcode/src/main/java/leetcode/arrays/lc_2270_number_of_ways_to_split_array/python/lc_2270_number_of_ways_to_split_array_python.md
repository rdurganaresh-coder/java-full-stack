[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2270 — Number of Ways to Split Array (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` of length `n`.

`nums` contains a **valid split** at index `i` if the following are true:

  * The sum of the first `i + 1` elements is **greater than or equal to** the sum of the last `n - i - 1` elements.
  * There is **at least one** element to the right of `i`. That is, `0 <= i < n - 1`.



Return _the number of**valid splits** in_ `nums`.

**Example 1:**
    
    
    **Input:** nums = [10,4,-8,7]
    **Output:** 2
    **Explanation:** 
    There are three ways of splitting nums into two non-empty parts:
    - Split nums at index 0. Then, the first part is [10], and its sum is 10. The second part is [4,-8,7], and its sum is 3. Since 10 >= 3, i = 0 is a valid split.
    - Split nums at index 1. Then, the first part is [10,4], and its sum is 14. The second part is [-8,7], and its sum is -1. Since 14 >= -1, i = 1 is a valid split.
    - Split nums at index 2. Then, the first part is [10,4,-8], and its sum is 6. The second part is [7], and its sum is 7. Since 6 < 7, i = 2 is not a valid split.
    Thus, the number of valid splits in nums is 2.
    

**Example 2:**
    
    
    **Input:** nums = [2,3,1,0]
    **Output:** 2
    **Explanation:** 
    There are two valid splits in nums:
    - Split nums at index 1. Then, the first part is [2,3], and its sum is 5. The second part is [1,0], and its sum is 1. Since 5 >= 1, i = 1 is a valid split. 
    - Split nums at index 2. Then, the first part is [2,3,1], and its sum is 6. The second part is [0], and its sum is 0. Since 6 >= 0, i = 2 is a valid split.
    

**Constraints:**

  * `2 <= nums.length <= 10^5`
  * `-10^5 <= nums[i] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2270_NumberOfWaysToSplitArray_Approach1_test.py`](../../../../../../test/python/arrays/lc_2270_number_of_ways_to_split_array/Solution2270_NumberOfWaysToSplitArray_Approach1_test.py) · [`Solution2270_NumberOfWaysToSplitArray_Approach2_test.py`](../../../../../../test/python/arrays/lc_2270_number_of_ways_to_split_array/Solution2270_NumberOfWaysToSplitArray_Approach2_test.py) · [`Solution2270_NumberOfWaysToSplitArray_Approach3_test.py`](../../../../../../test/python/arrays/lc_2270_number_of_ways_to_split_array/Solution2270_NumberOfWaysToSplitArray_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2270_NumberOfWaysToSplitArray_Approach1.py`](./Solution2270_NumberOfWaysToSplitArray_Approach1.py)

```python
class Solution2270_NumberOfWaysToSplitArray_Approach1:
    def waysToSplitArray(self, nums: list[int]) -> int:
        n = len(nums)
        # Prefix sum array to store cumulative sums
        pref_sum = [0] * n
        pref_sum[0] = nums[0]

        # Build prefix sum array
        for i in range(1, n):
            pref_sum[i] = pref_sum[i - 1] + nums[i]

        # Check each possible split position
        count = sum(
            1 for i in range(n - 1) if pref_sum[i] >= pref_sum[-1] - pref_sum[i]
        )

        return count
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2270_NumberOfWaysToSplitArray_Approach2.py`](./Solution2270_NumberOfWaysToSplitArray_Approach2.py)

```python
class Solution2270_NumberOfWaysToSplitArray_Approach2:
    def waysToSplitArray(self, nums: list[int]) -> int:
        # Keep track of sum of elements on left and right sides
        left_sum = right_sum = 0

        # Initially all elements are on right side
        right_sum = sum(nums)

        # Try each possible split position
        count = 0
        for i in range(len(nums) - 1):
            # Move current element from right to left side
            left_sum += nums[i]
            right_sum -= nums[i]

            # Check if this creates a valid split
            if left_sum >= right_sum:
                count += 1

        return count
```

### 🐍 Python 3: Prefix Sum with O(1) space||C++beats 100% — [`Solution2270_NumberOfWaysToSplitArray_Approach3.py`](./Solution2270_NumberOfWaysToSplitArray_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Find the number of ways splitting the array `nums` such that `sum(nums[0...i])>=sum(nums[i+1...])`.
How?
1. compute `sum=sum(nums)`
2. Use a loop to find whether i satisfying `sum(nums[0..i])>=sum(nums[i+1..])=sum-sum(nums[0..i])`

2 pass solution. Python is also made
Using inequality $$\sum_{k=0}^i nums[k]\geq \sum_{k=i+1 }^{n-1}nums[k] \iff 2 \sum_{k=0}^i nums[k]\geq sum$$ can simplify the code.
**Approach**

<!-- Describe your approach to solving the problem. -->
[Please  Turn on English subtitles if necessary]
1. Compute `sum=sum(nums)` by using `std::accumulate`
2. Set `acc=0` as the variable for prefix sum (Note using long long to avoid of overflowing)
3. Initialize `cnt=0`
4. Procced a loop as follow

5. `cnt` is the answer
6. Python code is made with the same logic.
7. A slight variant of C++ is made by using `std::count_if` with lambda instead of the for-loop in the 1st C++.
8. 2nd Python using accumulate(  for Python prefix sum). A 2-line code is made. In contrary to Python, C++ `std::partial_sum` may have problem with int overflowing for using the similar method.
9. Python 1-liner is done modified from the 2-line code. More 1-liner codes can be ref the comments by @maria_q ref. https://leetcode.com/problems/number-of-ways-to-split-array/solutions/6223222/one-line-solution/
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O( n)$$-->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
**Code||C++ 0ms beats 100%**

**2nd C++ using count_if instead of the for-loop**

**2nd Python 2-line TC: O(n) SC: O(n)**

**Python 1-liner**

_Explanation source: [original post](https://leetcode.com/problems/number-of-ways-to-split-array/solutions/6220658/)_

```python
class Solution2270_NumberOfWaysToSplitArray_Approach3:
    def waysToSplitArray(self, nums: List[int]) -> int:
        n=len(nums)
        Sum=sum(nums)
        acc, cnt=0, 0
        for i in range(n-1):
            acc+=nums[i]
            cnt+=(2*acc>=Sum)
        return cnt
```
