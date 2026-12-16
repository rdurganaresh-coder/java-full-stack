<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1109 — Corporate Flight Bookings

### *Arrays, Hashing & Greedy · Array, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1109** | 🟡 Medium | Array, Prefix Sum | [`Solution1109_CorporateFlightBookings_Approach1.java`](./Solution1109_CorporateFlightBookings_Approach1.java) · [`Solution1109_CorporateFlightBookings_Approach2.java`](./Solution1109_CorporateFlightBookings_Approach2.java) | [Open Problem](https://leetcode.com/problems/corporate-flight-bookings/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are `n` flights that are labeled from `1` to `n`.

You are given an array of flight bookings `bookings`, where `bookings[i] = [first_i, last_i, seats_i]` represents a booking for flights `first_i` through `last_i` (**inclusive**) with `seats_i` seats reserved for **each flight** in the range.

Return _an array_`answer` _of length_`n` _, where_`answer[i]`_is the total number of seats reserved for flight_`i`.

**Example 1:**
    
    
    **Input:** bookings = [[1,2,10],[2,3,20],[2,5,25]], n = 5
    **Output:** [10,55,45,25,25]
    **Explanation:**
    Flight labels:        1   2   3   4   5
    Booking 1 reserved:  10  10
    Booking 2 reserved:      20  20
    Booking 3 reserved:      25  25  25  25
    Total seats:         10  55  45  25  25
    Hence, answer = [10,55,45,25,25]
    

**Example 2:**
    
    
    **Input:** bookings = [[1,2,10],[2,2,15]], n = 2
    **Output:** [10,25]
    **Explanation:**
    Flight labels:        1   2
    Booking 1 reserved:  10  10
    Booking 2 reserved:      15
    Total seats:         10  25
    Hence, answer = [10,25]
    
    

**Constraints:**

  * `1 <= n <= 2 * 10^4`
  * `1 <= bookings.length <= 2 * 10^4`
  * `bookings[i].length == 3`
  * `1 <= first_i <= last_i <= n`
  * `1 <= seats_i <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Java | Easy Beginner Friendly Solution | Detailed Explained w Dry Run | — [`Solution1109_CorporateFlightBookings_Approach1.java`](./Solution1109_CorporateFlightBookings_Approach1.java)

#### 📝 Explanation

**🧩 Problem Understanding**

We are given:

This means:

> `seats` seats are booked for every flight from `first` to `last`, **inclusive**.

For example:

means:

We need to return the total number of booked seats for every flight.

---

**🏫 Classroom Analogy**

Imagine a classroom schedule.

A teacher says:

> "From Monday through Wednesday, 10 students will use this classroom."

We could write:

But that's repetitive.

Instead, we can record only:

Why Thursday?

Because Wednesday is still included.

So:

Now use prefix sum:

The `-10` does **not** mean that 10 students cancelled anything.

It simply means:

> **"Stop the effect of the previous +10 from this point onward."**

---

**✈️ Apply the Same Idea to Flights**

Suppose:

This means:

We record:

Because flight `4` is included, we stop the effect **after flight 4**, which is flight `5`.

So the general rule is:

---

**🔢 Why `last + 1`?**

This is the most important part.

For:

the range is:

We don't want to remove the seats at flight `4`, because flight `4` is still part of the booking.

Therefore:

Visually:

---

**🗂️ Difference Array**

Let's say:

Initially:

We use `n + 1` because we need an extra position to mark the end.

**Start**

Flight 2 starts the booking:

Because Java arrays use 0-based indexing:

Now:

**Stop**

The booking ends after flight 4:

Now:

Remember:

So `diff[4]` represents **flight 5**.

---

**🔄 Prefix Sum**

The difference array only stores changes:

Now calculate prefix sum:

So the final answer is:

---

**🧪 Detailed Example**

Suppose:

**Booking 1**

Start:

Stop after flight 2:

---

**Booking 2**

Start:

Stop after flight 3:

---

**Booking 3**

Start:

Stop after flight 5:

---

**Difference Array**

After recording all changes:

The extra position `6` is only used to stop the final booking.

---

**Prefix Sum**

Now accumulate:

Therefore:

We remove the extra sixth position from the answer.

---

**💻 Java Solution**

---

**⏱️ Complexity**

Let:

Processing all bookings:

Prefix sum:

Total:

Space:

---

**🎯 Pattern to Remember**

Whenever you see something like:

> "Add X to every element from `L` to `R`."

Think:

For an **inclusive range**:

Then:

---

**🔥 Final Takeaway**

The trick is not to repeatedly update every flight.

Instead:

The classroom analogy:

The flight analogy:

**`+` starts the effect.**

**`-` stops the effect.**

**Prefix sum carries the effect through the entire range.**

That's the core idea behind the Difference Array pattern. 🚀

---

_Explanation source: [original post](https://leetcode.com/problems/corporate-flight-bookings/solutions/8527703/)_

```java
import java.util.*;

public class Solution1109_CorporateFlightBookings_Approach1 {
    public int[] corpFlightBookings(int[][] bookings, int n) {
        // Difference array
        // n + 1 gives us one extra position
        // to mark where the booking ends
        int newLogs[] = new int[n + 1];

        for (int i = 0; i < bookings.length; i++) {
            // Start of the booking:
            // Add seats from the first flight
            // -1 converts flight number to array index
            newLogs[bookings[i][0] - 1] += bookings[i][2];
            // Stop the booking after the last flight
            // Since 'last' is inclusive,
            // remove the seats at last + 1
            // Due to 0-based indexing, this is index 'last'
            newLogs[bookings[i][1]] -= bookings[i][2];
        }
        int seat = 0;

        // Prefix sum: Convert changes into actual seats
        // booked on each flight
        for (int i = 0; i < newLogs.length; i++) {
            seat += newLogs[i]; // Add the current change
            newLogs[i] = seat;// Store the current total
        }
        // The array has one extra position,
        // so return only the first n elements
        return Arrays.copyOf(newLogs, n);
    }
}
```

### 💡 Approach 2: Easy hai bhai dekhlo — [`Solution1109_CorporateFlightBookings_Approach2.java`](./Solution1109_CorporateFlightBookings_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/corporate-flight-bookings/solutions/6533829/)_

```java
import java.util.*;

public class Solution1109_CorporateFlightBookings_Approach2 {
    public int[] corpFlightBookings(int[][] bookings, int n) {
        int[] diff = new int[n + 1];
        for (int i = 0; i < bookings.length; i++) {
            int start = bookings[i][0];
            int end = bookings[i][1];
            int val = bookings[i][2];
            diff[start] += val;
            if (end + 1 <= n) {
                diff[end + 1] -= val;
            }
        }
        int[] res = new int[n];
        res[0] = diff[1];
        for (int i = 1; i < n; i++) {
            res[i] = res[i - 1] + diff[i + 1];
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1109_CorporateFlightBookings_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1109_corporate_flight_bookings/java/Solution1109_CorporateFlightBookings_Approach1Test.java)
- [`Solution1109_CorporateFlightBookings_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1109_corporate_flight_bookings/java/Solution1109_CorporateFlightBookings_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
