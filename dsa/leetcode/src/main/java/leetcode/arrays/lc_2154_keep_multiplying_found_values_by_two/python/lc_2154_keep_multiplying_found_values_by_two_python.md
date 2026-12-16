[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2154 — Keep Multiplying Found Values by Two (Python)

## 📖 Problem Statement

You are given an array of integers `nums`. You are also given an integer `original` which is the first number that needs to be searched for in `nums`.

You then do the following steps:

  1. If `original` is found in `nums`, **multiply** it by two (i.e., set `original = 2 * original`).
  2. Otherwise, **stop** the process.
  3. **Repeat** this process with the new number as long as you keep finding the number.



Return _the**final** value of _`original`.

**Example 1:**
    
    
    **Input:** nums = [5,3,6,1,12], original = 3
    **Output:** 24
    **Explanation:** 
    - 3 is found in nums. 3 is multiplied by 2 to obtain 6.
    - 6 is found in nums. 6 is multiplied by 2 to obtain 12.
    - 12 is found in nums. 12 is multiplied by 2 to obtain 24.
    - 24 is not found in nums. Thus, 24 is returned.
    

**Example 2:**
    
    
    **Input:** nums = [2,7,9], original = 4
    **Output:** 4
    **Explanation:**
    - 4 is not found in nums. Thus, 4 is returned.
    

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `1 <= nums[i], original <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2154_KeepMultiplyingFoundValuesByTwo_Approach1_test.py`](../../../../../../test/python/arrays/lc_2154_keep_multiplying_found_values_by_two/Solution2154_KeepMultiplyingFoundValuesByTwo_Approach1_test.py) · [`Solution2154_KeepMultiplyingFoundValuesByTwo_Approach2_test.py`](../../../../../../test/python/arrays/lc_2154_keep_multiplying_found_values_by_two/Solution2154_KeepMultiplyingFoundValuesByTwo_Approach2_test.py) · [`Solution2154_KeepMultiplyingFoundValuesByTwo_Approach3_test.py`](../../../../../../test/python/arrays/lc_2154_keep_multiplying_found_values_by_two/Solution2154_KeepMultiplyingFoundValuesByTwo_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2154_KeepMultiplyingFoundValuesByTwo_Approach1.py`](./Solution2154_KeepMultiplyingFoundValuesByTwo_Approach1.py)

```python
class Solution2154_KeepMultiplyingFoundValuesByTwo_Approach1:
    def findFinalValue(self, nums: List[int], original: int) -> int:
        nums.sort()
        for num in nums:
            if num == original:
                original *= 2
        return original
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2154_KeepMultiplyingFoundValuesByTwo_Approach2.py`](./Solution2154_KeepMultiplyingFoundValuesByTwo_Approach2.py)

```python
class Solution2154_KeepMultiplyingFoundValuesByTwo_Approach2:
    def findFinalValue(self, nums: List[int], original: int) -> int:
        s = set(nums)
        while original in s:
            original *= 2
        return original
```

### 🐍 Python 3: Bitset is good||beats 100% — [`Solution2154_KeepMultiplyingFoundValuesByTwo_Approach3.py`](./Solution2154_KeepMultiplyingFoundValuesByTwo_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Use bitset to replace the role of hashmap, easy & fast.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Declare `bitset<1001> seen=0`
2. Use a loop to record `seen[x]=1` for x in `nums`
3. Set `x=original`
4. Use a conditional loop to do

5. `x` is the answer
6. Python solution uses `set` which is fast 0ms.
7. C code uses boolean array
8. Add other approach which consider only the 2-power of multiples of `orignal`.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n+m)$ where $m=\max(nums)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(m)$
**Code|C C++ Python 0ms**

**C++ 2-power times original ||0ms**

_Explanation source: [original post](https://leetcode.com/problems/keep-multiplying-found-values-by-two/solutions/7358728/)_

```python
class Solution2154_KeepMultiplyingFoundValuesByTwo_Approach3:
    def findFinalValue(self, nums: List[int], original: int) -> int:
        seen=set(nums)
        x=original
        while x<=1000:
            if x in seen: x*=2
            else: break
        return x
```
