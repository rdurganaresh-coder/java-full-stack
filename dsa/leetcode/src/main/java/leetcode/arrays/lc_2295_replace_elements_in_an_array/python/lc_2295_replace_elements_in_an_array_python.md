[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2295 — Replace Elements in an Array (Python)

## 📖 Problem Statement

You are given a **0-indexed** array `nums` that consists of `n` **distinct** positive integers. Apply `m` operations to this array, where in the `i^th` operation you replace the number `operations[i][0]` with `operations[i][1]`.

It is guaranteed that in the `i^th` operation:

  * `operations[i][0]` **exists** in `nums`.
  * `operations[i][1]` does **not** exist in `nums`.



Return _the array obtained after applying all the operations_.

**Example 1:**
    
    
    **Input:** nums = [1,2,4,6], operations = [[1,3],[4,7],[6,1]]
    **Output:** [3,2,7,1]
    **Explanation:** We perform the following operations on nums:
    - Replace the number 1 with 3. nums becomes [_**3**_ ,2,4,6].
    - Replace the number 4 with 7. nums becomes [3,2,_**7**_ ,6].
    - Replace the number 6 with 1. nums becomes [3,2,7,_**1**_].
    We return the final array [3,2,7,1].
    

**Example 2:**
    
    
    **Input:** nums = [1,2], operations = [[1,3],[2,1],[3,2]]
    **Output:** [2,1]
    **Explanation:** We perform the following operations to nums:
    - Replace the number 1 with 3. nums becomes [_**3**_ ,2].
    - Replace the number 2 with 1. nums becomes [3,_**1**_].
    - Replace the number 3 with 2. nums becomes [_**2**_ ,1].
    We return the array [2,1].
    

**Constraints:**

  * `n == nums.length`
  * `m == operations.length`
  * `1 <= n, m <= 10^5`
  * All the values of `nums` are **distinct**.
  * `operations[i].length == 2`
  * `1 <= nums[i], operations[i][0], operations[i][1] <= 10^6`
  * `operations[i][0]` will exist in `nums` when applying the `i^th` operation.
  * `operations[i][1]` will not exist in `nums` when applying the `i^th` operation.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2295_ReplaceElementsInAnArray_Approach1_test.py`](../../../../../../test/python/arrays/lc_2295_replace_elements_in_an_array/Solution2295_ReplaceElementsInAnArray_Approach1_test.py) · [`Solution2295_ReplaceElementsInAnArray_Approach2_test.py`](../../../../../../test/python/arrays/lc_2295_replace_elements_in_an_array/Solution2295_ReplaceElementsInAnArray_Approach2_test.py) · [`Solution2295_ReplaceElementsInAnArray_Approach3_test.py`](../../../../../../test/python/arrays/lc_2295_replace_elements_in_an_array/Solution2295_ReplaceElementsInAnArray_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2295_ReplaceElementsInAnArray_Approach1.py`](./Solution2295_ReplaceElementsInAnArray_Approach1.py)

```python
class Solution2295_ReplaceElementsInAnArray_Approach1:
    def arrayChange(
        self, nums: list[int], operations: list[list[int]]
    ) -> list[int]:
        pos = {x: i for i, x in enumerate(nums)}

        for x, y in operations:
            index = pos[x]
            nums[index] = y
            pos.pop(x)
            pos[y] = index

        return nums
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2295_ReplaceElementsInAnArray_Approach2.py`](./Solution2295_ReplaceElementsInAnArray_Approach2.py)

```python
class Solution2295_ReplaceElementsInAnArray_Approach2:
    def arrayChange(
        self, nums: list[int], operations: list[list[int]]
    ) -> list[int]:
        trans = dict()
        for x, y in reversed(operations):
            trans[x] = trans.get(y, y)

        for i, x in enumerate(nums):
            nums[i] = trans.get(x, x)
        return nums
```

### 🐍 Python 3: ✅ Back from the Future | No Positions — [`Solution2295_ReplaceElementsInAnArray_Approach3.py`](./Solution2295_ReplaceElementsInAnArray_Approach3.py)

#### 📝 Explanation

**Follow One Number**

A replaced number stays at its place, only its value changes. So positions don't matter: for every number of  we only need to know what it finally becomes.

**What One Operation Tells Us**

An operation  says: from this moment  lives on as . So  ends as whatever  ends as.

**What do we need to use that?**
The end of . It is decided only by the operations that come after this one.

**So read those first.**
Go through the operations from the last to the first. When we reach , the end of  is already known, or nothing replaces it later and it stays .

**The answer.**
Every number of  is replaced with its final value. A number that no operation touches is not in  and stays as it is.

**Complexity**

$$O(n + m)$$ Time and $$O(m)$$ Space

_Explanation source: [original post](https://leetcode.com/problems/replace-elements-in-an-array/solutions/8641012/)_

```python
class Solution2295_ReplaceElementsInAnArray_Approach3:
    def arrayChange(self, nums: list[int], operations: list[list[int]]) -> list[int]:
        final = {}
        for old, new in reversed(operations):
            final[old] = final.get(new, new)
        return [final.get(old, old) for old in nums]
```
