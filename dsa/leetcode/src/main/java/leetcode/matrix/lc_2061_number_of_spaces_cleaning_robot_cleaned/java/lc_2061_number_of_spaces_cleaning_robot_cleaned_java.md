<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #2061 — Number of Spaces Cleaning Robot Cleaned

### *Matrices & Grids · Array, Matrix, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2061** | 🟡 Medium | Array, Matrix, Simulation | [`Solution2061_NumberOfSpacesCleaningRobotCleaned_Approach1.java`](./Solution2061_NumberOfSpacesCleaningRobotCleaned_Approach1.java) · [`Solution2061_NumberOfSpacesCleaningRobotCleaned_Approach2.java`](./Solution2061_NumberOfSpacesCleaningRobotCleaned_Approach2.java) | [Open Problem](https://leetcode.com/problems/number-of-spaces-cleaning-robot-cleaned/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/number-of-spaces-cleaning-robot-cleaned/)._

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2061_NumberOfSpacesCleaningRobotCleaned_Approach1.java`](./Solution2061_NumberOfSpacesCleaningRobotCleaned_Approach1.java)

```java
import java.util.*;

public class Solution2061_NumberOfSpacesCleaningRobotCleaned_Approach1 {

    private final int[] DIRECTIONS = { 0, 1, 0, -1, 0 };

    public int numberOfCleanRooms(int[][] room) {
        int rows = room.length;
        int cols = room[0].length;
        Set<String> visited = new HashSet<>();
        Set<String> cleaned = new HashSet<>();
        return clean(room, rows, cols, 0, 0, 0, visited, cleaned);
    }

    private int clean(
        int[][] room,
        int rows,
        int cols,
        int row,
        int col,
        int direction,
        Set<String> visited,
        Set<String> cleaned
    ) {
        // If the robot already visited this space facing this direction
        // Return the number of spaces cleaned
        if (visited.contains(row + "," + col + "," + direction)) {
            return cleaned.size();
        }

        // Mark the space as visited facing this direction and cleaned
        visited.add(row + "," + col + "," + direction);
        cleaned.add(row + "," + col);

        // Clean the next space straight ahead if it's empty and in the room
        int nextRow = row + DIRECTIONS[direction];
        int nextCol = col + DIRECTIONS[direction + 1];
        if (
            0 <= nextRow &&
            nextRow < rows &&
            0 <= nextCol &&
            nextCol < cols &&
            room[nextRow][nextCol] == 0
        ) {
            return clean(
                room,
                rows,
                cols,
                nextRow,
                nextCol,
                direction,
                visited,
                cleaned
            );
        }

        // Otherwise turn right and clean the current space
        return clean(
            room,
            rows,
            cols,
            row,
            col,
            (direction + 1) % 4,
            visited,
            cleaned
        );
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2061_NumberOfSpacesCleaningRobotCleaned_Approach2.java`](./Solution2061_NumberOfSpacesCleaningRobotCleaned_Approach2.java)

```java
import java.util.*;

public class Solution2061_NumberOfSpacesCleaningRobotCleaned_Approach2 {

    private static final int[] DIRECTIONS = { 0, 1, 0, -1, 0 };

    public int numberOfCleanRooms(int[][] room) {
        int rows = room.length;
        int cols = room[0].length;
        int cleaned = 0;

        int row = 0, col = 0;
        int direction = 0;

        // Clean until we revisit a space facing the same direction
        while (((room[row][col] >> (direction + 1)) & 1) == 0) {
            // If the robot hasn't cleaned this space yet, increment cleaned
            if (room[row][col] == 0) {
                cleaned += 1;
            }

            // Mark the space as visited facing this direction
            room[row][col] |= 1 << (direction + 1);

            // Clean the next space straight ahead if it's empty and in the room
            int nextRow = row + DIRECTIONS[direction];
            int nextCol = col + DIRECTIONS[direction + 1];
            if (
                0 <= nextRow &&
                nextRow < rows &&
                0 <= nextCol &&
                nextCol < cols &&
                room[nextRow][nextCol] != 1
            ) {
                row = nextRow;
                col = nextCol;
            } else {
                // Otherwise turn right and clean the current space
                direction = (direction + 1) % 4;
            }
        }
        return cleaned;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2061_NumberOfSpacesCleaningRobotCleaned_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_2061_number_of_spaces_cleaning_robot_cleaned/java/Solution2061_NumberOfSpacesCleaningRobotCleaned_Approach1Test.java)
- [`Solution2061_NumberOfSpacesCleaningRobotCleaned_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_2061_number_of_spaces_cleaning_robot_cleaned/java/Solution2061_NumberOfSpacesCleaningRobotCleaned_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
