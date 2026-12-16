[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2206 — Divide Array Into Equal Pairs (Python)

## 📖 Problem Statement

You are given an integer array `nums` consisting of `2 * n` integers.

You need to divide `nums` into `n` pairs such that:

  * Each element belongs to **exactly one** pair.
  * The elements present in a pair are **equal**.



Return `true` _if nums can be divided into_ `n` _pairs, otherwise return_ `false`.

**Example 1:**
    
    
    **Input:** nums = [3,2,3,2,2,2]
    **Output:** true
    **Explanation:** 
    There are 6 elements in nums, so they should be divided into 6 / 2 = 3 pairs.
    If nums is divided into the pairs (2, 2), (3, 3), and (2, 2), it will satisfy all the conditions.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3,4]
    **Output:** false
    **Explanation:** 
    There is no way to divide nums into 4 / 2 = 2 pairs such that the pairs satisfy every condition.
    

**Constraints:**

  * `nums.length == 2 * n`
  * `1 <= n <= 500`
  * `1 <= nums[i] <= 500`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2206_DivideArrayIntoEqualPairs_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2206_divide_array_into_equal_pairs/Solution2206_DivideArrayIntoEqualPairs_Approach1_test.py) · [`Solution2206_DivideArrayIntoEqualPairs_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2206_divide_array_into_equal_pairs/Solution2206_DivideArrayIntoEqualPairs_Approach2_test.py) · [`Solution2206_DivideArrayIntoEqualPairs_Approach3_test.py`](../../../../../../test/python/math_bits/lc_2206_divide_array_into_equal_pairs/Solution2206_DivideArrayIntoEqualPairs_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2206_DivideArrayIntoEqualPairs_Approach1.py`](./Solution2206_DivideArrayIntoEqualPairs_Approach1.py)

```python
class Solution2206_DivideArrayIntoEqualPairs_Approach1:
    def divideArray(self, nums: List[int]) -> bool:
        # Sort array to group equal elements together
        nums.sort()
        # Check consecutive pairs in sorted array
        return all(nums[i] == nums[i + 1] for i in range(0, len(nums), 2))
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2206_DivideArrayIntoEqualPairs_Approach2.py`](./Solution2206_DivideArrayIntoEqualPairs_Approach2.py)

```python
class Solution2206_DivideArrayIntoEqualPairs_Approach2:
    def divideArray(self, nums: List[int]) -> bool:
        # Count frequency of each number using Counter
        frequency = Counter(nums)

        # Check if each number appears even number of times
        return all(count % 2 == 0 for count in frequency.values())
```

### 🐍 Python 3: Official Editorial #3 — [`Solution2206_DivideArrayIntoEqualPairs_Approach3.py`](./Solution2206_DivideArrayIntoEqualPairs_Approach3.py)

```python
class Solution2206_DivideArrayIntoEqualPairs_Approach3:
    def divideArray(self, nums: List[int]) -> bool:
        # Find maximum value in array
        max_num = max(nums)

        # Toggle pair status for each number
        needs_pair = [False] * (max_num + 1)
        for num in nums:
            needs_pair[num] = not needs_pair[num]

        # Check if any number remains unpaired
        return not any(needs_pair[num] for num in nums)
```
