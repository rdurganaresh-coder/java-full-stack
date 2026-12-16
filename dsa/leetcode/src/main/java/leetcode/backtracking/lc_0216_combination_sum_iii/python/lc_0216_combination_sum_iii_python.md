[← Back to Backtracking](../../README.md)

# 🧩 #216 — Combination Sum III (Python)

## 📖 Problem Statement

Find all valid combinations of `k` numbers that sum up to `n` such that the following conditions are true:

  * Only numbers `1` through `9` are used.
  * Each number is used **at most once**.



Return _a list of all possible valid combinations_. The list must not contain the same combination twice, and the combinations may be returned in any order.

**Example 1:**
    
    
    **Input:** k = 3, n = 7
    **Output:** [[1,2,4]]
    **Explanation:**
    1 + 2 + 4 = 7
    There are no other valid combinations.

**Example 2:**
    
    
    **Input:** k = 3, n = 9
    **Output:** [[1,2,6],[1,3,5],[2,3,4]]
    **Explanation:**
    1 + 2 + 6 = 9
    1 + 3 + 5 = 9
    2 + 3 + 4 = 9
    There are no other valid combinations.
    

**Example 3:**
    
    
    **Input:** k = 4, n = 1
    **Output:** []
    **Explanation:** There are no valid combinations.
    Using 4 different numbers in the range [1,9], the smallest sum we can get is 1+2+3+4 = 10 and since 10 > 1, there are no valid combination.
    

**Constraints:**

  * `2 <= k <= 9`
  * `1 <= n <= 60`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0216_CombinationSumIii_test.py`](../../../../../../test/python/backtracking/lc_0216_combination_sum_iii/Solution0216_CombinationSumIii_test.py)

### 🐍 Python 1: [Beats 100% 🔥] | Easy Backtracking Solution 🚀| Java, Python, C++, JavaScript — [`Solution0216_CombinationSumIii.py`](./Solution0216_CombinationSumIii.py)

#### 📝 Explanation

**💡 Intuition**

We need to find all combinations of `k` numbers (from 1 to 9) that sum up to `n`. Since the values are limited (1 to 9), we can afford to use backtracking to try all possible combinations. We just need to be careful to not reuse the same number and to prune the recursion early if the sum exceeds `n`.

**🚀 Approach**

* Start from number 1 and go up to 9.
* Use a backtracking function that tries all combinations by picking the next unused number.
* If the sum becomes equal to the target and exactly `k` elements are used, we store the combination.
* If the sum exceeds the target or we use more than `k` numbers, we stop exploring that path.
* Always move forward (i+1) in recursion to avoid reuse and maintain ascending order.

**⏱️ Complexity**

* Time complexity:
  $O(C(9, k))$
  Since we explore combinations of k elements from 9 total numbers.

* Space complexity:
  $O(k)$ for the recursion stack and current combination.

---

**🙏 Please Upvote ⬆️ if it helped!**

---

**✅ Code**

---

_Explanation source: [original post](https://leetcode.com/problems/combination-sum-iii/solutions/7044880/)_

```python
class Solution0216_CombinationSumIii:
    def combinationSum3(self, k: int, n: int) -> List[List[int]]:
        res = []
        def backtrack(start, path, target, k):
            if target == 0 and k == 0:
                res.append(path[:])
                return
            for i in range(start, 10):
                if i > target or k <= 0:
                    break
                path.append(i)
                backtrack(i+1, path, target - i, k - 1)
                path.pop()
        backtrack(1, [], n, k)
        return res
```
