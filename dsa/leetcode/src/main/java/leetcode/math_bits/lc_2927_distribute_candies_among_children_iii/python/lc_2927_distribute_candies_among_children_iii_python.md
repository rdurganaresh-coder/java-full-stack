[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2927 — Distribute Candies Among Children III (Python)

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/distribute-candies-among-children-iii/)._

---

## 🐍 Python Solutions

**Python tests:** [`Solution2927_DistributeCandiesAmongChildrenIii_test.py`](../../../../../../test/python/math_bits/lc_2927_distribute_candies_among_children_iii/Solution2927_DistributeCandiesAmongChildrenIii_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2927_DistributeCandiesAmongChildrenIii.py`](./Solution2927_DistributeCandiesAmongChildrenIii.py)

```python
def cal(x):
    if x < 0:
        return 0
    return x * (x - 1) // 2


class Solution2927_DistributeCandiesAmongChildrenIii:
    def distributeCandies(self, n: int, limit: int) -> int:
        return (
            cal(n + 2)
            - 3 * cal(n - limit + 1)
            + 3 * cal(n - (limit + 1) * 2 + 2)
            - cal(n - 3 * (limit + 1) + 2)
        )
```
