<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #729 — My Calendar I

### *Trees & Tries · Array, Binary Search, Design, Segment Tree, Ordered Set*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#729** | 🟡 Medium | Array, Binary Search, Design, Segment Tree, Ordered Set | [`Solution0729_MyCalendarI_Approach1.java`](./Solution0729_MyCalendarI_Approach1.java) · [`Solution0729_MyCalendarI_Approach2.java`](./Solution0729_MyCalendarI_Approach2.java) · [`Solution0729_MyCalendarI_Approach3.java`](./Solution0729_MyCalendarI_Approach3.java) | [Open Problem](https://leetcode.com/problems/my-calendar-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are implementing a program to use as your calendar. We can add a new event if adding the event will not cause a **double booking**.

A **double booking** happens when two events have some non-empty intersection (i.e., some moment is common to both events.).

The event can be represented as a pair of integers `startTime` and `endTime` that represents a booking on the half-open interval `[startTime, endTime)`, the range of real numbers `x` such that `startTime <= x < endTime`.

Implement the `MyCalendar` class:

  * `MyCalendar()` Initializes the calendar object.
  * `boolean book(int startTime, int endTime)` Returns `true` if the event can be added to the calendar successfully without causing a **double booking**. Otherwise, return `false` and do not add the event to the calendar.



**Example 1:**
    
    
    **Input**
    ["MyCalendar", "book", "book", "book"]
    [[], [10, 20], [15, 25], [20, 30]]
    **Output**
    [null, true, false, true]
    
    **Explanation**
    MyCalendar myCalendar = new MyCalendar();
    myCalendar.book(10, 20); // return True
    myCalendar.book(15, 25); // return False, It can not be booked because time 15 is already booked by another event.
    myCalendar.book(20, 30); // return True, The event can be booked, as the first event takes every time less than 20, but not including 20.

**Constraints:**

  * `0 <= start < end <= 10^9`
  * At most `1000` calls will be made to `book`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0729_MyCalendarI_Approach1.java`](./Solution0729_MyCalendarI_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**C++ :**

**Java :-**

**Approach:**
* TreeMap is used because it sorts its keys in natural order (in Integer that order would be ascending)
* TreeMap is also used because of the higherEntry method. HigherEntry returns the next bigger key (compared to the value given, in this case, "start") from the map.
* HigherEntry() example: TreeMap: {1=One, 2=Two, 3=Three, 4=Four, 5=Five} --> The higherEntry value for 3 is 4=Four
* Important note, the map key is the end time and the value is the start time.

_Explanation source: [original post](https://leetcode.com/problems/my-calendar-i/solutions/2371717/)_

```java
import java.util.*;

public class Solution0729_MyCalendarI_Approach1 {
    public class MyCalendar {
        List<int[]> calendar;
    
        MyCalendar() {
            calendar = new ArrayList();
        }
    
        public boolean book(int start, int end) {
            for (int[] iv: calendar) {
                if (iv[0] < end && start < iv[1]) {
                    return false;
                }
            }
            calendar.add(new int[]{start, end});
            return true;
        }
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0729_MyCalendarI_Approach2.java`](./Solution0729_MyCalendarI_Approach2.java)

```java
import java.util.*;

public class Solution0729_MyCalendarI_Approach2 {
    class MyCalendar {
        TreeMap<Integer, Integer> calendar;
    
        MyCalendar() {
            calendar = new TreeMap();
        }
    
        public boolean book(int start, int end) {
            Integer prev = calendar.floorKey(start),
                    next = calendar.ceilingKey(start);
            if ((prev == null || calendar.get(prev) <= start) &&
                    (next == null || end <= next)) {
                calendar.put(start, end);
                return true;
            }
            return false;
        }
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0729_MyCalendarI_Approach3.java`](./Solution0729_MyCalendarI_Approach3.java)

```java
import java.util.*;

public class Solution0729_MyCalendarI_Approach3 {
    // Segment Tree solution
    
    class MyCalendar {
    
        public CalendarNode calendar;
    
        public MyCalendar() {
           this.calendar = new CalendarNode(-1, -1); // dummy node
        }
        
        public boolean book(int start, int end) {
           return bookHelper(this.calendar, start, end-1); // "end-1" because "end" bound is exclusive (see example 1) 
        }
    
        private boolean bookHelper(CalendarNode cur, int targetStart, int targetEnd) {
            if (targetStart > cur.end) {
                // go to the right
                if (cur.right == null) {
                    // we can insert event
                    cur.right = new CalendarNode(targetStart, targetEnd);
                    return true;
                }
                return bookHelper(cur.right, targetStart, targetEnd);
            } else if (targetEnd < cur.start) {
                // go to the left
                if (cur.left == null) {
                    // we can insert event
                    cur.left = new CalendarNode(targetStart, targetEnd);
                    return true;
                }
                return bookHelper(cur.left, targetStart, targetEnd);
            }
            return false;
        }
    }
    
    class CalendarNode {
        public int start;
        public int end;
        public CalendarNode left;
        public CalendarNode right;
    
        public CalendarNode(int start, int end) {
            this.start = start;
            this.end = end;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0729_MyCalendarI_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0729_my_calendar_i/java/Solution0729_MyCalendarI_Approach1Test.java)
- [`Solution0729_MyCalendarI_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0729_my_calendar_i/java/Solution0729_MyCalendarI_Approach2Test.java)
- [`Solution0729_MyCalendarI_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_0729_my_calendar_i/java/Solution0729_MyCalendarI_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
