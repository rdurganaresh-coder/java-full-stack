[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #1176 — Diet Plan Performance (Python)

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/diet-plan-performance/)._

---

## 🐍 Python Solutions

**Python tests:** [`Solution1176_DietPlanPerformance_test.py`](../../../../../../test/python/two_pointers/lc_1176_diet_plan_performance/Solution1176_DietPlanPerformance_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1176_DietPlanPerformance.py`](./Solution1176_DietPlanPerformance.py)

```python
class Solution1176_DietPlanPerformance:
    def dietPlanPerformance(
        self, calories: List[int], k: int, lower: int, upper: int
    ) -> int:
        score = 0
        sum_calories = sum(calories[:k])
        for i in range(k, len(calories)):
            if sum_calories < lower:
                score -= 1
            elif sum_calories > upper:
                score += 1
            sum_calories += calories[i] - calories[i - k]
        if sum_calories < lower:
            score -= 1
        elif sum_calories > upper:
            score += 1
        return score
```
