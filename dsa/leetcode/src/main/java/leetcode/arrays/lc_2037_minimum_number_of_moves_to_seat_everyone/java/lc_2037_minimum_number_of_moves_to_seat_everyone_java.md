<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2037 — Minimum Number of Moves to Seat Everyone

### *Arrays, Hashing & Greedy · Array, Greedy, Sorting, Counting Sort*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2037** | 🟢 Easy | Array, Greedy, Sorting, Counting Sort | [`Solution2037_MinimumNumberOfMovesToSeatEveryone_Approach1.java`](./Solution2037_MinimumNumberOfMovesToSeatEveryone_Approach1.java) · [`Solution2037_MinimumNumberOfMovesToSeatEveryone_Approach2.java`](./Solution2037_MinimumNumberOfMovesToSeatEveryone_Approach2.java) | [Open Problem](https://leetcode.com/problems/minimum-number-of-moves-to-seat-everyone/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are `n` **available** seats and `n` students **standing** in a room. You are given an array `seats` of length `n`, where `seats[i]` is the position of the `i^th` seat. You are also given the array `students` of length `n`, where `students[j]` is the position of the `j^th` student.

You may perform the following move any number of times:

  * Increase or decrease the position of the `i^th` student by `1` (i.e., moving the `i^th` student from position `x` to `x + 1` or `x - 1`)



Return _the**minimum number of moves** required to move each student to a seat_ _such that no two students are in the same seat._

Note that there may be **multiple** seats or students in the **same** position at the beginning.

**Example 1:**
    
    
    **Input:** seats = [3,1,5], students = [2,7,4]
    **Output:** 4
    **Explanation:** The students are moved as follows:
    - The first student is moved from position 2 to position 1 using 1 move.
    - The second student is moved from position 7 to position 5 using 2 moves.
    - The third student is moved from position 4 to position 3 using 1 move.
    In total, 1 + 2 + 1 = 4 moves were used.
    

**Example 2:**
    
    
    **Input:** seats = [4,1,5,9], students = [1,3,2,6]
    **Output:** 7
    **Explanation:** The students are moved as follows:
    - The first student is not moved.
    - The second student is moved from position 3 to position 4 using 1 move.
    - The third student is moved from position 2 to position 5 using 3 moves.
    - The fourth student is moved from position 6 to position 9 using 3 moves.
    In total, 0 + 1 + 3 + 3 = 7 moves were used.
    

**Example 3:**
    
    
    **Input:** seats = [2,2,6,6], students = [1,3,2,6]
    **Output:** 4
    **Explanation:** Note that there are two seats at position 2 and two seats at position 6.
    The students are moved as follows:
    - The first student is moved from position 1 to position 2 using 1 move.
    - The second student is moved from position 3 to position 6 using 3 moves.
    - The third student is not moved.
    - The fourth student is not moved.
    In total, 1 + 3 + 0 + 0 = 4 moves were used.
    

**Constraints:**

  * `n == seats.length == students.length`
  * `1 <= n <= 100`
  * `1 <= seats[i], students[j] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2037_MinimumNumberOfMovesToSeatEveryone_Approach1.java`](./Solution2037_MinimumNumberOfMovesToSeatEveryone_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**YouTube Video Explanation**

<!-- **If you want a video for this question please write in the comments** -->

---
**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem requires us to find the minimum number of moves to position each student in a seat such that no two students occupy the same seat. Since the cost of moving a student is the absolute difference between their current position and the target seat position, the optimal way to achieve this is to pair the closest seats with the closest students.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. **Sorting**:
   - Sort both the `seats` and `students` arrays. By sorting, we ensure that the smallest available seat is paired with the smallest positioned student, the second smallest seat with the second smallest positioned student, and so on. This minimizes the overall distance each student has to move.

2. **Calculate Moves**:
   - Iterate through the sorted arrays and compute the sum of absolute differences between the corresponding elements in the `seats` and `students` arrays. This gives the total number of moves required to seat all students.

**Complexity**

- **Time Complexity**: `O(n log n)`
  - Sorting the `seats` and `students` arrays takes \\( O(n \\log n) \\) time each.
  - Calculating the total moves takes \\( O(n) \\) time.
  - Hence, the overall time complexity is dominated by the sorting step, i.e., \\( O(n \\log n) \\).

- **Space Complexity**: `O(1)`
  - No extra space is used other than a few variables to store intermediate results.

**Step by Step Explanation**

Let\'s take the example from the problem statement:

**Example**: `seats = [3, 1, 5]`, `students = [2, 7, 4]`

1. **Initial State**:

| Seats | Students |
|-------|----------|
| 3     | 2        |
| 1     | 7        |
| 5     | 4        |

2. **After Sorting**:

| Seats | Students |
|-------|----------|
| 1     | 2        |
| 3     | 4        |
| 5     | 7        |

3. **Calculate Moves**:

| Seat | Student | Moves |
|------|---------|-------|
| 1    | 2       | 1     |
| 3    | 4       | 1     |
| 5    | 7       | 2     |
| **Total Moves** |         | **4**   |

The total number of moves required is 4.

**Another Approach (\u2705Beats 100%)**

**Intuition**

To minimize the number of moves required to seat each student, we need to pair each student with an available seat such that the distance between the student\'s position and the seat\'s position is minimized. We can achieve this by sorting the positions of seats and students and then iterating through both arrays simultaneously to calculate the total moves needed.

**Approach**

1. Sort the `seats` and `students` arrays.
2. Initialize a variable `moves` to track the total number of moves.
3. Iterate through both arrays simultaneously.
   - Calculate the absolute difference between the position of the current student and the current seat.
   - Add this difference to `moves`.
4. Return the total number of moves.

**Complexity**

- Time complexity: O(nlogn) due to sorting the arrays.
- Space complexity: O(n) for storing the sorted arrays.

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-moves-to-seat-everyone/solutions/5304430/)_

```java
import java.util.*;

public class Solution2037_MinimumNumberOfMovesToSeatEveryone_Approach1 {

    public int minMovesToSeat(int[] seats, int[] students) {
        Arrays.sort(seats);
        Arrays.sort(students);
        int moves = 0;
        for (int i = 0; i < seats.length; i++) {
            // Add the absolute value of the difference
            // between the position of the seat and the student
            moves += Math.abs(seats[i] - students[i]);
        }
        return moves;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2037_MinimumNumberOfMovesToSeatEveryone_Approach2.java`](./Solution2037_MinimumNumberOfMovesToSeatEveryone_Approach2.java)

```java
import java.util.*;

public class Solution2037_MinimumNumberOfMovesToSeatEveryone_Approach2 {

    public int minMovesToSeat(int[] seats, int[] students) {
        // Find the maximum position in the arrays
        int maxPosition = Math.max(findMax(seats), findMax(students));

        // Stores difference between number of seats and students at each position
        int[] differences = new int[maxPosition];

        // Count the available seats at each position
        for (int position : seats) {
            differences[position - 1]++;
        }

        // Remove a seat for each student at that position
        for (int position : students) {
            differences[position - 1]--;
        }

        // Calculate the number of moves needed to seat the students
        int moves = 0;
        int unmatched = 0;
        for (int difference : differences) {
            moves += Math.abs(unmatched);
            unmatched += difference;
        }

        return moves;
    }

    private int findMax(int[] array) {
        int maximum = 0;
        for (int num : array) {
            if (num > maximum) {
                maximum = num;
            }
        }
        return maximum;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2037_MinimumNumberOfMovesToSeatEveryone_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2037_minimum_number_of_moves_to_seat_everyone/java/Solution2037_MinimumNumberOfMovesToSeatEveryone_Approach1Test.java)
- [`Solution2037_MinimumNumberOfMovesToSeatEveryone_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2037_minimum_number_of_moves_to_seat_everyone/java/Solution2037_MinimumNumberOfMovesToSeatEveryone_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
