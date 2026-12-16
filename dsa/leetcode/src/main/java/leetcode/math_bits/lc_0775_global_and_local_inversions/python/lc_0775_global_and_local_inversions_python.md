[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #775 — Global and Local Inversions (Python)

## 📖 Problem Statement

You are given an integer array `nums` of length `n` which represents a permutation of all the integers in the range `[0, n - 1]`.

The number of **global inversions** is the number of the different pairs `(i, j)` where:

  * `0 <= i < j < n`
  * `nums[i] > nums[j]`



The number of **local inversions** is the number of indices `i` where:

  * `0 <= i < n - 1`
  * `nums[i] > nums[i + 1]`



Return `true` _if the number of**global inversions** is equal to the number of **local inversions**_.

**Example 1:**
    
    
    **Input:** nums = [1,0,2]
    **Output:** true
    **Explanation:** There is 1 global inversion and 1 local inversion.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,0]
    **Output:** false
    **Explanation:** There are 2 global inversions and 1 local inversion.
    

**Constraints:**

  * `n == nums.length`
  * `1 <= n <= 10^5`
  * `0 <= nums[i] < n`
  * All the integers of `nums` are **unique**.
  * `nums` is a permutation of all the numbers in the range `[0, n - 1]`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0775_GlobalAndLocalInversions_Approach1_test.py`](../../../../../../test/python/math_bits/lc_0775_global_and_local_inversions/Solution0775_GlobalAndLocalInversions_Approach1_test.py) · [`Solution0775_GlobalAndLocalInversions_Approach2_test.py`](../../../../../../test/python/math_bits/lc_0775_global_and_local_inversions/Solution0775_GlobalAndLocalInversions_Approach2_test.py)

### 🐍 Python 1: Trust your second intuition (Very easy) — [`Solution0775_GlobalAndLocalInversions_Approach1.py`](./Solution0775_GlobalAndLocalInversions_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Let's be honest, your first intuition was to find the number of global inversion and find the number of local inversions and do as the problem says. Maybe we can even optimize it a bit by custom merging while counting the inversions.

When you think on it for a while, you realise that local inversion are nothing but elements placed 1 position away from their ideal position.
**Ideal position being the index equal to the element itself**

Here is a hint before you look at the solution:

> All local inversions are global inversions

**Approach**

<!-- Describe your approach to solving the problem. -->
That's the gist of the problem, now we need to just calculate the number of global inversions that are not local inversion.

Let's think about it for a second.

**When are global inversions not local inversion ???**
> A global inversion is not a local inversion when the current element is more than 1 position away from its ideal position

- We iterate through the array
- If we find global inversion that is not local we return false
- If all elememts satisfy our condition we return true

**Complexity**

- Time complexity: $$O(n)$$

<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/global-and-local-inversions/solutions/6723003/)_

```python
class Solution0775_GlobalAndLocalInversions_Approach1:
    def isIdealPermutation(self, nums: List[int]) -> bool:
        for i in range(len(nums)):
            if(nums[i]==i or nums[i]-1==i or nums[i]+1==i):
                continue
            else:
                return False
        return True
```

### 🐍 Python 2: ✅ One Line Solution — [`Solution0775_GlobalAndLocalInversions_Approach2.py`](./Solution0775_GlobalAndLocalInversions_Approach2.py)

```python
class Solution0775_GlobalAndLocalInversions_Approach2:
    def isIdealPermutation(self, a: List[int]) -> bool:
        return all(i-2<v<i+2 for i,v in enumerate(a))
```
