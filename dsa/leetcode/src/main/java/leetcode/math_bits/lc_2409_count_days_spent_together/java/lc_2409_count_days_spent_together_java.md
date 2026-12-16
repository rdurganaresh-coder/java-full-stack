<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2409 — Count Days Spent Together

### *Bit Manipulation & Math · Math, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2409** | 🟢 Easy | Math, String | [`Solution2409_CountDaysSpentTogether_Approach1.java`](./Solution2409_CountDaysSpentTogether_Approach1.java) · [`Solution2409_CountDaysSpentTogether_Approach2.java`](./Solution2409_CountDaysSpentTogether_Approach2.java) · [`Solution2409_CountDaysSpentTogether_Approach3.java`](./Solution2409_CountDaysSpentTogether_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-days-spent-together/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2409_CountDaysSpentTogether_Approach1.java`](./Solution2409_CountDaysSpentTogether_Approach1.java)

```java
import java.util.*;

public class Solution2409_CountDaysSpentTogether_Approach1 {

    public int countDaysTogether(
        String arriveAlice,
        String leaveAlice,
        String arriveBob,
        String leaveBob
    ) {
        int[] datesOfMonths = {
            31,
            28,
            31,
            30,
            31,
            30,
            31,
            31,
            30,
            31,
            30,
            31,
        };
        int[] prefixSum = new int[13];
        for (int i = 0; i < 12; i++) {
            prefixSum[i + 1] = prefixSum[i] + datesOfMonths[i];
        }

        int arriveAliceDay = calculateDayOfYear(arriveAlice, prefixSum);
        int leaveAliceDay = calculateDayOfYear(leaveAlice, prefixSum);
        int arriveBobDay = calculateDayOfYear(arriveBob, prefixSum);
        int leaveBobDay = calculateDayOfYear(leaveBob, prefixSum);
        return Math.max(
            0,
            Math.min(leaveAliceDay, leaveBobDay) -
                Math.max(arriveAliceDay, arriveBobDay) +
                1
        );
    }

    private int calculateDayOfYear(String day, int[] prefixSum) {
        int month = Integer.parseInt(day.substring(0, 2));
        int date = Integer.parseInt(day.substring(3));
        return prefixSum[month - 1] + date;
    }
}
```

### 💡 Approach 2: ✅ min(leave) - max(arrive) + 1 | Day of the Year | Pure O(1) | 3 Lines — [`Solution2409_CountDaysSpentTogether_Approach2.java`](./Solution2409_CountDaysSpentTogether_Approach2.java)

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

```java
import java.util.*;

public class Solution2409_CountDaysSpentTogether_Approach2 {
    public int countDaysTogether(String arriveAlice, String leaveAlice, String arriveBob, String leaveBob) {
        String first = arriveAlice.compareTo(arriveBob) > 0 ? arriveAlice : arriveBob;  // the later arrival: "MM-DD" strings sort like dates
        String last = leaveAlice.compareTo(leaveBob) < 0 ? leaveAlice : leaveBob;  // the earlier departure
        return Math.max(0, day(last) - day(first) + 1);
    }

    private static final int[] before = {0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30};
    static { Arrays.parallelPrefix(before, Integer::sum); }  // days in the year before each month

    private static int day(String mmdd) {  // "MM-DD" -> day of the year, 1..365
        return before[Integer.parseInt(mmdd.substring(0, 2)) - 1] + Integer.parseInt(mmdd.substring(3));
    }
}
```

### 💡 Approach 3: 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution2409_CountDaysSpentTogether_Approach3.java`](./Solution2409_CountDaysSpentTogether_Approach3.java)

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

```java
import java.util.*;

public class Solution2409_CountDaysSpentTogether_Approach3 {
    public int countDaysTogether(String arriveAlice, String leaveAlice, String arriveBob, String leaveBob) {
        int[] days = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        int aStart = toDay(arriveAlice, days);
        int aEnd = toDay(leaveAlice, days);
        int bStart = toDay(arriveBob, days);
        int bEnd = toDay(leaveBob, days);
        int start = Math.max(aStart, bStart);
        int end = Math.min(aEnd, bEnd);
        return start <= end ? end - start + 1 : 0;
    }
    private int toDay(String s, int[] days) {
        int m = (s.charAt(0) - '0') * 10 + (s.charAt(1) - '0');
        int d = (s.charAt(3) - '0') * 10 + (s.charAt(4) - '0');
        int res = d;
        for (int i = 0; i < m - 1; i++) res += days[i];
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2409_CountDaysSpentTogether_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2409_count_days_spent_together/java/Solution2409_CountDaysSpentTogether_Approach1Test.java)
- [`Solution2409_CountDaysSpentTogether_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2409_count_days_spent_together/java/Solution2409_CountDaysSpentTogether_Approach2Test.java)
- [`Solution2409_CountDaysSpentTogether_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2409_count_days_spent_together/java/Solution2409_CountDaysSpentTogether_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
