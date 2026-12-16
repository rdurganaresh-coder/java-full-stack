<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #551 — Student Attendance Record I

### *Strings · String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#551** | 🟢 Easy | String | [`Solution0551_StudentAttendanceRecordI_Approach1.java`](./Solution0551_StudentAttendanceRecordI_Approach1.java) · [`Solution0551_StudentAttendanceRecordI_Approach2.java`](./Solution0551_StudentAttendanceRecordI_Approach2.java) | [Open Problem](https://leetcode.com/problems/student-attendance-record-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` representing an attendance record for a student where each character signifies whether the student was absent, late, or present on that day. The record only contains the following three characters:

  * `'A'`: Absent.
  * `'L'`: Late.
  * `'P'`: Present.



The student is eligible for an attendance award if they meet **both** of the following criteria:

  * The student was absent (`'A'`) for **strictly** fewer than 2 days **total**.
  * The student was **never** late (`'L'`) for 3 or more **consecutive** days.



Return `true` _if the student is eligible for an attendance award, or_`false` _otherwise_.

**Example 1:**
    
    
    **Input:** s = "PPALLP"
    **Output:** true
    **Explanation:** The student has fewer than 2 absences and was never late 3 or more consecutive days.
    

**Example 2:**
    
    
    **Input:** s = "PPALLL"
    **Output:** false
    **Explanation:** The student was late 3 consecutive days in the last 3 days, so is not eligible for the award.
    

**Constraints:**

  * `1 <= s.length <= 1000`
  * `s[i]` is either `'A'`, `'L'`, or `'P'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Easy And Concise Solution | Explanation💡| Beats 100%✅ — [`Solution0551_StudentAttendanceRecordI_Approach1.java`](./Solution0551_StudentAttendanceRecordI_Approach1.java)

#### 📝 Explanation

**Intuition**

We need to check if the attendance record is still eligible for a reward. A student is not eligible if:
- They have 2 or more absences `A`, or
- They have 3 consecutive lates `L`.

**Approach**

We scan the string once and keep two counters:
- `countA` – total number of 'A' seen so far.
- `countL` – current streak of consecutive 'L'.

For each character:
- If it is `A`, we increase `countA`. If `countA` becomes 2, return false.
- If it is `L`, we increase `countL`. If `countL` becomes 3, return false.
- For any other character, we reset `countL` to 0.

If we finish the scan without breaking any rule, we return true.

**Complexity**

- Time complexity:
$$O(n)$$, where $$n$$ is the length of the string, because we traverse it once.

- Space complexity:
$$O(1)$$, because we only use a few integer variables regardless of the input size.

_Explanation source: [original post](https://leetcode.com/problems/student-attendance-record-i/solutions/7333244/)_

```java
import java.util.*;

public class Solution0551_StudentAttendanceRecordI_Approach1 {
    public boolean checkRecord(String s) {
        int countA = 0, countL = 0;

        for (char ch : s.toCharArray()) {
            if (ch != 'L') countL = 0;
            if (ch == 'L') countL++;
            if (ch == 'A') countA++;
            if (countA == 2 || countL == 3) return false;
        }

        return true;
    }
}
```

### 💡 Approach 2: Beats 100% 🔥🔥 | Beginner Friendly ✅ with Explanation. 🔥🔥 — [`Solution0551_StudentAttendanceRecordI_Approach2.java`](./Solution0551_StudentAttendanceRecordI_Approach2.java)

#### 📝 Explanation

**Intuition**

The problem asks us to determine if a student is eligible for an attendance award based on their attendance record. The student can be eligible if:
1. They have fewer than 2 absences (i.e., 'A' characters in the record).
2. They are not late for 3 or more consecutive days (i.e., no sequence of three 'L' characters in a row).

We can iterate through the attendance record and keep track of the number of absences and the number of consecutive late days. If at any point either of the conditions for eligibility is violated, we can immediately return `false`. If we finish checking the entire string without violations, we return `true`.

**Approach**

1. **Iterate through the string**: We loop through the string to check each character.
2. **Track absences**: We count the number of absences ('A'). If the count exceeds 1, return `false`.
3. **Track consecutive late days**: We count consecutive 'L' characters. If we encounter 3 consecutive 'L's, return `false`.
4. **Reset consecutive lateness count**: When we encounter a 'P' (present), the late count resets to 0 because the streak of consecutive 'L's is broken.
5. **Return result**: If we have fewer than 2 absences and never have 3 consecutive late days, return `true`.

**Complexity**

- **Time complexity**: O(n), where n is the length of the attendance record string. We only make one pass through the string, performing constant-time operations in each iteration.

- **Space complexity**: O(1), as we only use a few integer variables (`absentCount` and `lateCount`) to keep track of the state and no additional space is required that scales with the input size.

**Upvote if you find helpfull**

**Upvote if you find helpfull**

**Upvote if you find helpfull**

_Explanation source: [original post](https://leetcode.com/problems/student-attendance-record-i/solutions/6251083/)_

```java
import java.util.*;

public class Solution0551_StudentAttendanceRecordI_Approach2 {
    public boolean checkRecord(String s) {
        int lateCount = 0;
        int absentCount = 0;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == 'A') {
                absentCount++;
                if (absentCount >= 2) return false;
            }
            if (c == 'L') {
                lateCount++;
                if (lateCount == 3) return false;
            } else {
                lateCount = 0;
            }
        }
        return absentCount < 2 && lateCount < 3;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0551_StudentAttendanceRecordI_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_0551_student_attendance_record_i/java/Solution0551_StudentAttendanceRecordI_Approach1Test.java)
- [`Solution0551_StudentAttendanceRecordI_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_0551_student_attendance_record_i/java/Solution0551_StudentAttendanceRecordI_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
