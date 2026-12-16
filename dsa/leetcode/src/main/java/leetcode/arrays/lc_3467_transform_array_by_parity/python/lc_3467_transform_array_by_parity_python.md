[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #3467 — Transform Array by Parity (Python)

## 📖 Problem Statement

You are given an integer array `nums`. Transform `nums` by performing the following operations in the **exact** order specified:

  1. Replace each even number with 0.
  2. Replace each odd numbers with 1.
  3. Sort the modified array in **non-decreasing** order.



Return the resulting array after performing these operations.

**Example 1:**

**Input:** nums = [4,3,2,1]

**Output:** [0,0,1,1]

**Explanation:**

  * Replace the even numbers (4 and 2) with 0 and the odd numbers (3 and 1) with 1. Now, `nums = [0, 1, 0, 1]`.
  * After sorting `nums` in non-descending order, `nums = [0, 0, 1, 1]`.



**Example 2:**

**Input:** nums = [1,5,1,4,2]

**Output:** [0,0,1,1,1]

**Explanation:**

  * Replace the even numbers (4 and 2) with 0 and the odd numbers (1, 5 and 1) with 1. Now, `nums = [1, 1, 1, 0, 0]`.
  * After sorting `nums` in non-descending order, `nums = [0, 0, 1, 1, 1]`.



**Constraints:**

  * `1 <= nums.length <= 100`
  * `1 <= nums[i] <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3467_TransformArrayByParity_Approach1_test.py`](../../../../../../test/python/arrays/lc_3467_transform_array_by_parity/Solution3467_TransformArrayByParity_Approach1_test.py) · [`Solution3467_TransformArrayByParity_Approach2_test.py`](../../../../../../test/python/arrays/lc_3467_transform_array_by_parity/Solution3467_TransformArrayByParity_Approach2_test.py) · [`Solution3467_TransformArrayByParity_Approach3_test.py`](../../../../../../test/python/arrays/lc_3467_transform_array_by_parity/Solution3467_TransformArrayByParity_Approach3_test.py)

### 🐍 Python 1: Python3 ||  constant space  || T/S: 99% / 86% — [`Solution3467_TransformArrayByParity_Approach1.py`](./Solution3467_TransformArrayByParity_Approach1.py)

#### 📝 Explanation

We maintain constant space by overwriting the original array.

[https://leetcode.com/problems/transform-array-by-parity/submissions/1577229579/](https://leetcode.com/problems/transform-array-by-parity/submissions/1577229579/)

I could be wrong, but I think that time complexity is *O*(*N*) and space complexity is *O*(1), in which *N* ~ `len(nums)`.

_Explanation source: [original post](https://leetcode.com/problems/transform-array-by-parity/solutions/6482301/)_

```python
class Solution3467_TransformArrayByParity_Approach1:
    def transformArray(self, nums: List[int]) -> List[int]:

        n, ptr = len(nums), 0

        for num in nums:                # Write zeros
            if num%2 == 0:
                nums[ptr] = 0
                ptr+= 1

        for i in range(ptr, n):         # Fill in remainder
            nums[i] = 1                 # of nums with ones

        return nums
```

### 🐍 Python 2: Python Elegant & Short | O(n) | Count vs Sort — [`Solution3467_TransformArrayByParity_Approach2.py`](./Solution3467_TransformArrayByParity_Approach2.py)

#### 📝 Explanation

**Sorting Complexity**

- Time complexity: $$O(sort)$$
- Space complexity: $$O(n)$$

**Counting Complexity**

- Time complexity: $$O(n)$$
- Space complexity: $$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/transform-array-by-parity/solutions/6482085/)_

```python
class Solution3467_TransformArrayByParity_Approach2:
    def transformArray(self, nums: list[int]) -> list[int]:
        return sorted(num & 1 for num in nums)
```

### 🐍 Python 3: Clean & Simple ✨ | Easy Explanation 🧠 | Beats 100% 💯 | Efficient ⚡ — [`Solution3467_TransformArrayByParity_Approach3.py`](./Solution3467_TransformArrayByParity_Approach3.py)

#### 📝 Explanation

**Intuition**

This problem asks us to transform an array by converting all elements to binary values (0 for even, 1 for odd), then sort the resulting array. The transformation creates a binary representation based on parity, and sorting ensures all 0s come before all 1s in the final result.

**Approach**

We'll use a two-phase transformation and sorting strategy:
1. **Parity transformation**: Iterate through each element and convert based on even/odd status
2. **Binary mapping**: Replace even numbers with 0, odd numbers with 1
3. **In-place modification**: Update the original array to save space
4. **Sorting phase**: Sort the transformed binary array to group 0s and 1s
5. **Final arrangement**: The sorted result will have all 0s followed by all 1s

This approach combines mathematical transformation with sorting to achieve the desired binary grouping.

**Complexity**

- Time complexity: $$O(n \log n)$$
  Where n is the array length, dominated by the sorting operation after the O(n) transformation.

- Space complexity: $$O(1)$$
  We modify the array in-place and sorting typically uses O(log n) extra space for recursion.

_Explanation source: [original post](https://leetcode.com/problems/transform-array-by-parity/solutions/7224563/)_

```python
class Solution3467_TransformArrayByParity_Approach3:
    def transformArray(self, nums):
        for i in range(len(nums)):
            if nums[i] % 2 == 0:
                nums[i] = 0
            else:
                nums[i] = 1
        nums.sort()
        return nums
```
