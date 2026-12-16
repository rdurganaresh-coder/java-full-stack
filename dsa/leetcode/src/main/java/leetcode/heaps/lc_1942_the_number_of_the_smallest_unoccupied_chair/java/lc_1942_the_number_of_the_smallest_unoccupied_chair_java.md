<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #1942 — The Number of the Smallest Unoccupied Chair

### *Heaps & Priority Queues · Array, Hash Table, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1942** | 🟡 Medium | Array, Hash Table, Heap (Priority Queue) | [`Solution1942_TheNumberOfTheSmallestUnoccupiedChair_Approach1.java`](./Solution1942_TheNumberOfTheSmallestUnoccupiedChair_Approach1.java) · [`Solution1942_TheNumberOfTheSmallestUnoccupiedChair_Approach2.java`](./Solution1942_TheNumberOfTheSmallestUnoccupiedChair_Approach2.java) · [`Solution1942_TheNumberOfTheSmallestUnoccupiedChair_Approach3.java`](./Solution1942_TheNumberOfTheSmallestUnoccupiedChair_Approach3.java) | [Open Problem](https://leetcode.com/problems/the-number-of-the-smallest-unoccupied-chair/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a party where `n` friends numbered from `0` to `n - 1` are attending. There is an **infinite** number of chairs in this party that are numbered from `0` to `infinity`. When a friend arrives at the party, they sit on the unoccupied chair with the **smallest number**.

  * For example, if chairs `0`, `1`, and `5` are occupied when a friend comes, they will sit on chair number `2`.



When a friend leaves the party, their chair becomes unoccupied at the moment they leave. If another friend arrives at that same moment, they can sit in that chair.

You are given a **0-indexed** 2D integer array `times` where `times[i] = [arrival_i, leaving_i]`, indicating the arrival and leaving times of the `i^th` friend respectively, and an integer `targetFriend`. All arrival times are **distinct**.

Return _the**chair number** that the friend numbered _`targetFriend` _will sit on_.

**Example 1:**
    
    
    **Input:** times = [[1,4],[2,3],[4,6]], targetFriend = 1
    **Output:** 1
    **Explanation:** 
    - Friend 0 arrives at time 1 and sits on chair 0.
    - Friend 1 arrives at time 2 and sits on chair 1.
    - Friend 1 leaves at time 3 and chair 1 becomes empty.
    - Friend 0 leaves at time 4 and chair 0 becomes empty.
    - Friend 2 arrives at time 4 and sits on chair 0.
    Since friend 1 sat on chair 1, we return 1.
    

**Example 2:**
    
    
    **Input:** times = [[3,10],[1,5],[2,6]], targetFriend = 0
    **Output:** 2
    **Explanation:** 
    - Friend 1 arrives at time 1 and sits on chair 0.
    - Friend 2 arrives at time 2 and sits on chair 1.
    - Friend 0 arrives at time 3 and sits on chair 2.
    - Friend 1 leaves at time 5 and chair 0 becomes empty.
    - Friend 2 leaves at time 6 and chair 1 becomes empty.
    - Friend 0 leaves at time 10 and chair 2 becomes empty.
    Since friend 0 sat on chair 2, we return 2.
    

**Constraints:**

  * `n == times.length`
  * `2 <= n <= 10^4`
  * `times[i].length == 2`
  * `1 <= arrival_i < leaving_i <= 10^5`
  * `0 <= targetFriend <= n - 1`
  * Each `arrival_i` time is **distinct**.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1942_TheNumberOfTheSmallestUnoccupiedChair_Approach1.java`](./Solution1942_TheNumberOfTheSmallestUnoccupiedChair_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Here\'s the plan:

1. We sort `friends` by their arrival times.

1. We initialize available seats and taken seats as heaps.
2. We track freed seats that become available.
3. We assign the smallest available seat to the next friend, and we check whether that friend is the `target`.
4. We add the current seat to takenSeats with the departure time.

[https://leetcode.com/problems/the-number-of-the-smallest-unoccupied-chair/submissions/1418565403/?envType=daily-question&envId=2024-10-11](https://leetcode.com/problems/the-number-of-the-smallest-unoccupied-chair/submissions/1418565403/?envType=daily-question&envId=2024-10-11)

I could be wrong, but I think that time complexity is *O*(*N* log *N*) and space complexity is *O*(*N*), in which *N* ~ `len(times)`.

_Explanation source: [original post](https://leetcode.com/problems/the-number-of-the-smallest-unoccupied-chair/solutions/5897455/)_

```java
import java.util.*;

public class Solution1942_TheNumberOfTheSmallestUnoccupiedChair_Approach1 {

    public int smallestChair(int[][] times, int targetFriend) {
        int[] targetTime = times[targetFriend];
        Arrays.sort(times, (a, b) -> Integer.compare(a[0], b[0]));

        int n = times.length;
        int[] chairTime = new int[n];

        for (int[] time : times) {
            for (int i = 0; i < n; i++) {
                if (chairTime[i] <= time[0]) {
                    chairTime[i] = time[1];
                    if (Arrays.equals(time, targetTime)) return i;
                    break;
                }
            }
        }
        return 0;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1942_TheNumberOfTheSmallestUnoccupiedChair_Approach2.java`](./Solution1942_TheNumberOfTheSmallestUnoccupiedChair_Approach2.java)

```java
import java.util.*;

public class Solution1942_TheNumberOfTheSmallestUnoccupiedChair_Approach2 {

    public int smallestChair(int[][] times, int targetFriend) {
        List<int[]> events = new ArrayList<>(); // To store both arrival and leave events

        // Populate events with {arrival, friendIndex} and {leave, -friendIndex}
        for (int i = 0; i < times.length; i++) {
            events.add(new int[] { times[i][0], i }); // Friend arrives
            events.add(new int[] { times[i][1], ~i }); // Friend leaves
        }

        Collections.sort(events, (a, b) -> a[0] - b[0]); // Sort events by time

        PriorityQueue<Integer> availableChairs = new PriorityQueue<>(); // Min-heap for available chairs
        PriorityQueue<int[]> occupiedChairs = new PriorityQueue<>(
            (a, b) -> a[0] - b[0]
        ); // Min-heap to track when chairs will be vacated

        for (int i = 0; i < times.length; i++) {
            availableChairs.add(i); // Initially all chairs are free
        }

        for (int[] event : events) {
            int time = event[0];
            int friendIndex = event[1];

            // Free up chairs when friends leave
            while (
                !occupiedChairs.isEmpty() && occupiedChairs.peek()[0] <= time
            ) {
                availableChairs.add(occupiedChairs.poll()[1]);
            }
            if (friendIndex >= 0) { // Friend arrives
                int chair = availableChairs.poll();
                if (friendIndex == targetFriend) {
                    return chair;
                }
                occupiedChairs.add(new int[] { times[friendIndex][1], chair }); // Mark when the chair will be vacated
            }
        }

        return -1; // Should never reach here
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1942_TheNumberOfTheSmallestUnoccupiedChair_Approach3.java`](./Solution1942_TheNumberOfTheSmallestUnoccupiedChair_Approach3.java)

```java
import java.util.*;

public class Solution1942_TheNumberOfTheSmallestUnoccupiedChair_Approach3 {

    public int smallestChair(int[][] times, int targetFriend) {
        int targetArrival = times[targetFriend][0];
        Arrays.sort(times, (a, b) -> a[0] - b[0]);

        int nextChair = 0;
        PriorityQueue<int[]> leavingQueue = new PriorityQueue<>(
            (a, b) -> a[0] - b[0]
        );
        TreeSet<Integer> availableChairs = new TreeSet<>();

        for (int[] time : times) {
            int arrival = time[0];
            int leave = time[1];

            // Free up chairs based on current time
            while (
                !leavingQueue.isEmpty() && leavingQueue.peek()[0] <= arrival
            ) {
                availableChairs.add(leavingQueue.poll()[1]);
            }

            int currentChair;
            // Assign chair from available set or increment new chair
            if (!availableChairs.isEmpty()) {
                currentChair = availableChairs.first();
                availableChairs.remove(currentChair);
            } else {
                currentChair = nextChair++;
            }

            // Push current leave time and chair
            leavingQueue.offer(new int[] { leave, currentChair });

            // Check if it's the target friend
            if (arrival == targetArrival) return currentChair;
        }

        return 0;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1942_TheNumberOfTheSmallestUnoccupiedChair_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_1942_the_number_of_the_smallest_unoccupied_chair/java/Solution1942_TheNumberOfTheSmallestUnoccupiedChair_Approach1Test.java)
- [`Solution1942_TheNumberOfTheSmallestUnoccupiedChair_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_1942_the_number_of_the_smallest_unoccupied_chair/java/Solution1942_TheNumberOfTheSmallestUnoccupiedChair_Approach2Test.java)
- [`Solution1942_TheNumberOfTheSmallestUnoccupiedChair_Approach3Test.java`](../../../../../../test/java/leetcode/heaps/lc_1942_the_number_of_the_smallest_unoccupied_chair/java/Solution1942_TheNumberOfTheSmallestUnoccupiedChair_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
