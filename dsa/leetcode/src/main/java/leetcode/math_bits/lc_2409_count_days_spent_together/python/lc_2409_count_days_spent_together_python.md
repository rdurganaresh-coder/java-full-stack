[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2409 — Count Days Spent Together (Python)

## 📖 Problem Statement

Alice and Bob are traveling to Rome for separate business meetings.

You are given 4 strings `arriveAlice`, `leaveAlice`, `arriveBob`, and `leaveBob`. Alice will be in the city from the dates `arriveAlice` to `leaveAlice` (**inclusive**), while Bob will be in the city from the dates `arriveBob` to `leaveBob` (**inclusive**). Each will be a 5-character string in the format `"MM-DD"`, corresponding to the month and day of the date.

Return _the total number of days that Alice and Bob are in Rome together._

You can assume that all dates occur in the **same** calendar year, which is **not** a leap year. Note that the number of days per month can be represented as: `[31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31]`.

**Example 1:**
    
    
    **Input:** arriveAlice = "08-15", leaveAlice = "08-18", arriveBob = "08-16", leaveBob = "08-19"
    **Output:** 3
    **Explanation:** Alice will be in Rome from August 15 to August 18. Bob will be in Rome from August 16 to August 19. They are both in Rome together on August 16th, 17th, and 18th, so the answer is 3.
    

**Example 2:**
    
    
    **Input:** arriveAlice = "10-01", leaveAlice = "10-31", arriveBob = "11-01", leaveBob = "12-31"
    **Output:** 0
    **Explanation:** There is no day when Alice and Bob are in Rome together, so we return 0.
    

**Constraints:**

  * All dates are provided in the format `"MM-DD"`.
  * Alice and Bob's arrival dates are **earlier than or equal to** their leaving dates.
  * The given dates are valid dates of a **non-leap** year.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2409_CountDaysSpentTogether_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2409_count_days_spent_together/Solution2409_CountDaysSpentTogether_Approach1_test.py) · [`Solution2409_CountDaysSpentTogether_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2409_count_days_spent_together/Solution2409_CountDaysSpentTogether_Approach2_test.py) · [`Solution2409_CountDaysSpentTogether_Approach3_test.py`](../../../../../../test/python/math_bits/lc_2409_count_days_spent_together/Solution2409_CountDaysSpentTogether_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2409_CountDaysSpentTogether_Approach1.py`](./Solution2409_CountDaysSpentTogether_Approach1.py)

```python
class Solution2409_CountDaysSpentTogether_Approach1:
    def countDaysTogether(
        self, arriveAlice: str, leaveAlice: str, arriveBob: str, leaveBob: str
    ) -> int:
        datesOfMonths = [31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31]
        prefixSum = [0]
        for date in datesOfMonths:
            prefixSum.append(prefixSum[-1] + date)

        arriveAliceDay = self.calculateDayOfYear(arriveAlice, prefixSum)
        leaveAliceDay = self.calculateDayOfYear(leaveAlice, prefixSum)
        arriveBobDay = self.calculateDayOfYear(arriveBob, prefixSum)
        leaveBobDay = self.calculateDayOfYear(leaveBob, prefixSum)
        return max(
            0,
            min(leaveAliceDay, leaveBobDay)
            - max(arriveAliceDay, arriveBobDay)
            + 1,
        )

    def calculateDayOfYear(self, day: str, prefixSum: List[int]) -> int:
        month = int(day[:2])
        date = int(day[3:])
        return prefixSum[month - 1] + date
```

### 🐍 Python 2: ✅ min(leave) - max(arrive) + 1 | Day of the Year | Pure O(1) | 3 Lines — [`Solution2409_CountDaysSpentTogether_Approach2.py`](./Solution2409_CountDaysSpentTogether_Approach2.py)

#### 📝 Explanation

**Intuition**

Alice and Bob are together from the **later arrival** to the **earlier departure**. Call them  and :

Turn both dates into days of the year (1-365), and the answer is just . If , they never meet, and the answer is .

**Approach: Day of the Year | O(1)**

- **Pick the dates as strings.** Zero-padded  strings sort like dates, so  and  find  and  before any parsing.
- **Day of the year = days in the earlier months + the day of the month.**  is the running sum of the month lengths, , so . December's length is never needed.
- **No overlap gives ≤ 0**, and  makes it . In Example 2,  is day 305 and  is day 304: .

**Complexity:**
- Time: $O(1)$: two string comparisons and two table lookups.
- Space: $O(1)$: a table of 12 numbers.

_Explanation source: [original post](https://leetcode.com/problems/count-days-spent-together/solutions/8585719/)_

```python
class Solution2409_CountDaysSpentTogether_Approach2:
    def countDaysTogether(self, arriveAlice: str, leaveAlice: str, arriveBob: str, leaveBob: str) -> int:
        before = [0, *accumulate([31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30])]  # days in the year before each month
        day = lambda mmdd: before[int(mmdd[:2]) - 1] + int(mmdd[3:])  # "MM-DD" -> day of the year, 1..365
        return max(0, day(min(leaveAlice, leaveBob)) - day(max(arriveAlice, arriveBob)) + 1)  # "MM-DD" strings sort like dates
```

### 🐍 Python 3: 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution2409_CountDaysSpentTogether_Approach3.py`](./Solution2409_CountDaysSpentTogether_Approach3.py)

#### 📝 Explanation

---

**Approach**

1. Store the number of days in each month.
2. Convert all four dates into day numbers by adding the days of previous months.
3. Find the overlap:
   - Start = maximum of both arrival dates.
   - End = minimum of both leaving dates.
4. If `start <= end`, return `end - start + 1`. Otherwise, return `0`.

---

_Explanation source: [original post](https://leetcode.com/problems/count-days-spent-together/solutions/8585813/)_

```python
class Solution2409_CountDaysSpentTogether_Approach3:
    def countDaysTogether(self, arriveAlice: str, leaveAlice: str, arriveBob: str, leaveBob: str) -> int:
        days = [31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31]
        def toDay(s):
            m = (ord(s[0]) - 48) * 10 + (ord(s[1]) - 48)
            d = (ord(s[3]) - 48) * 10 + (ord(s[4]) - 48)
            res = d
            for i in range(m - 1):
                res += days[i]
            return res
        aStart, aEnd = toDay(arriveAlice), toDay(leaveAlice)
        bStart, bEnd = toDay(arriveBob), toDay(leaveBob)
        start = max(aStart, bStart)
        end = min(aEnd, bEnd)
        return end - start + 1 if start <= end else 0
```
