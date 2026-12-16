[← Back to Backtracking](../../README.md)

# 🧩 #1980 — Find Unique Binary String (Python)

## 📖 Problem Statement

Given an array of strings `nums` containing `n` **unique** binary strings each of length `n`, return _a binary string of length_`n` _that**does not appear** in _`nums` _. If there are multiple answers, you may return**any** of them_.

**Example 1:**
    
    
    **Input:** nums = ["01","10"]
    **Output:** "11"
    **Explanation:** "11" does not appear in nums. "00" would also be correct.
    

**Example 2:**
    
    
    **Input:** nums = ["00","01"]
    **Output:** "11"
    **Explanation:** "11" does not appear in nums. "10" would also be correct.
    

**Example 3:**
    
    
    **Input:** nums = ["111","011","001"]
    **Output:** "101"
    **Explanation:** "101" does not appear in nums. "000", "010", "100", and "110" would also be correct.
    

**Constraints:**

  * `n == nums.length`
  * `1 <= n <= 16`
  * `nums[i].length == n`
  * `nums[i] `is either `'0'` or `'1'`.
  * All the strings of `nums` are **unique**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1980_FindUniqueBinaryString_Approach1_test.py`](../../../../../../test/python/backtracking/lc_1980_find_unique_binary_string/Solution1980_FindUniqueBinaryString_Approach1_test.py) · [`Solution1980_FindUniqueBinaryString_Approach2_test.py`](../../../../../../test/python/backtracking/lc_1980_find_unique_binary_string/Solution1980_FindUniqueBinaryString_Approach2_test.py) · [`Solution1980_FindUniqueBinaryString_Approach3_test.py`](../../../../../../test/python/backtracking/lc_1980_find_unique_binary_string/Solution1980_FindUniqueBinaryString_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1980_FindUniqueBinaryString_Approach1.py`](./Solution1980_FindUniqueBinaryString_Approach1.py)

```python
class Solution1980_FindUniqueBinaryString_Approach1:
    def findDifferentBinaryString(self, nums: List[str]) -> str:
        def generate(curr):
            if len(curr) == n:
                if curr not in nums:
                    return curr

                return ""

            add_zero = generate(curr + "0")
            if add_zero:
                return add_zero

            return generate(curr + "1")

        n = len(nums)
        nums = set(nums)
        return generate("")
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1980_FindUniqueBinaryString_Approach2.py`](./Solution1980_FindUniqueBinaryString_Approach2.py)

```python
class Solution1980_FindUniqueBinaryString_Approach2:
    def findDifferentBinaryString(self, nums: List[str]) -> str:
        integers = set()
        for num in nums:
            integers.add(int(num, 2))

        n = len(nums)
        for num in range(n + 1):
            if num not in integers:
                ans = bin(num)[2:]
                return "0" * (n - len(ans)) + ans

        return ""
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1980_FindUniqueBinaryString_Approach3.py`](./Solution1980_FindUniqueBinaryString_Approach3.py)

```python
class Solution1980_FindUniqueBinaryString_Approach3:
    def findDifferentBinaryString(self, nums: List[str]) -> str:
        integers = set()
        for num in nums:
            integers.add(int(num, 2))

        ans = int(nums[0], 2)
        n = len(nums)

        while ans in integers:
            ans = random.randrange(0, 2 ** n)

        s = bin(ans)[2:]
        return "0" * (n - len(s)) + s
```
