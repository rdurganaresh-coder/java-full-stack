[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #645 — Set Mismatch (Python)

## 📖 Problem Statement

You have a set of integers `s`, which originally contains all the numbers from `1` to `n`. Unfortunately, due to some error, one of the numbers in `s` got duplicated to another number in the set, which results in **repetition of one** number and **loss of another** number.

You are given an integer array `nums` representing the data status of this set after the error.

Find the number that occurs twice and the number that is missing and return _them in the form of an array_.

**Example 1:**
    
    
    **Input:** nums = [1,2,2,4]
    **Output:** [2,3]
    

**Example 2:**
    
    
    **Input:** nums = [1,1]
    **Output:** [1,2]
    

**Constraints:**

  * `2 <= nums.length <= 10^4`
  * `1 <= nums[i] <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0645_SetMismatch_test.py`](../../../../../../test/python/math_bits/lc_0645_set_mismatch/Solution0645_SetMismatch_test.py)

### 🐍 Python 1: Python 3  ||   3 lines, sets   ||  T/S: 99% / 39% — [`Solution0645_SetMismatch.py`](./Solution0645_SetMismatch.py)

#### 📝 Explanation

[https://leetcode.com/problems/set-mismatch/submissions/1749321433/](https://leetcode.com/problems/set-mismatch/submissions/1749321433/)

I could be wrong, but I think that time complexity is *O*(*N*)  and space complexity is *O*(*N*), in which *N* ~ `len(nums)`.

_Explanation source: [original post](https://leetcode.com/problems/set-mismatch/solutions/2733774/)_

```python
class Solution0645_SetMismatch:
    def findErrorNums(self, nums: list[int]) -> list[int]:

        n, a, b = len(nums), sum(nums), sum(set(nums))

        s = n*(n+1)//2

        return [a-b, s-b]
```
