[← Back to Backtracking](../../README.md)

# 🧩 #39 — Combination Sum (Python)

## 📖 Problem Statement

Given an array of **distinct** integers `candidates` and a target integer `target`, return _a list of all**unique combinations** of _`candidates` _where the chosen numbers sum to_`target` _._ You may return the combinations in **any order**.

The **same** number may be chosen from `candidates` an **unlimited number of times**. Two combinations are unique if the frequency of at least one of the chosen numbers is different.

The test cases are generated such that the number of unique combinations that sum up to `target` is less than `150` combinations for the given input.

**Example 1:**
    
    
    **Input:** candidates = [2,3,6,7], target = 7
    **Output:** [[2,2,3],[7]]
    **Explanation:**
    2 and 3 are candidates, and 2 + 2 + 3 = 7. Note that 2 can be used multiple times.
    7 is a candidate, and 7 = 7.
    These are the only two combinations.
    

**Example 2:**
    
    
    **Input:** candidates = [2,3,5], target = 8
    **Output:** [[2,2,2,2],[2,3,3],[3,5]]
    

**Example 3:**
    
    
    **Input:** candidates = [2], target = 1
    **Output:** []
    

**Constraints:**

  * `1 <= candidates.length <= 30`
  * `2 <= candidates[i] <= 40`
  * All elements of `candidates` are **distinct**.
  * `1 <= target <= 40`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0039_CombinationSum_Approach1_test.py`](../../../../../../test/python/backtracking/lc_0039_combination_sum/Solution0039_CombinationSum_Approach1_test.py) · [`Solution0039_CombinationSum_Approach2_test.py`](../../../../../../test/python/backtracking/lc_0039_combination_sum/Solution0039_CombinationSum_Approach2_test.py) · [`Solution0039_CombinationSum_Approach3_test.py`](../../../../../../test/python/backtracking/lc_0039_combination_sum/Solution0039_CombinationSum_Approach3_test.py)

### 🐍 Python 1: 【Video】Simple Solution — [`Solution0039_CombinationSum_Approach1.py`](./Solution0039_CombinationSum_Approach1.py)

#### 📝 Explanation

**Solving the Combination Sum Problem**

In this article, we’ll explore a classic problem in algorithmic problem-solving: finding all unique combinations of numbers that sum up to a target value. This is a common problem in technical interviews and dynamic programming challenges. Let’s break it down step by step.

---

**Solution Video**

**[⭐️ 39. Combination Sum video is available from here](https://youtu.be/inKd43aUqF0)**

Thank you for your support!

---

**Problem Statement**

Given an array of distinct integers `candidates` and an integer `target`, return all unique combinations of `candidates` where the chosen numbers sum up to `target`. You may use the same number multiple times. The numbers in each combination should be in non-decreasing order.

**Key Constraints**

- All numbers (including `target`) are positive integers.
- You can use each candidate number as many times as needed.
- The solution set must not contain duplicate combinations.

**Example**

**Input**

**Output**

**Approach**

This problem is best solved using **backtracking**. The idea is to explore all possible combinations of numbers and add only valid ones to the result.

**Steps**

1. Start with an empty combination and a total sum of 0.
2. For each candidate, decide whether to include it in the current combination.
3. If the current total matches the target, store the combination.
4. If the total exceeds the target, backtrack to explore other possibilities.

**Step-by-Step Execution**

Let’s walk through the process using the input `candidates = [2, 3, 6, 7]` and `target = 7`:

1. Start with an empty combination `[]` and total `0`.
2. At index 0, try adding `2`. The combination becomes `[2]` with a total of `2`.
3. Recur with `[2, 2]` (total = 4), then `[2, 2, 2]` (total = 6), and finally `[2, 2, 3]` (total = 7). Store this result.
4. Backtrack to explore other combinations, trying `3` and `7` in turn.
5. The process continues until all valid combinations are found.

**Visualization**

**Decision Tree** for `candidates = [2, 3, 6, 7]` and `target = 7`:

Valid combinations: `[2, 2, 3]`, `[7]`

**Complexity Analysis**

- **Time Complexity**: $$O(2^n)$$ in the worst case, as we explore all subsets of `candidates`.
- **Space Complexity**: $$O(t/d)$$, where `t` is the target and `d` is the smallest candidate, representing the depth of the recursion.

**Conclusion**

This backtracking approach effectively generates all valid combinations while avoiding duplicates. It’s a powerful technique that can be applied to many similar problems in combinatorics.

Feel free to leave questions or suggestions in the comments below. Happy coding!

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

_Explanation source: [original post](https://leetcode.com/problems/combination-sum/solutions/8509837/)_

```python
class Solution0039_CombinationSum_Approach1:
    def combinationSum(self, candidates: List[int], target: int) -> List[List[int]]:

        res = []

        def make_combination(idx, comb, total):
            if total == target:
                res.append(comb[:])
                return

            if total > target or idx >= len(candidates):
                return

            comb.append(candidates[idx])
            make_combination(idx, comb, total + candidates[idx])
            comb.pop()
            make_combination(idx+1, comb, total)

            return res

        return make_combination(0, [], 0)
```

### 🐍 Python 2: ✅ 🔥 0 ms Runtime Beats 100% User🔥||  Code Idea ✅ ||  Algorithm & Solving Step  ✅ || — [`Solution0039_CombinationSum_Approach2.py`](./Solution0039_CombinationSum_Approach2.py)

#### 📝 Explanation

**Intuition**

1. Given that each number can be used multiple times, we have to explore combinations with repetition.
2. To ensure unique combinations:
   - Only consider the current or later candidates in each recursive call to avoid generating duplicate sets.
   - Use a sorted array (implicitly handled by recursion) to maintain order.

---

**Algorithm**

**Steps**

1. **Sorting**:
   - Sort the `candidates` array (optional, but ensures combinations are generated in order).

2. **Backtracking Function**:
   - Define a recursive function `backtrack(remaining, combination, start)`:
     - `remaining`: The current target to be achieved.
     - `combination`: The current combination being built.
     - `start`: The index of the `candidates` array from where to consider elements (ensures no duplicates).
   - Base case:
     - If `remaining == 0`, add the `combination` to the results as it sums to the target.
     - If `remaining < 0`, return since no further combinations can be valid.
   - Recursive case:
     - For each candidate starting from `start`, try adding it to the `combination` and call `backtrack` with the updated `remaining`.

3. **Result**:
   - Collect all valid combinations and return them.

---
 Complexity :
- **Time Complexity**: \( O(2^t) \), where \( t \) is the target. This comes from the branching factor of the recursion tree.
  - Since each candidate can be used multiple times, the tree grows significantly.
- **Space Complexity**: \( O(t) \), for the recursion stack and storing combinations.

---

**Implementation**

**C++**

---

**Java**

---

**Python 3**

---

**Examples**

**Example 1**

- **Input**: `candidates = [2,3,6,7], target = 7`
- **Process**:
  - \( [2,2,3] \): Use \( 2 \) twice and \( 3 \) once.
  - \( [7] \): Use \( 7 \) directly.
- **Output**: `[[2,2,3],[7]]`

**Example 2**

- **Input**: `candidates = [2,3,5], target = 8`
- **Process**:
  - \( [2,2,2,2] \): Use \( 2 \) four times.
  - \( [2,3,3] \): Use \( 2 \) once and \( 3 \) twice.
  - \( [3,5] \): Use \( 3 \) and \( 5 \) once each.
- **Output**: `[[2,2,2,2],[2,3,3],[3,5]]`

**Example 3**

- **Input**: `candidates = [2], target = 1`
- **Output**: `[]`

_Explanation source: [original post](https://leetcode.com/problems/combination-sum/solutions/6073706/)_

```python
class Solution0039_CombinationSum_Approach2:
    def combinationSum(self, candidates: List[int], target: int) -> List[List[int]]:
        def backtrack(remaining, combination, start):
            if remaining == 0:
                result.append(list(combination))
                return
            if remaining < 0:
                return

            for i in range(start, len(candidates)):
                combination.append(candidates[i])
                backtrack(remaining - candidates[i], combination, i)
                combination.pop()

        result = []
        backtrack(target, [], 0)
        return result
```

### 🐍 Python 3: NeetCode Python — [`Solution0039_CombinationSum_Approach3.py`](./Solution0039_CombinationSum_Approach3.py)

```python
class Solution0039_CombinationSum_Approach3:
    def combinationSum(self, candidates: List[int], target: int) -> List[List[int]]:
        res = []

        def dfs(i, cur, total):
            if total == target:
                res.append(cur.copy())
                return
            if i >= len(candidates) or total > target:
                return

            cur.append(candidates[i])
            dfs(i, cur, total + candidates[i])
            cur.pop()
            dfs(i + 1, cur, total)

        dfs(0, [], 0)
        return res
```
