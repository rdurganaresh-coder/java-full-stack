[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2928 — Distribute Candies Among Children I (Python)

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

  * `1 <= n <= 50`
  * `1 <= limit <= 50`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2928_DistributeCandiesAmongChildrenI_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2928_distribute_candies_among_children_i/Solution2928_DistributeCandiesAmongChildrenI_Approach1_test.py) · [`Solution2928_DistributeCandiesAmongChildrenI_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2928_distribute_candies_among_children_i/Solution2928_DistributeCandiesAmongChildrenI_Approach2_test.py)

### 🐍 Python 1: [Maths Solution 🔥] | Beginner Friendly Explanation🚀 | Java, Python, C++, JavaScript — [`Solution2928_DistributeCandiesAmongChildrenI_Approach1.py`](./Solution2928_DistributeCandiesAmongChildrenI_Approach1.py)

#### 📝 Explanation

**💡 Intuition**

To distribute `n` candies among 3 children such that no one gets more than `limit`, we can **fix candies for the first child** and then count how many valid values the **second child** can get such that the **third child** also stays within limit.

---

**🧠 Approach**

* Loop over possible values for the **first child** from `max(0, n - 2 * limit)` to `min(n, limit)`.
* For each such fixed value, compute remaining candies `N = n - i`.
* Then find valid range of candies for the **second child** so that **third child** automatically remains in \[0, limit].
* Count all valid combinations of second and third children.

---

**⏱️ Complexity**

* **Time complexity:** $O(limit)$
* **Space complexity:** $O(1)$

---

_Explanation source: [original post](https://leetcode.com/problems/distribute-candies-among-children-i/solutions/6801630/)_

```python
class Solution2928_DistributeCandiesAmongChildrenI_Approach1:
    def distributeCandies(self, n: int, limit: int) -> int:
        min_first = max(0, n - 2 * limit)
        max_first = min(n, limit)
        ways = 0

        for i in range(min_first, max_first + 1):
            N = n - i  # Remaining candies

            min_ch2 = max(0, N - limit)
            max_ch2 = min(N, limit)

            ways += max_ch2 - min_ch2 + 1  # Count valid pairs (second, third)

        return ways
```

### 🐍 Python 2: 2928. Distribute Candies Among Children I, Time complexity: O(N^2), Space complexity: O(1) — [`Solution2928_DistributeCandiesAmongChildrenI_Approach2.py`](./Solution2928_DistributeCandiesAmongChildrenI_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(N^2)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/distribute-candies-among-children-i/solutions/6177929/)_

```python
class Solution2928_DistributeCandiesAmongChildrenI_Approach2:
    def distributeCandies(self, n, limit):
        ret_val = 0

        count_candies_1 = 0
        while (count_candies_1 <= limit):
            count_candies_2 = 0
            while (count_candies_2 <= limit):
                count_candies_3 = n - count_candies_1 - count_candies_2
                if (0 <= count_candies_3 <= limit):
                    ret_val += 1
                count_candies_2 += 1
            count_candies_1 += 1

        return ret_val
```
