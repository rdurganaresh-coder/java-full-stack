<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #2276 — Count Integers in Intervals

### *Trees & Tries · Design, Segment Tree, Ordered Set*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2276** | 🔴 Hard | Design, Segment Tree, Ordered Set | [`Solution2276_CountIntegersInIntervals.java`](./Solution2276_CountIntegersInIntervals.java) | [Open Problem](https://leetcode.com/problems/count-integers-in-intervals/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an **empty** set of intervals, implement a data structure that can:

  * **Add** an interval to the set of intervals.
  * **Count** the number of integers that are present in **at least one** interval.



Implement the `CountIntervals` class:

  * `CountIntervals()` Initializes the object with an empty set of intervals.
  * `void add(int left, int right)` Adds the interval `[left, right]` to the set of intervals.
  * `int count()` Returns the number of integers that are present in **at least one** interval.



**Note** that an interval `[left, right]` denotes all the integers `x` where `left <= x <= right`.

**Example 1:**
    
    
    **Input**
    ["CountIntervals", "add", "add", "count", "add", "count"]
    [[], [2, 3], [7, 10], [], [5, 8], []]
    **Output**
    [null, null, null, 6, null, 8]
    
    **Explanation**
    CountIntervals countIntervals = new CountIntervals(); // initialize the object with an empty set of intervals. 
    countIntervals.add(2, 3);  // add [2, 3] to the set of intervals.
    countIntervals.add(7, 10); // add [7, 10] to the set of intervals.
    countIntervals.count();    // return 6
                               // the integers 2 and 3 are present in the interval [2, 3].
                               // the integers 7, 8, 9, and 10 are present in the interval [7, 10].
    countIntervals.add(5, 8);  // add [5, 8] to the set of intervals.
    countIntervals.count();    // return 8
                               // the integers 2 and 3 are present in the interval [2, 3].
                               // the integers 5 and 6 are present in the interval [5, 8].
                               // the integers 7 and 8 are present in the intervals [5, 8] and [7, 10].
                               // the integers 9 and 10 are present in the interval [7, 10].
    

**Constraints:**

  * `1 <= left <= right <= 10^9`
  * At most `10^5` calls **in total** will be made to `add` and `count`.
  * At least **one** call will be made to `count`.

---

## ☕ Java Solutions

### 💡 Approach 1: Easy Java Solution Using TreeMap & Merging Overlapping Intervals || Beats 89% || — [`Solution2276_CountIntegersInIntervals.java`](./Solution2276_CountIntegersInIntervals.java)

#### 📝 Explanation

**Approach**

Use a TreeMap<> where:

Key = left boundary (left) of an interval.
Value = right boundary (right) of an interval.
This allows efficient range merging by checking the nearest overlapping intervals in O(log N), where N is the number of stored intervals.

Implementation Steps
Use a TreeMap<Integer, Integer> to store intervals:
The key represents the left boundary.
The value represents the right boundary.

add(left, right) Merging Logic:
Find the first overlapping interval using floorEntry(right).
Find the next overlapping interval using higherEntry(left).
Merge all overlapping intervals into a new one.
Remove old intervals from the TreeMap and insert the merged interval.

count() Implementation:
Maintain a total count of covered integers.
Update the count when merging intervals.

**Complexity**

- Time complexity:
O(logN)

- Space complexity:
O(N)

_Explanation source: [original post](https://leetcode.com/problems/count-integers-in-intervals/solutions/6404613/)_

```java
import java.util.*;

public class Solution2276_CountIntegersInIntervals {
    class CountIntervals {
        TreeMap<Integer, Integer> map; //Left and Right Margin of CountIntervals
        int totalCount; //Stores the unique integers from left to right
        public CountIntervals() {
            map = new TreeMap<>();
            totalCount = 0;
        }
        
        public void add(int left, int right) {
            //Find largest entry that is less than or equal to right to find overlapping interval
            Map.Entry<Integer, Integer> entry = map.floorEntry(right);
            while(entry != null && entry.getValue() >= left){
                int existingLeft = entry.getKey();
                int existingRight = entry.getValue();
                totalCount -= existingRight - existingLeft + 1;
                left = Math.min(existingLeft, left);
                right = Math.max(existingRight, right);
                //Remove existing one
                map.remove(existingLeft);
                //Initialize entry to next one lesser than newly created entry
                entry = map.floorEntry(right);
            }
            //At the end insert merged interval and update total count
            map.put(left, right);
            totalCount += right - left + 1;
        }
        
        public int count() {
            return totalCount;
        }
    }
    
    /**
     * Your CountIntervals object will be instantiated and called as such:
     * CountIntervals obj = new CountIntervals();
     * obj.add(left,right);
     * int param_2 = obj.count();
     */
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2276_CountIntegersInIntervalsTest.java`](../../../../../../test/java/leetcode/trees/lc_2276_count_integers_in_intervals/java/Solution2276_CountIntegersInIntervalsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
