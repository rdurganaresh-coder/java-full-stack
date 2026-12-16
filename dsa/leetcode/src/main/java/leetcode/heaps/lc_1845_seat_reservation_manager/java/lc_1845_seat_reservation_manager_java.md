<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #1845 — Seat Reservation Manager

### *Heaps & Priority Queues · Design, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1845** | 🟡 Medium | Design, Heap (Priority Queue) | [`Solution1845_SeatReservationManager_Approach1.java`](./Solution1845_SeatReservationManager_Approach1.java) · [`Solution1845_SeatReservationManager_Approach2.java`](./Solution1845_SeatReservationManager_Approach2.java) · [`Solution1845_SeatReservationManager_Approach3.java`](./Solution1845_SeatReservationManager_Approach3.java) | [Open Problem](https://leetcode.com/problems/seat-reservation-manager/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Design a system that manages the reservation state of `n` seats that are numbered from `1` to `n`.

Implement the `SeatManager` class:

  * `SeatManager(int n)` Initializes a `SeatManager` object that will manage `n` seats numbered from `1` to `n`. All seats are initially available.
  * `int reserve()` Fetches the **smallest-numbered** unreserved seat, reserves it, and returns its number.
  * `void unreserve(int seatNumber)` Unreserves the seat with the given `seatNumber`.



**Example 1:**
    
    
    **Input**
    ["SeatManager", "reserve", "reserve", "unreserve", "reserve", "reserve", "reserve", "reserve", "unreserve"]
    [[5], [], [], [2], [], [], [], [], [5]]
    **Output**
    [null, 1, 2, null, 2, 3, 4, 5, null]
    
    **Explanation**
    SeatManager seatManager = new SeatManager(5); // Initializes a SeatManager with 5 seats.
    seatManager.reserve();    // All seats are available, so return the lowest numbered seat, which is 1.
    seatManager.reserve();    // The available seats are [2,3,4,5], so return the lowest of them, which is 2.
    seatManager.unreserve(2); // Unreserve seat 2, so now the available seats are [2,3,4,5].
    seatManager.reserve();    // The available seats are [2,3,4,5], so return the lowest of them, which is 2.
    seatManager.reserve();    // The available seats are [3,4,5], so return the lowest of them, which is 3.
    seatManager.reserve();    // The available seats are [4,5], so return the lowest of them, which is 4.
    seatManager.reserve();    // The only available seat is seat 5, so return 5.
    seatManager.unreserve(5); // Unreserve seat 5, so now the available seats are [5].
    

**Constraints:**

  * `1 <= n <= 10^5`
  * `1 <= seatNumber <= n`
  * For each call to `reserve`, it is guaranteed that there will be at least one unreserved seat.
  * For each call to `unreserve`, it is guaranteed that `seatNumber` will be reserved.
  * At most `10^5` calls **in total** will be made to `reserve` and `unreserve`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1845_SeatReservationManager_Approach1.java`](./Solution1845_SeatReservationManager_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

When we think about reserving and unreserving seats, our first thought is that we need to keep track of the available seats in an ordered fashion. We should be able to reserve the smallest available seat quickly and also be able to unreserve any seat efficiently. This leads us to think of data structures like sorted lists or heaps.

**Live Coding & More**

**Approach**

The approach we\'ve taken is a combination of a **Counter and Min-Heap** strategy.

1. **Counter (`last`)**: This keeps track of the latest continuous seat that\'s been reserved. For example, if seats 1, 2, and 3 are reserved and no unreservations have been made, `last` will be 3.

2. **Min-Heap (`pq`)**: This is used to keep track of seats that have been unreserved and are out of the continuous sequence. For instance, if someone reserves seats 1, 2, and 3, and then unreserves seat 2, then seat 2 will be added to the min-heap.

The logic for the `reserve` and `unreserve` functions is as follows:

- `reserve`:
  - If the min-heap is empty, simply increment the `last` counter and return it.
  - If the min-heap has seats (i.e., there are unreserved seats), pop the smallest seat from the heap and return it.

- `unreserve`:
  - If the seat being unreserved is the last seat in the continuous sequence, decrement the `last` counter.
  - Otherwise, add the unreserved seat to the min-heap.

**Complexity**

- **Time complexity**:
  - `reserve`: Average $O(1)$ (when using the counter), but $O(\\log n)$ (when using the min-heap).
  - `unreserve`: $O(\\log n)$ (due to the min-heap operation).

- **Space complexity**: $O(n)$. This is the worst-case scenario where all seats have been reserved and then unreserved, filling up the min-heap.

**Performance**

| Language | Execution Time (ms) | Memory Usage (MB) |
|----------|---------------------|-------------------|
| Java     | 29                  | 91.1              |
| Rust     | 55                  | 28.2              |
| C++      | 260                 | 142.2             |
| Go       | 288                 | 30.2              |
| PHP      | 324                 | 63.6              |
| Python3  | 361                 | 42.5              |
| C#       | 434                 | 108.7             |
| JavaScript       | 589                 | 120.4             |

**Why does it work?**

The approach works because we are always prioritizing the smallest available seat. The counter (`last`) ensures that if we are in a continuous sequence of reservations, we avoid any complex operations and simply increment a value. The min-heap ensures that once seats are unreserved and out of sequence, we can still reserve the smallest available seat efficiently.

**What optimization was made?**

The major optimization here is the introduction of the `last` counter. Instead of always relying on a heap or list operation (which can be log-linear or linear in time), we often use a constant-time operation when the seats are reserved in sequence.

**What did we learn?**

Using a combination of simple counters and more complex data structures like heaps can offer a balance between simplicity and efficiency. The counter handles the common case (continuous seat reservation), and the heap handles the edge case (out-of-sequence unreservations). This ensures that our solution is both fast and handles all possible scenarios.

_Explanation source: [original post](https://leetcode.com/problems/seat-reservation-manager/solutions/4254452/)_

```java
import java.util.*;

public class Solution1845_SeatReservationManager_Approach1 {
    class SeatManager {
        // Min heap to store all unreserved seats.
        private PriorityQueue<Integer> availableSeats;
    
        public SeatManager(int n) {
            // Initially all seats are unreserved.
            availableSeats = new PriorityQueue<>();
            for (int seatNumber = 1; seatNumber <= n; ++seatNumber) {
                availableSeats.offer(seatNumber);
            }
        }
    
        public int reserve() {
            // Get the smallest-numbered unreserved seat from the min heap.
            int seatNumber = availableSeats.poll();
            return seatNumber;
        }
    
        public void unreserve(int seatNumber) {
            // Push the unreserved seat back into the min heap.
            availableSeats.offer(seatNumber);
        }
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1845_SeatReservationManager_Approach2.java`](./Solution1845_SeatReservationManager_Approach2.java)

```java
import java.util.*;

public class Solution1845_SeatReservationManager_Approach2 {
    class SeatManager {
        // Marker to point to unreserved seats.
        int marker;
    
        // Min heap to store all unreserved seats.
        PriorityQueue<Integer> availableSeats;
    
        public SeatManager(int n) {
            // Set marker to the first unreserved seat.
            marker = 1;
            // Initialize the min heap.
            availableSeats = new PriorityQueue<>();
        }
    
        public int reserve() {
            // If min-heap has any element in it, then,
            // get the smallest-numbered unreserved seat from the min heap.
            if (!availableSeats.isEmpty()) {
                int seatNumber = availableSeats.poll();
                return seatNumber;
            }
    
            // Otherwise, the marker points to the smallest-numbered seat.
            int seatNumber = marker;
            marker++;
            return seatNumber;
        }
    
        public void unreserve(int seatNumber) {
            // Push unreserved seat in the min heap.
            availableSeats.offer(seatNumber);
        }
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1845_SeatReservationManager_Approach3.java`](./Solution1845_SeatReservationManager_Approach3.java)

```java
import java.util.*;

public class Solution1845_SeatReservationManager_Approach3 {
    class SeatManager {
        // Marker to point to unreserved seats.
        int marker;
    
        // Sorted set to store all unreserved seats.
        TreeSet<Integer> availableSeats;
    
        public SeatManager(int n) {
            // Set marker to the first unreserved seat.
            marker = 1;
            // Initialize the sorted set.
            availableSeats = new TreeSet<>();
        }
    
        public int reserve() {
            // If the sorted set has any element in it, then,
            // get the smallest-numbered unreserved seat from it.
            if (!availableSeats.isEmpty()) {
                int seatNumber = availableSeats.first();
                availableSeats.remove(seatNumber);
                return seatNumber;
            }
    
            // Otherwise, the marker points to the smallest-numbered seat.
            int seatNumber = marker;
            marker++;
            return seatNumber;
        }
    
        public void unreserve(int seatNumber) {
            // Push the unreserved seat in the sorted set.
            availableSeats.add(seatNumber);
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1845_SeatReservationManager_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_1845_seat_reservation_manager/java/Solution1845_SeatReservationManager_Approach1Test.java)
- [`Solution1845_SeatReservationManager_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_1845_seat_reservation_manager/java/Solution1845_SeatReservationManager_Approach2Test.java)
- [`Solution1845_SeatReservationManager_Approach3Test.java`](../../../../../../test/java/leetcode/heaps/lc_1845_seat_reservation_manager/java/Solution1845_SeatReservationManager_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
