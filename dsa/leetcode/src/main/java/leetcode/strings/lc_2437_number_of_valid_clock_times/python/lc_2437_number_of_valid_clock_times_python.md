[← Back to Strings](../../README.md)

# 🧩 #2437 — Number of Valid Clock Times (Python)

## 📖 Problem Statement

You are given a string of length `5` called `time`, representing the current time on a digital clock in the format `"hh:mm"`. The **earliest** possible time is `"00:00"` and the **latest** possible time is `"23:59"`.

In the string `time`, the digits represented by the `?` symbol are **unknown** , and must be **replaced** with a digit from `0` to `9`.

Return _an integer_`answer` _, the number of valid clock times that can be created by replacing every_`?`_with a digit from_`0` _to_`9`.

**Example 1:**
    
    
    **Input:** time = "?5:00"
    **Output:** 2
    **Explanation:** We can replace the ? with either a 0 or 1, producing "05:00" or "15:00". Note that we cannot replace it with a 2, since the time "25:00" is invalid. In total, we have two choices.
    

**Example 2:**
    
    
    **Input:** time = "0?:0?"
    **Output:** 100
    **Explanation:** Each ? can be replaced by any digit from 0 to 9, so we have 100 total choices.
    

**Example 3:**
    
    
    **Input:** time = "??:??"
    **Output:** 1440
    **Explanation:** There are 24 possible choices for the hours, and 60 possible choices for the minutes. In total, we have 24 * 60 = 1440 choices.
    

**Constraints:**

  * `time` is a valid string of length `5` in the format `"hh:mm"`.
  * `"00" <= hh <= "23"`
  * `"00" <= mm <= "59"`
  * Some of the digits might be replaced with `'?'` and need to be replaced with digits from `0` to `9`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2437_NumberOfValidClockTimes_Approach1_test.py`](../../../../../../test/python/strings/lc_2437_number_of_valid_clock_times/Solution2437_NumberOfValidClockTimes_Approach1_test.py) · [`Solution2437_NumberOfValidClockTimes_Approach2_test.py`](../../../../../../test/python/strings/lc_2437_number_of_valid_clock_times/Solution2437_NumberOfValidClockTimes_Approach2_test.py)

### 🐍 Python 1: Python Elegant & Short | RegEx — [`Solution2437_NumberOfValidClockTimes_Approach1.py`](./Solution2437_NumberOfValidClockTimes_Approach1.py)

#### 📝 Explanation

**Complexity**

- Time complexity: $$O(1)$$
- Space complexity: $$O(1)$$

**RegEx version**

_Explanation source: [original post](https://leetcode.com/problems/number-of-valid-clock-times/solutions/2706332/)_

```python
class Solution2437_NumberOfValidClockTimes_Approach1:
    def countTime(self, time: str) -> int:
        pattern = time.replace('?', '.')
        return sum(
            re.fullmatch(pattern, f'{hour:02}:{minute:02}') is not None
            for hour in range(24)
            for minute in range(60)
        )
```

### 🐍 Python 2: 2437. Number of Valid Clock Times, Time complexity: O(1), Space complexity: O(1) — [`Solution2437_NumberOfValidClockTimes_Approach2.py`](./Solution2437_NumberOfValidClockTimes_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(1)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/number-of-valid-clock-times/solutions/6172029/)_

```python
class Solution2437_NumberOfValidClockTimes_Approach2:
    def countTime(self, time: str) -> int:
        hh, mm = time.split(':')
        count_possible_hours = 1
        if (hh == '??'):
            count_possible_hours = 24
        elif (hh[0] == '?' and int(hh[1]) >= 4):
            count_possible_hours = 2
        elif (hh[0] == '?' and int(hh[1]) <= 4):
            count_possible_hours = 3
        elif (int(hh[0]) <= 1 and hh[1] == '?'):
            count_possible_hours = 10
        elif (int(hh[0]) == 2 and hh[1] == '?'):
            count_possible_hours = 4

        count_possible_minutes = 1
        if (mm == '??'):
            count_possible_minutes = 60
        elif (mm[0] == '?'):
            count_possible_minutes = 6
        elif (mm[1] == '?'):
            count_possible_minutes = 10

        return count_possible_hours * count_possible_minutes
```
