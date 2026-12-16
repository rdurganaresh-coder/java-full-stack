[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2037 — Minimum Number of Moves to Seat Everyone (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution2037_MinimumNumberOfMovesToSeatEveryone_Approach1_test.py`](../../../../../../test/python/arrays/lc_2037_minimum_number_of_moves_to_seat_everyone/Solution2037_MinimumNumberOfMovesToSeatEveryone_Approach1_test.py) · [`Solution2037_MinimumNumberOfMovesToSeatEveryone_Approach2_test.py`](../../../../../../test/python/arrays/lc_2037_minimum_number_of_moves_to_seat_everyone/Solution2037_MinimumNumberOfMovesToSeatEveryone_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2037_MinimumNumberOfMovesToSeatEveryone_Approach1.py`](./Solution2037_MinimumNumberOfMovesToSeatEveryone_Approach1.py)

```python
class Solution2037_MinimumNumberOfMovesToSeatEveryone_Approach1:
    def minMovesToSeat(self, seats: List[int], students: List[int]) -> int:
        students.sort()
        seats.sort()
        moves = 0
        for i in range(0, len(seats)):
            # Add the absolute value of the difference
            # between the position of the seat and the student
            moves += abs(seats[i] - students[i])
        return moves
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2037_MinimumNumberOfMovesToSeatEveryone_Approach2.py`](./Solution2037_MinimumNumberOfMovesToSeatEveryone_Approach2.py)

```python
class Solution2037_MinimumNumberOfMovesToSeatEveryone_Approach2:
    def minMovesToSeat(self, seats: List[int], students: List[int]) -> int:
        # Find the maximum position in the arrays
        max_position = max(max(seats), max(students))

        # Stores difference between number of seats and students at each position
        differences = [0] * (max_position)

        # Count the available seats at each position
        for position in seats:
            differences[position - 1] += 1

        # Remove a seat for each student at that position
        for position in students:
            differences[position - 1] -= 1

        # Caculate the number of moves needed to seat the students
        moves = 0
        unmatched = 0
        for difference in differences:
            moves += abs(unmatched)
            unmatched += difference

        return moves
```
