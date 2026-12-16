<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2446 — Determine if Two Events Have Conflict

### *Strings · Array, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2446** | 🟢 Easy | Array, String | [`Solution2446_DetermineIfTwoEventsHaveConflict_Approach1.java`](./Solution2446_DetermineIfTwoEventsHaveConflict_Approach1.java) · [`Solution2446_DetermineIfTwoEventsHaveConflict_Approach2.java`](./Solution2446_DetermineIfTwoEventsHaveConflict_Approach2.java) | [Open Problem](https://leetcode.com/problems/determine-if-two-events-have-conflict/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two arrays of strings that represent two inclusive events that happened **on the same day** , `event1` and `event2`, where:

  * `event1 = [startTime_1, endTime_1]` and
  * `event2 = [startTime_2, endTime_2]`.



Event times are valid 24 hours format in the form of `HH:MM`.

A **conflict** happens when two events have some non-empty intersection (i.e., some moment is common to both events).

Return `true` _if there is a conflict between two events. Otherwise, return_`false`.

**Example 1:**
    
    
    **Input:** event1 = ["01:15","02:00"], event2 = ["02:00","03:00"]
    **Output:** true
    **Explanation:** The two events intersect at time 2:00.
    

**Example 2:**
    
    
    **Input:** event1 = ["01:00","02:00"], event2 = ["01:20","03:00"]
    **Output:** true
    **Explanation:** The two events intersect starting from 01:20 to 02:00.
    

**Example 3:**
    
    
    **Input:** event1 = ["10:00","11:00"], event2 = ["14:00","15:00"]
    **Output:** false
    **Explanation:** The two events do not intersect.
    

**Constraints:**

  * `event1.length == event2.length == 2`
  * `event1[i].length == event2[i].length == 5`
  * `startTime_1 <= endTime_1`
  * `startTime_2 <= endTime_2`
  * All the event times follow the `HH:MM` format.

---

## ☕ Java Solutions

### 💡 Approach 1: 3 Lines Solution 🔥|100 Beats 🍏| Java🎯 — [`Solution2446_DetermineIfTwoEventsHaveConflict_Approach1.java`](./Solution2446_DetermineIfTwoEventsHaveConflict_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

Compare the start and end times of the two events to check for overlap by comparing string values.
<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:O(1)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/determine-if-two-events-have-conflict/solutions/6322220/)_

```java
import java.util.*;

public class Solution2446_DetermineIfTwoEventsHaveConflict_Approach1 {
    public boolean haveConflict(String[] event1, String[] event2) {
     int c1=event2[0].compareTo(event1[1]);
     int c2=event2[1].compareTo(event1[0]);
     return (c1<=0) && (c2>=0);
    }
}
```

### 💡 Approach 2: Simple Java ||5 ms — [`Solution2446_DetermineIfTwoEventsHaveConflict_Approach2.java`](./Solution2446_DetermineIfTwoEventsHaveConflict_Approach2.java)

#### 📝 Explanation

**Intuition**

Parse time format to some integer interval first
<!-- Describe your first thoughts on how to solve this problem. -->

**Complexity**

- Time complexity:$$O(1)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/determine-if-two-events-have-conflict/solutions/6431717/)_

```java
import java.util.*;

public class Solution2446_DetermineIfTwoEventsHaveConflict_Approach2 {
    public int f(String s){
        int res =0;
        res  = res + 60 *Integer.parseInt(s.substring(0,2));
        res+=Integer.parseInt(s.substring(3,5));
        return res;
    }
    public boolean haveConflict(String[] event1, String[] event2) {
        int e1Start = f(event1[0]); 
        int e1End = f(event1[1]); 
        int e2Start = f(event2[0]); 
        int e2End = f(event2[1]); 
        System.out.println(e1Start );
        System.out.println(e1End );
        System.out.println(e2Start );
        System.out.println(e2End );
        return e1Start <= e2End && e2Start <= e1End;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2446_DetermineIfTwoEventsHaveConflict_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_2446_determine_if_two_events_have_conflict/java/Solution2446_DetermineIfTwoEventsHaveConflict_Approach1Test.java)
- [`Solution2446_DetermineIfTwoEventsHaveConflict_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_2446_determine_if_two_events_have_conflict/java/Solution2446_DetermineIfTwoEventsHaveConflict_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
