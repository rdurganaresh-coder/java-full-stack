<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1904 — The Number of Full Rounds You Have Played

### *Bit Manipulation & Math · Math, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1904** | 🟡 Medium | Math, String | [`Solution1904_TheNumberOfFullRoundsYouHavePlayed.java`](./Solution1904_TheNumberOfFullRoundsYouHavePlayed.java) | [Open Problem](https://leetcode.com/problems/the-number-of-full-rounds-you-have-played/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are participating in an online chess tournament. There is a chess round that starts every `15` minutes. The first round of the day starts at `00:00`, and after every `15` minutes, a new round starts.

  * For example, the second round starts at `00:15`, the fourth round starts at `00:45`, and the seventh round starts at `01:30`.



You are given two strings `loginTime` and `logoutTime` where:

  * `loginTime` is the time you will login to the game, and
  * `logoutTime` is the time you will logout from the game.



If `logoutTime` is **earlier** than `loginTime`, this means you have played from `loginTime` to midnight and from midnight to `logoutTime`.

Return _the number of full chess rounds you have played in the tournament_.

**Note:** All the given times follow the 24-hour clock. That means the first round of the day starts at `00:00` and the last round of the day starts at `23:45`.

**Example 1:**
    
    
    **Input:** loginTime = "09:31", logoutTime = "10:14"
    **Output:** 1
    **Explanation:** You played one full round from 09:45 to 10:00.
    You did not play the full round from 09:30 to 09:45 because you logged in at 09:31 after it began.
    You did not play the full round from 10:00 to 10:15 because you logged out at 10:14 before it ended.
    

**Example 2:**
    
    
    **Input:** loginTime = "21:30", logoutTime = "03:00"
    **Output:** 22
    **Explanation:** You played 10 full rounds from 21:30 to 00:00 and 12 full rounds from 00:00 to 03:00.
    10 + 12 = 22.
    

**Constraints:**

  * `loginTime` and `logoutTime` are in the format `hh:mm`.
  * `00 <= hh <= 23`
  * `00 <= mm <= 59`
  * `loginTime` and `logoutTime` are not equal.

---

## ☕ Java Solutions

### 💡 Approach 1: Simple Math & Time Conversion Approach | O(1) Java — [`Solution1904_TheNumberOfFullRoundsYouHavePlayed.java`](./Solution1904_TheNumberOfFullRoundsYouHavePlayed.java)

#### 📝 Explanation

**Intuition**

A round is counted only if the player is logged in for the **entire 15-minute interval**. Therefore:

- Any partial interval at the beginning should not be counted, so we round the login time **up** to the next 15-minute boundary.
- Any partial interval at the end should not be counted, so we round the logout time **down** to the previous 15-minute boundary.
- If the logout time is earlier than the login time, the session crosses midnight. In that case, we add `24 × 60 = 1440` minutes to the logout time.

After adjusting the times, the number of complete rounds is simply the count of 15-minute intervals between them.

**Approach**

1. Convert both `loginTime` and `logoutTime` into total minutes from midnight.
2. If `loginTime > logoutTime`, add `1440` minutes to `logoutTime` to account for crossing midnight.
3. Round:
   - Login time up to the next 15-minute boundary using `(t1 + 14) / 15`.
   - Logout time down to the previous 15-minute boundary using `t2 / 15`.
4. Compute the difference between these two values to get the number of full rounds.
5. Return `0` if the result is negative.

**Complexity**

- **Time complexity:** `O(1)`
- **Space complexity:** `O(1)`

_Explanation source: [original post](https://leetcode.com/problems/the-number-of-full-rounds-you-have-played/solutions/8320467/)_

```java
import java.util.*;

public class Solution1904_TheNumberOfFullRoundsYouHavePlayed {
    public int numberOfRounds(String loginTime, String logoutTime) {
        int t1 = Integer.parseInt(loginTime.substring(0, 2)) * 60 + Integer.parseInt(loginTime.substring(3));
        int t2 = Integer.parseInt(logoutTime.substring(0, 2)) * 60 + Integer.parseInt(logoutTime.substring(3));

        if (t1 > t2) t2 += 1440; 

        return Math.max(0, t2 / 15 - (t1 + 14) / 15);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1904_TheNumberOfFullRoundsYouHavePlayedTest.java`](../../../../../../test/java/leetcode/math_bits/lc_1904_the_number_of_full_rounds_you_have_played/java/Solution1904_TheNumberOfFullRoundsYouHavePlayedTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
