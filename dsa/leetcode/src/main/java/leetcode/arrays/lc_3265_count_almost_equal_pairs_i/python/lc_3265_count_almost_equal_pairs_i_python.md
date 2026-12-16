[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #3265 — Count Almost Equal Pairs I (Python)

## 📖 Problem Statement

You are given an array `nums` consisting of positive integers.

We call two integers `x` and `y` in this problem **almost equal** if both integers can become equal after performing the following operation **at most once** :

  * Choose **either** `x` or `y` and swap any two digits within the chosen number.



Return the number of indices `i` and `j` in `nums` where `i < j` such that `nums[i]` and `nums[j]` are **almost equal**.

**Note** that it is allowed for an integer to have leading zeros after performing an operation.

**Example 1:**

**Input:** nums = [3,12,30,17,21]

**Output:** 2

**Explanation:**

The almost equal pairs of elements are:

  * 3 and 30. By swapping 3 and 0 in 30, you get 3.
  * 12 and 21. By swapping 1 and 2 in 12, you get 21.



**Example 2:**

**Input:** nums = [1,1,1,1,1]

**Output:** 10

**Explanation:**

Every two elements in the array are almost equal.

**Example 3:**

**Input:** nums = [123,231]

**Output:** 0

**Explanation:**

We cannot swap any two digits of 123 or 231 to reach the other.

**Constraints:**

  * `2 <= nums.length <= 100`
  * `1 <= nums[i] <= 10^6`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3265_CountAlmostEqualPairsI_Approach1_test.py`](../../../../../../test/python/arrays/lc_3265_count_almost_equal_pairs_i/Solution3265_CountAlmostEqualPairsI_Approach1_test.py) · [`Solution3265_CountAlmostEqualPairsI_Approach2_test.py`](../../../../../../test/python/arrays/lc_3265_count_almost_equal_pairs_i/Solution3265_CountAlmostEqualPairsI_Approach2_test.py)

### 🐍 Python 1: Concise Code | Compare pairs with 2 mismatches and 2 variables | Brute Force — [`Solution3265_CountAlmostEqualPairsI_Approach1.py`](./Solution3265_CountAlmostEqualPairsI_Approach1.py)

#### 📝 Explanation

**Intuition**

You can only have 2 or no mismatches and the mismatches should only occur between 2 digits which are present in both the numbers to be called as "almost equal".

**Approach**

Use the brute force technique as the constraints are lower and check for mismatches for every pair in nums.

**Complexity**

- Time complexity: $$O(n^2 * log(max(nums)))$$

- Space complexity: $$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/count-almost-equal-pairs-i/solutions/6275495/)_

```python
class Solution3265_CountAlmostEqualPairsI_Approach1:
    def countPairs(self, nums: List[int]) -> int:
        n=len(nums)
        def isAlmostEqual(a,b):
            if a==b:return True
            chances=2
            x=y=-1
            while a>0 or b>0:
                if a%10!=b%10:
                    chances-=1
                    if x==-1:
                        x=a%10
                        y=b%10
                    elif a%10!=y or b%10!=x:return False
                a//=10
                b//=10
            return chances==0
        return sum(isAlmostEqual(nums[i],nums[j]) for j in range(1,n) for i in range(j))
```

### 🐍 Python 2: If you want to understand, then check this solution  — [`Solution3265_CountAlmostEqualPairsI_Approach2.py`](./Solution3265_CountAlmostEqualPairsI_Approach2.py)

```python
from typing import List
class Solution3265_CountAlmostEqualPairsI_Approach2:
    def countPairs(self, nums: List[int]) -> int:
        def check(x, y):
            if x == y:
                return True

            sx = list(str(x))
            sy = list(str(y))

            for i in range(len(sx)):
                for j in range(i, len(sx)):
                    temp = sx[:]
                    temp[i], temp[j] = temp[j], temp[i]

                    if int("".join(temp)) == y:
                        return True

            for i in range(len(sy)):
                for j in range(i, len(sy)):
                    temp = sy[:]
                    temp[i], temp[j] = temp[j], temp[i]

                    if int("".join(temp)) == x:
                        return True

            return False

        count = 0
        n = len(nums)

        for i in range(n):
            for j in range(i + 1, n):
                if check(nums[i], nums[j]):
                    count += 1

        return count
```
