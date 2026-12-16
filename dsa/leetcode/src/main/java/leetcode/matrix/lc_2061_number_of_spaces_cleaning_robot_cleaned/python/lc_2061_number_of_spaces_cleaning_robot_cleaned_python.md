[← Back to Matrices & Grids](../../README.md)

# 🧩 #2061 — Number of Spaces Cleaning Robot Cleaned (Python)

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/number-of-spaces-cleaning-robot-cleaned/)._

---

## 🐍 Python Solutions

**Python tests:** [`Solution2061_NumberOfSpacesCleaningRobotCleaned_Approach1_test.py`](../../../../../../test/python/matrix/lc_2061_number_of_spaces_cleaning_robot_cleaned/Solution2061_NumberOfSpacesCleaningRobotCleaned_Approach1_test.py) · [`Solution2061_NumberOfSpacesCleaningRobotCleaned_Approach2_test.py`](../../../../../../test/python/matrix/lc_2061_number_of_spaces_cleaning_robot_cleaned/Solution2061_NumberOfSpacesCleaningRobotCleaned_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2061_NumberOfSpacesCleaningRobotCleaned_Approach1.py`](./Solution2061_NumberOfSpacesCleaningRobotCleaned_Approach1.py)

```python
class Solution2061_NumberOfSpacesCleaningRobotCleaned_Approach1:
    def numberOfCleanRooms(self, room: List[List[int]]) -> int:
        DIRECTIONS = (0, 1, 0, -1, 0)
        rows, cols = len(room), len(room[0])
        visited = set()
        cleaned = set()

        def clean(row, col, direction):
            # If the robot already visited this space facing this direction
            # Return the number of spaces cleaned
            if (row, col, direction) in visited:
                return len(cleaned)

            # Mark the space as visited facing this direction and cleaned
            visited.add((row, col, direction))
            cleaned.add((row, col))

            # Clean the next space straight ahead if it's empty and in the room
            next_row = row + DIRECTIONS[direction]
            next_col = col + DIRECTIONS[direction + 1]
            if (
                0 <= next_row < rows
                and 0 <= next_col < cols
                and not room[next_row][next_col]
            ):
                return clean(next_row, next_col, direction)

            # Otherwise turn right and clean the current space
            return clean(row, col, (direction + 1) % 4)

        return clean(0, 0, 0)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2061_NumberOfSpacesCleaningRobotCleaned_Approach2.py`](./Solution2061_NumberOfSpacesCleaningRobotCleaned_Approach2.py)

```python
class Solution2061_NumberOfSpacesCleaningRobotCleaned_Approach2:
    def numberOfCleanRooms(self, room: List[List[int]]) -> int:
        DIRECTIONS = (0, 1, 0, -1, 0)
        rows, cols = len(room), len(room[0])
        cleaned = 0

        row, col = 0, 0
        direction = 0

        # Clean until we revisit a space facing the same direction
        while not room[row][col] >> (direction + 1) & 1:
            # If the robot hasn't cleaned this space yet, increment cleaned
            if room[row][col] == 0:
                cleaned += 1

            # Mark the space as visited facing this direction
            room[row][col] |= 1 << (direction + 1)

            # Clean the next space straight ahead if it's empty and in the room
            next_row = row + DIRECTIONS[direction]
            next_col = col + DIRECTIONS[direction + 1]
            if (
                0 <= next_row < rows
                and 0 <= next_col < cols
                and room[next_row][next_col] != 1
            ):
                row = next_row
                col = next_col

            # Otherwise turn right and clean the current space
            else:
                direction = (direction + 1) % 4

        return cleaned
```
