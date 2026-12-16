<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1450 — Number of Students Doing Homework at a Given Time

### *Arrays, Hashing & Greedy · Array*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1450** | 🟢 Easy | Array | [`Solution1450_NumberOfStudentsDoingHomeworkAtAGivenTime.java`](./Solution1450_NumberOfStudentsDoingHomeworkAtAGivenTime.java) | [Open Problem](https://leetcode.com/problems/number-of-students-doing-homework-at-a-given-time/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two integer arrays `startTime` and `endTime` and given an integer `queryTime`.

The `ith` student started doing their homework at the time `startTime[i]` and finished it at time `endTime[i]`.

Return _the number of students_ doing their homework at time `queryTime`. More formally, return the number of students where `queryTime` lays in the interval `[startTime[i], endTime[i]]` inclusive.

**Example 1:**
    
    
    **Input:** startTime = [1,2,3], endTime = [3,2,7], queryTime = 4
    **Output:** 1
    **Explanation:** We have 3 students where:
    The first student started doing homework at time 1 and finished at time 3 and wasn't doing anything at time 4.
    The second student started doing homework at time 2 and finished at time 2 and also wasn't doing anything at time 4.
    The third student started doing homework at time 3 and finished at time 7 and was the only student doing homework at time 4.
    

**Example 2:**
    
    
    **Input:** startTime = [4], endTime = [4], queryTime = 4
    **Output:** 1
    **Explanation:** The only student was doing their homework at the queryTime.
    

**Constraints:**

  * `startTime.length == endTime.length`
  * `1 <= startTime.length <= 100`
  * `1 <= startTime[i] <= endTime[i] <= 1000`
  * `1 <= queryTime <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Easy Java Solution |100% Beginners Friendly| — [`Solution1450_NumberOfStudentsDoingHomeworkAtAGivenTime.java`](./Solution1450_NumberOfStudentsDoingHomeworkAtAGivenTime.java)

#### 📝 Explanation

**Intuition**

Imagine every student is doing homework in a time interval.
We just need to check if queryTime falls inside that interval.

**Approach**

Initialize count = 0
Loop through all students
Check:
startTime[i] ≤ queryTime ≤ endTime[i]
If true → count++
Return count

**Complexity**

Time Complexity: O(n) → we loop through array once
Space Complexity: O(1) → no extra space used

_Explanation source: [original post](https://leetcode.com/problems/number-of-students-doing-homework-at-a-given-time/solutions/7778364/)_

```java
import java.util.*;

public class Solution1450_NumberOfStudentsDoingHomeworkAtAGivenTime {
    public int busyStudent(int[] startTime, int[] endTime, int queryTime) {
        int count=0;
        for(int i=0;i<startTime.length;i++){
            if(startTime[i]<=queryTime && queryTime<=endTime[i]){
                count++;
            }
        }
        return count;
        

    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1450_NumberOfStudentsDoingHomeworkAtAGivenTimeTest.java`](../../../../../../test/java/leetcode/arrays/lc_1450_number_of_students_doing_homework_at_a_given_time/java/Solution1450_NumberOfStudentsDoingHomeworkAtAGivenTimeTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
