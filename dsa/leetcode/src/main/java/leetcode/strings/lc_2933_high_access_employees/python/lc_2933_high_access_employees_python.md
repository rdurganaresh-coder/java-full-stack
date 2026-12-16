[← Back to Strings](../../README.md)

# 🧩 #2933 — High-Access Employees (Python)

## 📖 Problem Statement

You are given a 2D **0-indexed** array of strings, `access_times`, with size `n`. For each `i` where `0 <= i <= n - 1`, `access_times[i][0]` represents the name of an employee, and `access_times[i][1]` represents the access time of that employee. All entries in `access_times` are within the same day.

The access time is represented as **four digits** using a **24-hour** time format, for example, `"0800"` or `"2250"`.

An employee is said to be **high-access** if he has accessed the system **three or more** times within a **one-hour period**.

Times with exactly one hour of difference are **not** considered part of the same one-hour period. For example, `"0815"` and `"0915"` are not part of the same one-hour period.

Access times at the start and end of the day are **not** counted within the same one-hour period. For example, `"0005"` and `"2350"` are not part of the same one-hour period.

Return _a list that contains the names of**high-access** employees with any order you want._

**Example 1:**
    
    
    **Input:** access_times = [["a","0549"],["b","0457"],["a","0532"],["a","0621"],["b","0540"]]
    **Output:** ["a"]
    **Explanation:** "a" has three access times in the one-hour period of [05:32, 06:31] which are 05:32, 05:49, and 06:21.
    But "b" does not have more than two access times at all.
    So the answer is ["a"].

**Example 2:**
    
    
    **Input:** access_times = [["d","0002"],["c","0808"],["c","0829"],["e","0215"],["d","1508"],["d","1444"],["d","1410"],["c","0809"]]
    **Output:** ["c","d"]
    **Explanation:** "c" has three access times in the one-hour period of [08:08, 09:07] which are 08:08, 08:09, and 08:29.
    "d" has also three access times in the one-hour period of [14:10, 15:09] which are 14:10, 14:44, and 15:08.
    However, "e" has just one access time, so it can not be in the answer and the final answer is ["c","d"].

**Example 3:**
    
    
    **Input:** access_times = [["cd","1025"],["ab","1025"],["cd","1046"],["cd","1055"],["ab","1124"],["ab","1120"]]
    **Output:** ["ab","cd"]
    **Explanation:** "ab" has three access times in the one-hour period of [10:25, 11:24] which are 10:25, 11:20, and 11:24.
    "cd" has also three access times in the one-hour period of [10:25, 11:24] which are 10:25, 10:46, and 10:55.
    So the answer is ["ab","cd"].

**Constraints:**

  * `1 <= access_times.length <= 100`
  * `access_times[i].length == 2`
  * `1 <= access_times[i][0].length <= 10`
  * `access_times[i][0]` consists only of English small letters.
  * `access_times[i][1].length == 4`
  * `access_times[i][1]` is in 24-hour time format.
  * `access_times[i][1]` consists only of `'0'` to `'9'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2933_HighAccessEmployees_test.py`](../../../../../../test/python/strings/lc_2933_high_access_employees/Solution2933_HighAccessEmployees_test.py)

### 🐍 Python 1: Damn Easy Code!! Understand Approach and Apply  — [`Solution2933_HighAccessEmployees.py`](./Solution2933_HighAccessEmployees.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
If an employee accessed the system 3 or more times within 60 minutes, we want to flag that employee. Since time is in "HHMM" format, we can convert it to total minutes for easy comparison.
**Approach**

<!-- Describe your approach to solving the problem. -->
Convert Time to Minutes:

Write a helper function convertToMinutes() to convert "HHMM" string into integer minutes from midnight.

**Sort array:**

Sort the access_times list. This helps group logs by employee and also arranges the logs in chronological order.
[["a","0549"],["b","0457"],["a","0532"],["a","0621"],["b","0540"]]
Sort to:
[["a","0532"], ["a","0549"],["a","0621"],["b","0457"],["b","0540"]  ]

**Iterate Through Array:**

**For each unique employee:**

Check for 3 or more similar names. Collect all their access times and convert them to minutes.

**Sort these times.**

Use a sliding window to check if 3 or more accesses fall within 60 minutes.

Move the left pointer forward when the window exceeds 60 minutes.

If window_size >= 3, mark the employee.

Avoid Duplicates:

Skip the next count - 1 logs for the same employee to avoid reprocessing.**Means directly skipping to next different employee.**
**Complexity**

- Time complexity: O(n log n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/high-access-employees/solutions/7162333/)_

```python
from typing import List

class Solution2933_HighAccessEmployees:
    def convertToMinutes(self, timeStr: str) -> int:
        hour = int(timeStr[:2])
        minute = int(timeStr[2:])
        return hour * 60 + minute

    def findHighAccessEmployees(self, access_times: List[List[str]]) -> List[str]:
        # Sort by employee name and then by time
        access_times.sort(key=lambda x: (x[0], x[1]))

        res = []
        i = 0
        n = len(access_times)

        while i < n:
            name = access_times[i][0]
            times = []

            j = i
            # Collect all access times for current employee
            while j < n and access_times[j][0] == name:
                times.append(self.convertToMinutes(access_times[j][1]))
                j += 1

            # Sliding window to check for 3 accesses within 60 minutes
            left = 0
            found = False
            for right in range(len(times)):
                while times[right] - times[left] >= 60:
                    left += 1
                if right - left + 1 >= 3:
                    found = True
                    break

            if found:
                res.append(name)

            i = j  # Move to the next employee group

        return res
```
