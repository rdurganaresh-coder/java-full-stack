<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #731 — My Calendar II

### *Trees & Tries · Array, Binary Search, Design, Segment Tree, Prefix Sum, Ordered Set*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#731** | 🟡 Medium | Array, Binary Search, Design, Segment Tree, Prefix Sum, Ordered Set | [`Solution0731_MyCalendarIi_Approach1.java`](./Solution0731_MyCalendarIi_Approach1.java) · [`Solution0731_MyCalendarIi_Approach2.java`](./Solution0731_MyCalendarIi_Approach2.java) · [`Solution0731_MyCalendarIi_Approach3.java`](./Solution0731_MyCalendarIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/my-calendar-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are implementing a program to use as your calendar. We can add a new event if adding the event will not cause a **triple booking**.

A **triple booking** happens when three events have some non-empty intersection (i.e., some moment is common to all the three events.).

The event can be represented as a pair of integers `startTime` and `endTime` that represents a booking on the half-open interval `[startTime, endTime)`, the range of real numbers `x` such that `startTime <= x < endTime`.

Implement the `MyCalendarTwo` class:

  * `MyCalendarTwo()` Initializes the calendar object.
  * `boolean book(int startTime, int endTime)` Returns `true` if the event can be added to the calendar successfully without causing a **triple booking**. Otherwise, return `false` and do not add the event to the calendar.



**Example 1:**
    
    
    **Input**
    ["MyCalendarTwo", "book", "book", "book", "book", "book", "book"]
    [[], [10, 20], [50, 60], [10, 40], [5, 15], [5, 10], [25, 55]]
    **Output**
    [null, true, true, true, false, true, true]
    
    **Explanation**
    MyCalendarTwo myCalendarTwo = new MyCalendarTwo();
    myCalendarTwo.book(10, 20); // return True, The event can be booked. 
    myCalendarTwo.book(50, 60); // return True, The event can be booked. 
    myCalendarTwo.book(10, 40); // return True, The event can be double booked. 
    myCalendarTwo.book(5, 15);  // return False, The event cannot be booked, because it would result in a triple booking.
    myCalendarTwo.book(5, 10); // return True, The event can be booked, as it does not use time 10 which is already double booked.
    myCalendarTwo.book(25, 55); // return True, The event can be booked, as the time in [25, 40) will be double booked with the third event, the time [40, 50) will be single booked, and the time [50, 55) will be double booked with the second event.
    

**Constraints:**

  * `0 <= start < end <= 10^9`
  * At most `1000` calls will be made to `book`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0731_MyCalendarIi_Approach1.java`](./Solution0731_MyCalendarIi_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**youtube solution https://youtu.be/IUkVpz8L0NA**

**Intuition & Approach**

**what is overlapped event** ?
**event1 => [10, 20],  event2 = [15, 17]** {start and end time tuple}
they are overlapping if

max(start1, start2) < min(end1, end2) ==> max(10, 15) = > 15

max(10, 15) = > 15, min(20, 17) = 17 ==> 15<17 ==> **so its overlapped**

**ok next?**
in our case an event can be booked if its **having only upto  double overlap**
lets say we have already booked event = [10 20]

so a new event = > [15, 25] can be booked event though they are overlapping.

so our successful bookings = {[10, 20], [15, 25]}

lets say **new event** = [8, 18] comes then what will happen?

here is an overlap ==> with already overlapped event ==> **triple overlap is not allowed** ==> so it would a false.

**then how would you handle this in code?**
not a problem bro, we can have two list one with only overlapped part of event and one with all bookings.

**explain with aboive example please??**
sure, we will keep like this

overlapBoolings = only overlapped start and end would be kept.

like in above case [10, 20], [15, 25] ==> [15, 20]** (max of start, min of end)**

so our both list would look like this

overlapBooking = **{[15, 20]}**
bookings = **{[10, 20], [15, 25]}**

now suppose our new even comes **new event** = [8, 18], we will first check is there any over lap with overLapBooking events.

lets check ==> [15, 20] and [8, 18]

use this **max(start1, start2) < min(end1, end2)**
         => max(15, 8) < min(20, 18) = > 15<18 ==> true condition
         => so we can not book it , return **false** bro
**so what if there was no overlap with any event in this list**

that means we are going good, before adding this event we would check in bookingList also that is there some new overlap making , so that we can add it to **overLapList**

**what , please explain with example**

sure, intially we have
overlapBooking = **{[15, 20]}**
bookings = **{[10, 20], [15, 25]}**

lets say we got **new event** = [8, 14], we checked in overlapList there was not overlap ==>

now we will check in bookingList is there some overlap

so there is an overlap with [10, 20] for [8, 14]
==> overlapped portation ==> **max(10, 8), min(14, 20)** => [10, 14]

we will add this [10, 14] to overlapBookings..

next we will add the event [10, 14] to booking list , now they will look like below

overlapBooking = **{[10, 14],[15, 20]}**
bookings = **{[10, 20], [8, 14] [15, 25]}**
return true.

_Explanation source: [original post](https://leetcode.com/problems/my-calendar-ii/solutions/5838400/)_

```java
import java.util.*;

public class Solution0731_MyCalendarIi_Approach1 {
    class MyCalendarTwo {
    
        private List<int[]> bookings;
        private List<int[]> overlapBookings;
    
        // Return true if the booking [start1, end1) & [start2, end2) overlaps.
        private boolean doesOverlap(int start1, int end1, int start2, int end2) {
            return Math.max(start1, start2) < Math.min(end1, end2);
        }
    
        // Return overlapping booking between [start1, end1) & [start2, end2).
        private int[] getOverlapped(int start1, int end1, int start2, int end2) {
            return new int[] { Math.max(start1, start2), Math.min(end1, end2) };
        }
    
        public MyCalendarTwo() {
            bookings = new ArrayList<>();
            overlapBookings = new ArrayList<>();
        }
    
        public boolean book(int start, int end) {
            // Returns false if the new booking has an overlap
            // with the existing double-booked bookings.
            for (int[] booking : overlapBookings) {
                if (doesOverlap(booking[0], booking[1], start, end)) {
                    return false;
                }
            }
    
            // Add the double overlapping bookings if any with the new booking.
            for (int[] booking : bookings) {
                if (doesOverlap(booking[0], booking[1], start, end)) {
                    overlapBookings.add(
                        getOverlapped(booking[0], booking[1], start, end)
                    );
                }
            }
    
            // Add the new booking to the list of bookings.
            bookings.add(new int[] { start, end });
            return true;
        }
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0731_MyCalendarIi_Approach2.java`](./Solution0731_MyCalendarIi_Approach2.java)

```java
import java.util.*;

public class Solution0731_MyCalendarIi_Approach2 {
    class MyCalendarTwo {
    
        private TreeMap<Integer, Integer> bookingCount;
        private int maxOverlappedBooking;
    
        public MyCalendarTwo() {
            bookingCount = new TreeMap<>();
            maxOverlappedBooking = 2;
        }
    
        public boolean book(int start, int end) {
            // Increase the booking count at 'start' and decrease at 'end'.
            bookingCount.put(start, bookingCount.getOrDefault(start, 0) + 1);
            bookingCount.put(end, bookingCount.getOrDefault(end, 0) - 1);
    
            int overlappedBooking = 0;
    
            // Calculate the prefix sum of bookings.
            for (Map.Entry<Integer, Integer> entry : bookingCount.entrySet()) {
                overlappedBooking += entry.getValue();
    
                // If the number of overlaps exceeds the allowed limit, rollback and
                // return false.
                if (overlappedBooking > maxOverlappedBooking) {
                    // Rollback changes.
                    bookingCount.put(start, bookingCount.get(start) - 1);
                    bookingCount.put(end, bookingCount.get(end) + 1);
    
                    // Clean up if the count becomes zero to maintain the map clean.
                    if (bookingCount.get(start) == 0) {
                        bookingCount.remove(start);
                    }
    
                    return false;
                }
            }
    
            return true;
        }
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0731_MyCalendarIi_Approach3.java`](./Solution0731_MyCalendarIi_Approach3.java)

```java
import java.util.*;

public class Solution0731_MyCalendarIi_Approach3 {
    class MyCalendarTwo {
    
        List<int[]> non_overlapping;
        List<int[]> overlapping;
      
        public MyCalendarTwo() {
            non_overlapping = new ArrayList<>();
            overlapping = new ArrayList<>();
        }
        
        public boolean book(int start, int end) {
            for(int[] arr: overlapping){
                int s = arr[0], e = arr[1];
                if(start < e && end > s){
                    return false;
                }
            }
    
            for(int[] arr: non_overlapping){
                int s = arr[0], e = arr[1];
                if(start < e && end > s){
                    overlapping.add(new int[]{Math.max(start, s), Math.min(end, e)});
                }
            }
            non_overlapping.add(new int[]{start, end});
            return true;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0731_MyCalendarIi_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0731_my_calendar_ii/java/Solution0731_MyCalendarIi_Approach1Test.java)
- [`Solution0731_MyCalendarIi_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0731_my_calendar_ii/java/Solution0731_MyCalendarIi_Approach2Test.java)
- [`Solution0731_MyCalendarIi_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_0731_my_calendar_ii/java/Solution0731_MyCalendarIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
