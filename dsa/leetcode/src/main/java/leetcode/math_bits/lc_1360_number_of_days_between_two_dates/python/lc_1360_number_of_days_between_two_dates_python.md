[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1360 — Number of Days Between Two Dates (Python)

## 📖 Problem Statement

Write a program to count the number of days between two dates.

The two dates are given as strings, their format is `YYYY-MM-DD` as shown in the examples.

**Example 1:**
    
    
    **Input:** date1 = "2019-06-29", date2 = "2019-06-30"
    **Output:** 1
    

**Example 2:**
    
    
    **Input:** date1 = "2020-01-15", date2 = "2019-12-31"
    **Output:** 15
    

**Constraints:**

  * The given dates are valid dates between the years `1971` and `2100`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1360_NumberOfDaysBetweenTwoDates_test.py`](../../../../../../test/python/math_bits/lc_1360_number_of_days_between_two_dates/Solution1360_NumberOfDaysBetweenTwoDates_test.py)

### 🐍 Python 1: Simple Python Solution - Beats 100% — [`Solution1360_NumberOfDaysBetweenTwoDates.py`](./Solution1360_NumberOfDaysBetweenTwoDates.py)

```python
import datetime

class Solution1360_NumberOfDaysBetweenTwoDates:
    def daysBetweenDates(self, date1: str, date2: str) -> int:
        y1, m1, d1 = map(int, date1.split('-'))
        y2, m2, d2 = map(int, date2.split('-'))
        return abs((datetime.date(y1, m1, d1) - datetime.date(y2, m2, d2)).days)
```
