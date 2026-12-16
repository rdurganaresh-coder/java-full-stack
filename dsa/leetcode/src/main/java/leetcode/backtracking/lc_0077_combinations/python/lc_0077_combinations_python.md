[← Back to Backtracking](../../README.md)

# 🧩 #77 — Combinations (Python)

## 📖 Problem Statement

Given two integers `n` and `k`, return _all possible combinations of_ `k` _numbers chosen from the range_ `[1, n]`.

You may return the answer in **any order**.

**Example 1:**
    
    
    **Input:** n = 4, k = 2
    **Output:** [[1,2],[1,3],[1,4],[2,3],[2,4],[3,4]]
    **Explanation:** There are 4 choose 2 = 6 total combinations.
    Note that combinations are unordered, i.e., [1,2] and [2,1] are considered to be the same combination.
    

**Example 2:**
    
    
    **Input:** n = 1, k = 1
    **Output:** [[1]]
    **Explanation:** There is 1 choose 1 = 1 total combination.
    

**Constraints:**

  * `1 <= n <= 20`
  * `1 <= k <= n`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0077_Combinations_Approach1_test.py`](../../../../../../test/python/backtracking/lc_0077_combinations/Solution0077_Combinations_Approach1_test.py) · [`Solution0077_Combinations_Approach2_test.py`](../../../../../../test/python/backtracking/lc_0077_combinations/Solution0077_Combinations_Approach2_test.py)

### 🐍 Python 1: [Backtracking🔥] | Most Easy to Understand Solution🚀 | Java, Python, C++, JavaScript — [`Solution0077_Combinations_Approach1.py`](./Solution0077_Combinations_Approach1.py)

#### 📝 Explanation

**🧠 Intuition**

We need to generate all possible combinations of size `k` from the range `1` to `n`. This is a classic **backtracking problem** where we explore every potential sequence and backtrack if we exceed the size `k`. Backtracking ensures we explore every possibility without unnecessary computations.

---

**🚀 Approach**

We use recursion to build combinations:

* Maintain a temporary list to track the current combination.
* Start from the current number and recursively try adding the next valid number.
* If the size of the list becomes `k`, we add it to the result.
* We backtrack by removing the last added element before exploring the next option.
* We use the index `num` to ensure we only consider increasing sequences, avoiding duplicates.

---

**📊 Complexity**

* **Time complexity:**
  $O(C(n, k))$
  Since we generate all combinations of `k` out of `n`, the number of combinations is **n choose k**.

* **Space complexity:**
  $O(k)$
  For the recursion stack and the current combination list.

---

**🙏 Please Upvote ⬆️ if it helped!**

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/combinations/solutions/7040589/)_

```python
class Solution0077_Combinations_Approach1:
    def combine(self, n: int, k: int) -> List[List[int]]:
        res = []

        def backtrack(start, comb):
            if len(comb) == k:
                res.append(comb[:])
                return
            for i in range(start, n + 1):
                comb.append(i)
                backtrack(i + 1, comb)
                comb.pop()

        backtrack(1, [])
        return res
```

### 🐍 Python 2: NeetCode Python — [`Solution0077_Combinations_Approach2.py`](./Solution0077_Combinations_Approach2.py)

```python
class Solution0077_Combinations_Approach2:
    def combine(self, n: int, k: int) -> List[List[int]]:
        res = []
        def helper(start, comb):
            if len(comb) == k:
                res.append(comb.copy())
                return
            for i in range(start, n+1):
                comb.append(i)
                helper(i+1, comb)
                comb.pop()
        helper(1, [])
        return res
```
