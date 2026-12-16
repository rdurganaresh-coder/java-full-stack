[← Back to Strings](../../README.md)

# 🧩 #551 — Student Attendance Record I (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution0551_StudentAttendanceRecordI_test.py`](../../../../../../test/python/strings/lc_0551_student_attendance_record_i/Solution0551_StudentAttendanceRecordI_test.py)

### 🐍 Python 1: Beats 100% 🔥🔥 | Beginner Friendly ✅ with Explanation. 🔥🔥 — [`Solution0551_StudentAttendanceRecordI.py`](./Solution0551_StudentAttendanceRecordI.py)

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

```python
class Solution0551_StudentAttendanceRecordI:
    def checkRecord(self, s: str) -> bool:
        late_count = 0
        absent_count = 0

        for i in range(len(s)):
            char = s[i]
            if char == 'A':
                absent_count += 1
                if absent_count >= 2:
                    return False
            if char == 'L':
                late_count += 1
                if late_count == 3:
                    return False
            else:
                late_count = 0

        return absent_count < 2 and late_count < 3
```
