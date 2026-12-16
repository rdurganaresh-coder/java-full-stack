[← Back to Backtracking](../../README.md)

# 🧩 #40 — Combination Sum II (Python)

## 📖 Problem Statement

Given a collection of candidate numbers (`candidates`) and a target number (`target`), find all unique combinations in `candidates` where the candidate numbers sum to `target`.

Each number in `candidates` may only be used **once** in the combination.

**Note:** The solution set must not contain duplicate combinations.

**Example 1:**
    
    
    **Input:** candidates = [10,1,2,7,6,1,5], target = 8
    **Output:** 
    [
    [1,1,6],
    [1,2,5],
    [1,7],
    [2,6]
    ]
    

**Example 2:**
    
    
    **Input:** candidates = [2,5,2,1,2], target = 5
    **Output:** 
    [
    [1,2,2],
    [5]
    ]
    

**Constraints:**

  * `1 <= candidates.length <= 100`
  * `1 <= candidates[i] <= 50`
  * `1 <= target <= 30`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0040_CombinationSumIi_Approach1_test.py`](../../../../../../test/python/backtracking/lc_0040_combination_sum_ii/Solution0040_CombinationSumIi_Approach1_test.py) · [`Solution0040_CombinationSumIi_Approach2_test.py`](../../../../../../test/python/backtracking/lc_0040_combination_sum_ii/Solution0040_CombinationSumIi_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0040_CombinationSumIi_Approach1.py`](./Solution0040_CombinationSumIi_Approach1.py)

```python
class Solution0040_CombinationSumIi_Approach1:
    def combinationSum2(
        self, candidates: List[int], target: int
    ) -> List[List[int]]:
        def backtrack(answer, temp_list, candidates, total_left, index):
            if total_left < 0:
                return
            elif total_left == 0:
                answer.append(temp_list.copy())
            else:
                for i in range(index, len(candidates)):
                    if i > index and candidates[i] == candidates[i - 1]:
                        continue
                    if total_left < candidates[i]:
                        break
                    temp_list.append(candidates[i])
                    backtrack(
                        answer,
                        temp_list,
                        candidates,
                        total_left - candidates[i],
                        i + 1,
                    )
                    temp_list.pop()

        result = []
        candidates.sort()
        backtrack(result, [], candidates, target, 0)
        return result
```

### 🐍 Python 2: NeetCode Python — [`Solution0040_CombinationSumIi_Approach2.py`](./Solution0040_CombinationSumIi_Approach2.py)

```python
class Solution0040_CombinationSumIi_Approach2:
    def combinationSum2(self, candidates: List[int], target: int) -> List[List[int]]:
        candidates.sort()

        res = []

        def backtrack(cur, pos, target):
            if target == 0:
                res.append(cur.copy())
                return
            if target <= 0:
                return

            prev = -1
            for i in range(pos, len(candidates)):
                if candidates[i] == prev:
                    continue
                cur.append(candidates[i])
                backtrack(cur, i + 1, target - candidates[i])
                cur.pop()
                prev = candidates[i]

        backtrack([], 0, target)
        return res
```
