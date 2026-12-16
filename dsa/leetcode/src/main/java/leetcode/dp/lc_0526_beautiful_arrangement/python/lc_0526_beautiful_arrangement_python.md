[← Back to Dynamic Programming](../../README.md)

# 🧩 #526 — Beautiful Arrangement (Python)

## 📖 Problem Statement

Suppose you have `n` integers labeled `1` through `n`. A permutation of those `n` integers `perm` (**1-indexed**) is considered a **beautiful arrangement** if for every `i` (`1 <= i <= n`), **either** of the following is true:

  * `perm[i]` is divisible by `i`.
  * `i` is divisible by `perm[i]`.



Given an integer `n`, return _the**number** of the **beautiful arrangements** that you can construct_.

**Example 1:**
    
    
    **Input:** n = 2
    **Output:** 2
    **Explanation:** 
    The first beautiful arrangement is [1,2]:
        - perm[1] = 1 is divisible by i = 1
        - perm[2] = 2 is divisible by i = 2
    The second beautiful arrangement is [2,1]:
        - perm[1] = 2 is divisible by i = 1
        - i = 2 is divisible by perm[2] = 1
    

**Example 2:**
    
    
    **Input:** n = 1
    **Output:** 1
    

**Constraints:**

  * `1 <= n <= 15`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0526_BeautifulArrangement_Approach1_test.py`](../../../../../../test/python/dp/lc_0526_beautiful_arrangement/Solution0526_BeautifulArrangement_Approach1_test.py) · [`Solution0526_BeautifulArrangement_Approach2_test.py`](../../../../../../test/python/dp/lc_0526_beautiful_arrangement/Solution0526_BeautifulArrangement_Approach2_test.py) · [`Solution0526_BeautifulArrangement_Approach3_test.py`](../../../../../../test/python/dp/lc_0526_beautiful_arrangement/Solution0526_BeautifulArrangement_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0526_BeautifulArrangement_Approach1.py`](./Solution0526_BeautifulArrangement_Approach1.py)

```python
class Solution0526_BeautifulArrangement_Approach1:
    def __init__(self):
        self.count = 0

    def countArrangement(self, N: int) -> int:
        nums = [i for i in range(1, N + 1)]
        self.permute(nums, 0)
        return self.count

    def permute(self, nums, l):
        if l == len(nums) - 1:
            for i in range(1, len(nums) + 1):
                if nums[i - 1] % i != 0 and i % nums[i - 1] != 0:
                    break
            else:
                self.count += 1
        for i in range(l, len(nums)):
            nums[i], nums[l] = nums[l], nums[i]
            self.permute(nums, l + 1)
            nums[i], nums[l] = nums[l], nums[i]
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0526_BeautifulArrangement_Approach2.py`](./Solution0526_BeautifulArrangement_Approach2.py)

```python
class Solution0526_BeautifulArrangement_Approach2(object):
    def countArrangement(self, N):
        """
        :type N: int
        :rtype: int
        """
        self.count = 0
        nums = [i + 1 for i in range(N)]
        self.permute(nums, 0)
        return self.count

    def permute(self, nums, l):
        if l == len(nums):
            self.count += 1
        for i in range(l, len(nums)):
            nums[i], nums[l] = nums[l], nums[i]
            if nums[l] % (l + 1) == 0 or (l + 1) % nums[l] == 0:
                self.permute(nums, l + 1)
            nums[i], nums[l] = nums[l], nums[i]
```

### 🐍 Python 3: Official Editorial #3 — [`Solution0526_BeautifulArrangement_Approach3.py`](./Solution0526_BeautifulArrangement_Approach3.py)

```python
class Solution0526_BeautifulArrangement_Approach3:
    def __init__(self):
        self.count = 0

    def countArrangement(self, N):
        visited = [False] * (N + 1)
        self.calculate(N, 1, visited)
        return self.count

    def calculate(self, N, pos, visited):
        if pos > N:
            self.count += 1
            return
        for i in range(1, N + 1):
            if not visited[i] and (pos % i == 0 or i % pos == 0):
                visited[i] = True
                self.calculate(N, pos + 1, visited)
                visited[i] = False
```
