[← Back to Backtracking](../../README.md)

# 🧩 #78 — Subsets (Python)

## 📖 Problem Statement

Given an integer array `nums` of **unique** elements, return _all possible_ _subsets_ _(the power set)_.

The solution set **must not** contain duplicate subsets. Return the solution in **any order**.

**Example 1:**
    
    
    **Input:** nums = [1,2,3]
    **Output:** [[],[1],[2],[1,2],[3],[1,3],[2,3],[1,2,3]]
    

**Example 2:**
    
    
    **Input:** nums = [0]
    **Output:** [[],[0]]
    

**Constraints:**

  * `1 <= nums.length <= 10`
  * `-10 <= nums[i] <= 10`
  * All the numbers of `nums` are **unique**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0078_Subsets_Approach1_test.py`](../../../../../../test/python/backtracking/lc_0078_subsets/Solution0078_Subsets_Approach1_test.py) · [`Solution0078_Subsets_Approach2_test.py`](../../../../../../test/python/backtracking/lc_0078_subsets/Solution0078_Subsets_Approach2_test.py) · [`Solution0078_Subsets_Approach3_test.py`](../../../../../../test/python/backtracking/lc_0078_subsets/Solution0078_Subsets_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0078_Subsets_Approach1.py`](./Solution0078_Subsets_Approach1.py)

```python
class Solution0078_Subsets_Approach1:
    def subsets(self, nums):
        output = [[]]
        for num in nums:
            newSubsets = []
            for curr in output:
                temp = curr.copy()
                temp.append(num)
                newSubsets.append(temp)
            for curr in newSubsets:
                output.append(curr)
        return output
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0078_Subsets_Approach2.py`](./Solution0078_Subsets_Approach2.py)

```python
class Solution0078_Subsets_Approach2:
    def subsets(self, nums):
        self.output = []
        self.n = len(nums)
        self.backtrack(0, [], nums)
        return self.output

    def backtrack(self, first, curr, nums):
        # Add the current subset to the output
        self.output.append(curr[:])
        # Generate subsets starting from the current index
        for i in range(first, self.n):
            curr.append(nums[i])
            self.backtrack(i + 1, curr, nums)
            curr.pop()
```

### 🐍 Python 3: Official Editorial #3 — [`Solution0078_Subsets_Approach3.py`](./Solution0078_Subsets_Approach3.py)

```python
class Solution0078_Subsets_Approach3:
    def subsets(self, nums: List[int]) -> List[List[int]]:
        n = len(nums)
        output = []

        for i in range(2**n, 2 ** (n + 1)):
            # generate bitmask, from 0..00 to 1..11
            bitmask = bin(i)[3:]

            # append subset corresponding to that bitmask
            output.append([nums[j] for j in range(n) if bitmask[j] == "1"])

        return output
```
