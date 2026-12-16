[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2929 — Distribute Candies Among Children II (Python)

## 📖 Problem Statement

You are given two positive integers `n` and `limit`.

Return _the**total number** of ways to distribute _`n` _candies among_`3` _children such that no child gets more than_`limit` _candies._

**Example 1:**
    
    
    **Input:** n = 5, limit = 2
    **Output:** 3
    **Explanation:** There are 3 ways to distribute 5 candies such that no child gets more than 2 candies: (1, 2, 2), (2, 1, 2) and (2, 2, 1).
    

**Example 2:**
    
    
    **Input:** n = 3, limit = 3
    **Output:** 10
    **Explanation:** There are 10 ways to distribute 3 candies such that no child gets more than 3 candies: (0, 0, 3), (0, 1, 2), (0, 2, 1), (0, 3, 0), (1, 0, 2), (1, 1, 1), (1, 2, 0), (2, 0, 1), (2, 1, 0) and (3, 0, 0).
    

**Constraints:**

  * `1 <= n <= 10^6`
  * `1 <= limit <= 10^6`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2929_DistributeCandiesAmongChildrenIi_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2929_distribute_candies_among_children_ii/Solution2929_DistributeCandiesAmongChildrenIi_Approach1_test.py) · [`Solution2929_DistributeCandiesAmongChildrenIi_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2929_distribute_candies_among_children_ii/Solution2929_DistributeCandiesAmongChildrenIi_Approach2_test.py) · [`Solution2929_DistributeCandiesAmongChildrenIi_Approach3_test.py`](../../../../../../test/python/math_bits/lc_2929_distribute_candies_among_children_ii/Solution2929_DistributeCandiesAmongChildrenIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2929_DistributeCandiesAmongChildrenIi_Approach1.py`](./Solution2929_DistributeCandiesAmongChildrenIi_Approach1.py)

```python
class Solution2929_DistributeCandiesAmongChildrenIi_Approach1:
    def distributeCandies(self, n: int, limit: int) -> int:
        ans = 0
        for i in range(min(limit, n) + 1):
            if n - i > 2 * limit:
                continue
            ans += min(n - i, limit) - max(0, n - i - limit) + 1
        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2929_DistributeCandiesAmongChildrenIi_Approach2.py`](./Solution2929_DistributeCandiesAmongChildrenIi_Approach2.py)

```python
def cal(x):
    if x < 0:
        return 0
    return x * (x - 1) // 2


class Solution2929_DistributeCandiesAmongChildrenIi_Approach2:
    def distributeCandies(self, n: int, limit: int) -> int:
        return (
            cal(n + 2)
            - 3 * cal(n - limit + 1)
            + 3 * cal(n - (limit + 1) * 2 + 2)
            - cal(n - 3 * (limit + 1) + 2)
        )
```

### 🐍 Python 3: 3 objects to choose n, Inclusion-Exclusion with Manuscript|beats 100% — [`Solution2929_DistributeCandiesAmongChildrenIi_Approach3.py`](./Solution2929_DistributeCandiesAmongChildrenIi_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
No chance for brute force, since 1<=n<=10^6
Consider the the number of choices of n from 3 objects with repetition. then use inclusion-exclusion principle in set theory.
**Approach**

<!-- Describe your approach to solving the problem. -->
[Please turn on the English subtitles if necessary]

1. The desired question can be transformed into the following linear equations
$$
x_1+x_2+x_3=n\\
0\leq x_i \leq  limit  \ \forall i
$$
2. It's know that the number of integer solutions is $\frac{(n+1)(n+2)}{2}$ from the total without constraint limit:
$$
x_1+x_2+x_3=n\\
0\leq x_i\ \forall i
$$
3. Use the Inclusion-Exclusion principle to subtract the the number of the following
$$
x_1+x_2+x_3=n\\
x_i>limit\ \exist i
$$
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(1)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
**Code|0ms**

_Explanation source: [original post](https://leetcode.com/problems/distribute-candies-among-children-ii/solutions/6800021/)_

```python
class Solution2929_DistributeCandiesAmongChildrenIi_Approach3:
    def distributeCandies(self, n: int, limit: int) -> int:
        def H3(n):
            return 0 if n<0 else (n+2)*(n+1)//2
        return H3(n)-3*H3(n-limit-1)+3*H3(n-2*(limit+1))-H3(n-3*(limit+1))
```
