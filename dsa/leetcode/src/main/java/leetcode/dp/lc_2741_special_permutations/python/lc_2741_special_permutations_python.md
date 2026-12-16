[← Back to Dynamic Programming](../../README.md)

# 🧩 #2741 — Special Permutations (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` containing `n` **distinct** positive integers. A permutation of `nums` is called special if:

  * For all indexes `0 <= i < n - 1`, either `nums[i] % nums[i+1] == 0` or `nums[i+1] % nums[i] == 0`.



Return  _the total number of special permutations._ As the answer could be large, return it **modulo**`10^9 + 7`.

**Example 1:**
    
    
    **Input:** nums = [2,3,6]
    **Output:** 2
    **Explanation:** [3,6,2] and [2,6,3] are the two special permutations of nums.
    

**Example 2:**
    
    
    **Input:** nums = [1,4,3]
    **Output:** 2
    **Explanation:** [3,1,4] and [4,1,3] are the two special permutations of nums.
    

**Constraints:**

  * `2 <= nums.length <= 14`
  * `1 <= nums[i] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2741_SpecialPermutations_test.py`](../../../../../../test/python/dp/lc_2741_special_permutations/Solution2741_SpecialPermutations_test.py)

### 🐍 Python 1: Easy to understand python code.  — [`Solution2741_SpecialPermutations.py`](./Solution2741_SpecialPermutations.py)

```python
class Solution2741_SpecialPermutations:
    def specialPerm(self, nums: List[int]) -> int:
        MOD = 10 ** 9 + 7
        graph = defaultdict(list)

        for i in range(len(nums)):
            for j in range(i + 1, len(nums)):
                if nums[i] % nums[j] == 0 or nums[j] % nums[i] == 0:
                    graph[i].append(j)
                    graph[j].append(i)

        n = len(nums) 
        @cache
        def dfs(curnode, visited):
            if visited == 2 ** n - 1:
                return 1

            c = 0
            for nei in graph[curnode]:
                if 1 & visited >> nei:
                    continue
                else:
                    c += dfs(nei, visited | 2 ** nei)

            return c % MOD

        c = 0
        for i in range(len(nums)):
            c += dfs(i, 2 ** i) #set the ith bit to true, as in visited

        return c % MOD
```
