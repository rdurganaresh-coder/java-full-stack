[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2210 — Count Hills and Valleys in an Array (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`. An index `i` is part of a **hill** in `nums` if the closest non-equal neighbors of `i` are smaller than `nums[i]`. Similarly, an index `i` is part of a **valley** in `nums` if the closest non-equal neighbors of `i` are larger than `nums[i]`. Adjacent indices `i` and `j` are part of the **same** hill or valley if `nums[i] == nums[j]`.

Note that for an index to be part of a hill or valley, it must have a non-equal neighbor on **both** the left and right of the index.

Return _the number of hills and valleys in_`nums`.

**Example 1:**
    
    
    **Input:** nums = [2,4,1,1,6,5]
    **Output:** 3
    **Explanation:**
    At index 0: There is no non-equal neighbor of 2 on the left, so index 0 is neither a hill nor a valley.
    At index 1: The closest non-equal neighbors of 4 are 2 and 1. Since 4 > 2 and 4 > 1, index 1 is a hill. 
    At index 2: The closest non-equal neighbors of 1 are 4 and 6. Since 1 < 4 and 1 < 6, index 2 is a valley.
    At index 3: The closest non-equal neighbors of 1 are 4 and 6. Since 1 < 4 and 1 < 6, index 3 is a valley, but note that it is part of the same valley as index 2.
    At index 4: The closest non-equal neighbors of 6 are 1 and 5. Since 6 > 1 and 6 > 5, index 4 is a hill.
    At index 5: There is no non-equal neighbor of 5 on the right, so index 5 is neither a hill nor a valley. 
    There are 3 hills and valleys so we return 3.
    

**Example 2:**
    
    
    **Input:** nums = [6,6,5,5,4,1]
    **Output:** 0
    **Explanation:**
    At index 0: There is no non-equal neighbor of 6 on the left, so index 0 is neither a hill nor a valley.
    At index 1: There is no non-equal neighbor of 6 on the left, so index 1 is neither a hill nor a valley.
    At index 2: The closest non-equal neighbors of 5 are 6 and 4. Since 5 < 6 and 5 > 4, index 2 is neither a hill nor a valley.
    At index 3: The closest non-equal neighbors of 5 are 6 and 4. Since 5 < 6 and 5 > 4, index 3 is neither a hill nor a valley.
    At index 4: The closest non-equal neighbors of 4 are 5 and 1. Since 4 < 5 and 4 > 1, index 4 is neither a hill nor a valley.
    At index 5: There is no non-equal neighbor of 1 on the right, so index 5 is neither a hill nor a valley.
    There are 0 hills and valleys so we return 0.
    

**Constraints:**

  * `3 <= nums.length <= 100`
  * `1 <= nums[i] <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2210_CountHillsAndValleysInAnArray_Approach1_test.py`](../../../../../../test/python/arrays/lc_2210_count_hills_and_valleys_in_an_array/Solution2210_CountHillsAndValleysInAnArray_Approach1_test.py) · [`Solution2210_CountHillsAndValleysInAnArray_Approach2_test.py`](../../../../../../test/python/arrays/lc_2210_count_hills_and_valleys_in_an_array/Solution2210_CountHillsAndValleysInAnArray_Approach2_test.py) · [`Solution2210_CountHillsAndValleysInAnArray_Approach3_test.py`](../../../../../../test/python/arrays/lc_2210_count_hills_and_valleys_in_an_array/Solution2210_CountHillsAndValleysInAnArray_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2210_CountHillsAndValleysInAnArray_Approach1.py`](./Solution2210_CountHillsAndValleysInAnArray_Approach1.py)

```python
class Solution2210_CountHillsAndValleysInAnArray_Approach1:
    def countHillValley(self, nums: List[int]) -> int:
        res = 0  # number of peaks and valleys
        n = len(nums)
        for i in range(1, n - 1):
            if nums[i] == nums[i - 1]:
                # deduplication
                continue
            left = (
                0  # left side possibly unequal neighboring corresponding state
            )
            for j in range(i - 1, -1, -1):
                if nums[j] > nums[i]:
                    left = 1
                    break
                elif nums[j] < nums[i]:
                    left = -1
                    break
            right = (
                0  # right side possibly unequal neighboring corresponding state
            )
            for j in range(i + 1, n):
                if nums[j] > nums[i]:
                    right = 1
                    break
                elif nums[j] < nums[i]:
                    right = -1
                    break
            if left == right and left != 0:
                # at this time, index i is part of a peak or valley.
                res += 1
        return res
```

### 🐍 Python 2: Single Pass || Linear Time, Constant Space || Two-Pointers || Beginner-Friendly solutions  — [`Solution2210_CountHillsAndValleysInAnArray_Approach2.py`](./Solution2210_CountHillsAndValleysInAnArray_Approach2.py)

#### 📝 Explanation

$\text{CONCEPT OF THE PROBLEM:}$
<div align='center'>

</div>

---

---
$\text{Simple Explanation:}$
---
- iterate through the array from $index~1$ to $length - 2$
(since first and last elements are guranteed to have no neighbor).

<div align='center'>

</div>

- skip $consecutive~duplicates$ by comparing the $current~element$ with the $next$ one.
- use a $left$ pointer to track the $last~distinct$ element before the $current$ index.
- Now, check if the current element is greater than both neighbors $``hill"$ or smaller than both $``valley"$.
- If a hill or valley is found, $increment~count$.
- Continue the process until the end of the array.
---
- $\text{Time Complexity}: O(n)$
- $\text{Space Complexity}: O(1)$
---

_Explanation source: [original post](https://leetcode.com/problems/count-hills-and-valleys-in-an-array/solutions/7009086/)_

```python
class Solution2210_CountHillsAndValleysInAnArray_Approach2:
    def countHillValley(self, nums: List[int]) -> int:
        count = 0
        left = 0

        for i in range(1, len(nums) - 1):
            if nums[i] != nums[i + 1]:
                if (nums[i] > nums[left] and nums[i] > nums[i + 1]) or \
                   (nums[i] < nums[left] and nums[i] < nums[i + 1]):
                    count += 1
                left = i

        return count
```

### 🐍 Python 3: 1 pass array||beats 100% — [`Solution2210_CountHillsAndValleysInAnArray_Approach3.py`](./Solution2210_CountHillsAndValleysInAnArray_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
An easy problem with 1 pass. Both C++ & Python are done
**Approach**

<!-- Describe your approach to solving the problem. -->
1. let `n=|nums|`
2. set `prev=nums[0]`, `cnt=0`
3. define boolean array `diff[2]={0, 0}`
4. Proceed a nested loop as follows

5. return `cnt`
6. Python code is implemented in the similar way.
7. A single loop variant is done in C++
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
**Code||C++ Python 0ms**

**Single loop ||0ms**

_Explanation source: [original post](https://leetcode.com/problems/count-hills-and-valleys-in-an-array/solutions/7009245/)_

```python
class Solution2210_CountHillsAndValleysInAnArray_Approach3:
    def countHillValley(self, nums: List[int]) -> int:
        n, prev, cnt=len(nums), nums[0], 0
        diff=[0, 0]
        i=0
        while i<n:
            while i<n and prev==nums[i]: i+=1
            if i==n: break
            bigger=1 if nums[i]>prev else 0
            diff[bigger]=1
            cnt+=diff[bigger] and diff[1-bigger]
            diff[1-bigger]=0
            prev=nums[i]
            i+=1
        return cnt
```
