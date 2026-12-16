[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #3354 — Make Array Elements Equal to Zero (Python)

## 📖 Problem Statement

You are given an integer array `nums`.

Start by selecting a starting position `curr` such that `nums[curr] == 0`, and choose a movement **direction** of either left or right.

After that, you repeat the following process:

  * If `curr` is out of the range `[0, n - 1]`, this process ends.
  * If `nums[curr] == 0`, move in the current direction by **incrementing** `curr` if you are moving right, or **decrementing** `curr` if you are moving left.
  * Else if `nums[curr] > 0`: 
    * Decrement `nums[curr]` by 1.
    * **Reverse** your movement direction (left becomes right and vice versa).
    * Take a step in your new direction.



A selection of the initial position `curr` and movement direction is considered **valid** if every element in `nums` becomes 0 by the end of the process.

Return the number of possible **valid** selections.

**Example 1:**

**Input:** nums = [1,0,2,0,3]

**Output:** 2

**Explanation:**

The only possible valid selections are the following:

  * Choose `curr = 3`, and a movement direction to the left. 
    * `[1,0,2,**_0_** ,3] -> [1,0,**_2_** ,0,3] -> [1,0,1,**_0_** ,3] -> [1,0,1,0,**_3_**] -> [1,0,1,**_0_** ,2] -> [1,0,**_1_** ,0,2] -> [1,0,0,**_0_** ,2] -> [1,0,0,0,**_2_**] -> [1,0,0,**_0_** ,1] -> [1,0,**_0_** ,0,1] -> [1,**_0_** ,0,0,1] -> [**_1_** ,0,0,0,1] -> [0,**_0_** ,0,0,1] -> [0,0,**_0_** ,0,1] -> [0,0,0,**_0_** ,1] -> [0,0,0,0,**_1_**] -> [0,0,0,0,0]`.
  * Choose `curr = 3`, and a movement direction to the right. 
    * `[1,0,2,**_0_** ,3] -> [1,0,2,0,**_3_**] -> [1,0,2,**_0_** ,2] -> [1,0,**_2_** ,0,2] -> [1,0,1,**_0_** ,2] -> [1,0,1,0,**_2_**] -> [1,0,1,**_0_** ,1] -> [1,0,**_1_** ,0,1] -> [1,0,0,**_0_** ,1] -> [1,0,0,0,**_1_**] -> [1,0,0,**_0_** ,0] -> [1,0,**_0_** ,0,0] -> [1,**_0_** ,0,0,0] -> [**_1_** ,0,0,0,0] -> [0,0,0,0,0].`



**Example 2:**

**Input:** nums = [2,3,4,0,4,1,0]

**Output:** 0

**Explanation:**

There are no possible valid selections.

**Constraints:**

  * `1 <= nums.length <= 100`
  * `0 <= nums[i] <= 100`
  * There is at least one element `i` where `nums[i] == 0`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3354_MakeArrayElementsEqualToZero_Approach1_test.py`](../../../../../../test/python/arrays/lc_3354_make_array_elements_equal_to_zero/Solution3354_MakeArrayElementsEqualToZero_Approach1_test.py) · [`Solution3354_MakeArrayElementsEqualToZero_Approach2_test.py`](../../../../../../test/python/arrays/lc_3354_make_array_elements_equal_to_zero/Solution3354_MakeArrayElementsEqualToZero_Approach2_test.py) · [`Solution3354_MakeArrayElementsEqualToZero_Approach3_test.py`](../../../../../../test/python/arrays/lc_3354_make_array_elements_equal_to_zero/Solution3354_MakeArrayElementsEqualToZero_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3354_MakeArrayElementsEqualToZero_Approach1.py`](./Solution3354_MakeArrayElementsEqualToZero_Approach1.py)

```python
class Solution3354_MakeArrayElementsEqualToZero_Approach1:
    def countValidSelections(self, nums):
        count = 0
        nonZeros = sum(1 for x in nums if x > 0)
        n = len(nums)
        for i in range(n):
            if nums[i] == 0:
                if self.isValid(nums, nonZeros, i, -1):
                    count += 1
                if self.isValid(nums, nonZeros, i, 1):
                    count += 1
        return count

    def isValid(self, nums, nonZeros, start, direction):
        temp = nums[:]
        curr = start
        while nonZeros > 0 and 0 <= curr < len(nums):
            if temp[curr] > 0:
                temp[curr] -= 1
                direction *= -1
                if temp[curr] == 0:
                    nonZeros -= 1
            curr += direction
        return nonZeros == 0
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3354_MakeArrayElementsEqualToZero_Approach2.py`](./Solution3354_MakeArrayElementsEqualToZero_Approach2.py)

```python
class Solution3354_MakeArrayElementsEqualToZero_Approach2:
    def countValidSelections(self, nums):
        n = len(nums)
        ans = 0
        s = sum(nums)
        left, right = 0, s
        for i in range(n):
            if nums[i] == 0:
                if 0 <= left - right <= 1:
                    ans += 1
                if 0 <= right - left <= 1:
                    ans += 1
            else:
                left += nums[i]
                right -= nums[i]
        return ans
```

### 🐍 Python 3: Prefix sum + equal_range |beats 100% — [`Solution3354_MakeArrayElementsEqualToZero_Approach3.py`](./Solution3354_MakeArrayElementsEqualToZero_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Use prefix sum with a container holding indices for 0.
Start only at `i` if `nums[i]=0`. When the absolute difference of `prefix sum-suffix sum>1`, it's not valid.

Thanks to @Sergei, a solution using prefix sum & binary search is also implemented.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. let `n=|nums|`
2. declare the vector `zIdx` holding holding indices for  `nums[i]` being 0
3.  if nums[0]==0: ` zIdx.push_back(0)`
4. 1st loop reuse `nums` for prefix sum  & construct `zIdx`

5. let `cnt=0, sum=nums[n-1]`
6. Proceed the 2nd loop; this is key issue for valid movements

7. `cnt` is the answer
8. Thanks to @Kostiantyn Lazukin mentioning his branchless solution. Add a simple version with space O(1)
9. Add a Py3 code
10. Add a Java code
11.  Add a C code
12. Add a Rust code
13. Thanks to @Sergei mentioning his solution, a C++ using prefix sum+ binary search is implemented
14. the `std::equal_range` is used to find the range `[r, l)` for the searching target  value h; the edge case is `sum/2=0` which must be carefully treated.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(|zIdx|)$, at worst $O(n)$
variant: $O(1)$
**Code|C++ 0ms**

**variant| C++ 0ms**

**C++ using partial_sum & binary seach**

_Explanation source: [original post](https://leetcode.com/problems/make-array-elements-equal-to-zero/solutions/7306424/)_

```python
class Solution3354_MakeArrayElementsEqualToZero_Approach3:
    def countValidSelections(self, nums: List[int]) -> int:
        prefix, cnt=0, 0
        Sum=sum(nums)
        for x in nums:
            prefix+=x
            if x==0:
                cnt+=2*(2*prefix==Sum)
                cnt+=(abs(2*prefix-Sum)==1)
        return cnt
```
