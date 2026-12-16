<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2768 — Number of Black Blocks

### *Arrays, Hashing & Greedy · Array, Hash Table, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2768** | 🟡 Medium | Array, Hash Table, Enumeration | [`Solution2768_NumberOfBlackBlocks_Approach1.java`](./Solution2768_NumberOfBlackBlocks_Approach1.java) · [`Solution2768_NumberOfBlackBlocks_Approach2.java`](./Solution2768_NumberOfBlackBlocks_Approach2.java) · [`Solution2768_NumberOfBlackBlocks_Approach3.java`](./Solution2768_NumberOfBlackBlocks_Approach3.java) | [Open Problem](https://leetcode.com/problems/number-of-black-blocks/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two integers `m` and `n` representing the dimensions of a **0-indexed** `m x n` grid.

You are also given a **0-indexed** 2D integer matrix `coordinates`, where `coordinates[i] = [x, y]` indicates that the cell with coordinates `[x, y]` is colored **black**. All cells in the grid that do not appear in `coordinates` are **white**.

A block is defined as a `2 x 2` submatrix of the grid. More formally, a block with cell `[x, y]` as its top-left corner where `0 <= x < m - 1` and `0 <= y < n - 1` contains the coordinates `[x, y]`, `[x + 1, y]`, `[x, y + 1]`, and `[x + 1, y + 1]`.

Return _a**0-indexed** integer array_ `arr` _of size_ `5` _such that_ `arr[i]` _is the number of blocks that contains exactly_ `i` _**black** cells_.

**Example 1:**
    
    
    **Input:** m = 3, n = 3, coordinates = [[0,0]]
    **Output:** [3,1,0,0,0]
    **Explanation:** The grid looks like this:
    ![](./images/lc_2768_number_of_black_blocks_img1.png)
    There is only 1 block with one black cell, and it is the block starting with cell [0,0].
    The other 3 blocks start with cells [0,1], [1,0] and [1,1]. They all have zero black cells. 
    Thus, we return [3,1,0,0,0]. 
    

**Example 2:**
    
    
    **Input:** m = 3, n = 3, coordinates = [[0,0],[1,1],[0,2]]
    **Output:** [0,2,2,0,0]
    **Explanation:** The grid looks like this:
    ![](./images/lc_2768_number_of_black_blocks_img2.png)
    There are 2 blocks with two black cells (the ones starting with cell coordinates [0,0] and [0,1]).
    The other 2 blocks have starting cell coordinates of [1,0] and [1,1]. They both have 1 black cell.
    Therefore, we return [0,2,2,0,0].
    

**Constraints:**

  * `2 <= m <= 10^5`
  * `2 <= n <= 10^5`
  * `0 <= coordinates.length <= 10^4`
  * `coordinates[i].length == 2`
  * `0 <= coordinates[i][0] < m`
  * `0 <= coordinates[i][1] < n`
  * It is guaranteed that `coordinates` contains pairwise distinct coordinates.

---

## ☕ Java Solutions

### 💡 Approach 1: [Java][HashMap] Readable code to understand logic — [`Solution2768_NumberOfBlackBlocks_Approach1.java`](./Solution2768_NumberOfBlackBlocks_Approach1.java)

#### 📝 Explanation

**Intuition**

Instead of checking every 2×2 block to see how many black cells it contains, we can **flip the perspective**:
For each black cell, update all the 2×2 blocks it could be part of.

**Approach**

- Iterate through all the coordinates one by one.
- For each black cell, imagine the 4 possible 2×2 blocks it could be part of. These correspond to blocks where the black cell appears as:

  i.e., top-left, top-right, bottom-left, or bottom-right of a block.

- For each valid block, increment the count of black cells at the block's **top-left corner** in a map.

**Complexity**

- **Time complexity:**
  Let `n` be the number of black cells (i.e., `coordinates.length`).
  Each cell updates up to 4 blocks → **O(n)**

- **Space complexity:**
  At most `4n` entries in the map → **O(n)**

_Explanation source: [original post](https://leetcode.com/problems/number-of-black-blocks/solutions/6657759/)_

```java
import java.util.*;

public class Solution2768_NumberOfBlackBlocks_Approach1 {
    public long[] countBlackBlocks(int m, int n, int[][] coordinates) {
        HashMap<String, Integer> map = new HashMap<>();
        StringBuilder sb = new StringBuilder();

        for (int[] xy : coordinates) {
            int x = xy[0];
            int y = xy[1];

            if (x + 1 < m && y + 1 < n) addToMap(sb, x, y, map);       // Bottom-right
            if (x + 1 < m && y - 1 >= 0) addToMap(sb, x, y - 1, map);  // Bottom-left
            if (x - 1 >= 0 && y + 1 < n) addToMap(sb, x - 1, y, map);  // Top-right
            if (x - 1 >= 0 && y - 1 >= 0) addToMap(sb, x - 1, y - 1, map); // Top-left
        }

        long[] res = new long[5];
        for (int count : map.values()) {
            res[count]++;
        }

        res[0] = (long)(m - 1) * (n - 1) - map.size(); // Count of blocks with 0 black cells
        return res;
    }

    public void addToMap(StringBuilder sb, int x, int y, HashMap<String, Integer> map) {
        sb.setLength(0);
        sb.append(x).append(',').append(y);
        String key = sb.toString();
        map.put(key, map.getOrDefault(key, 0) + 1);
    }
}
```

### 💡 Approach 2: Java concise solution — [`Solution2768_NumberOfBlackBlocks_Approach2.java`](./Solution2768_NumberOfBlackBlocks_Approach2.java)

#### 📝 Explanation

**Intuition**

We can do better than O(m*n) which is brute force.
Hint: Mostly empty matrix, so no need to calculate for all the blocks.

**Approach**

From each coordinate i.e. black cell, we increment the 4 blocks where it will be counted. Then go over the blocks which are affected by these black cells (maximum 4*number of coordinates).

We map 2D blocks into 1D array for indexing.

**Complexity**

- Time complexity:
O(coordinates)

- Space complexity:
O(coordinates)

_Explanation source: [original post](https://leetcode.com/problems/number-of-black-blocks/solutions/6668082/)_

```java
import java.util.*;

public class Solution2768_NumberOfBlackBlocks_Approach2 {
    void updateCount(Map<Integer, Integer> cnt, int row, int col, int m, int n) {
        if (row < 0 || col < 0 || row >= m-1 || col >= n-1) return;
        int block = col + n*row;
        cnt.put(block, cnt.getOrDefault(block, 0)+1);
    }
    public long[] countBlackBlocks(int m, int n, int[][] coordinates) {
        Map<Integer, Integer> cnt = new HashMap<>();
        for (int[] black: coordinates) {
            updateCount(cnt, black[0], black[1], m, n);
            updateCount(cnt, black[0]-1, black[1]-1, m, n);
            updateCount(cnt, black[0]-1, black[1], m, n);
            updateCount(cnt, black[0], black[1]-1, m, n);
        }
        // 0 -> 2, 4->1, 1->2, 3->1
        long[] arr = new long[5];
        for (Integer val : cnt.values()) {
            arr[val]++;
        }
        arr[0] = (m-1)*(long)(n-1) - (arr[1] + arr[2] + arr[3] + arr[4]);
        return arr;
    }
}
```

### 💡 Approach 3: Easy Approach and Easy to Understand (Beginner Friendly) 😊😊 — [`Solution2768_NumberOfBlackBlocks_Approach3.java`](./Solution2768_NumberOfBlackBlocks_Approach3.java)

#### 📝 Explanation

**💡 Intuition Behind the Approach**

We are asked to count how many 2×2 blocks contain exactly 0, 1, 2, 3, or 4 black cells.

Instead of iterating over all possible 2×2 blocks, your idea flips the perspective:

👉 Start from each black cell and explore the 2×2 blocks it can belong to.

---
**🧠 Key Observation**

A single cell (x, y) can be part of at most 4 different 2×2 blocks, depending on its position:
* Top-left block
* Top-right block
* Bottom-left block
* Bottom-right block

So for every black cell, you try to form these 4 possible 2×2 squares.

---
**🔍 How Your Code Works**

1. Fast lookup using HashSet
You store all black cells in a set:

👉 This allows O(1) checking whether a cell is black.

---
2. Try forming 4 possible 2×2 blocks
For each black cell, you check 4 configurations:
    * Right + Down → forms one square
    * Left + Down → another
    * Left + Up → another
    * Right + Up → another

    Each configuration checks 3 neighbors, because:
    * the current cell is already black → count starts from 1
---
3. Count black cells in each block
For each valid 2×2 block:
    * Count how many of the 4 cells are black
    * Update:

    If any cell goes out of bounds → discard that block

---
* ⚠️ Important Detail (Overcounting)
Each 2×2 block is counted multiple times:
Black cells in block -------> Counted how many times
1 black cell -------> 1 time
2 black cells -------> 2 times
3 black cells -------> 3 times
4 black cells -------> 4 times

👉 That’s why you fix it using:

---
4. Count zero-black blocks
Total number of 2×2 blocks:

    Subtract all known counts:

---
**⚡ Complexity**

* Let k = number of black cells
* Each cell checks 4 blocks → O(4k) ≈ O(k)
* Hash lookup → O(1)

👉 Overall: O(k)

---
**✨ Why This Approach Works Well**

* Avoids scanning entire grid
* Focuses only on relevant cells (black cells)
* Uses constant-time lookup
* Correctly adjusts for overcounting

_Explanation source: [original post](https://leetcode.com/problems/number-of-black-blocks/solutions/7721674/)_

```java
import java.util.*;

public class Solution2768_NumberOfBlackBlocks_Approach3 {
    public long[] countBlackBlocks(int m, int n, int[][] coordinates) {
        Set<Long> set = new HashSet<>();
        for(int[] coordinate : coordinates) {
            set.add(((long) coordinate[0] * n) + coordinate[1]);
        }

        long[] ans = new long[5];
        for(int[] cord : coordinates) {
            
            int cnt = 1;
            int[][] dirs1 = {{0, 1}, {1, 1}, {1, 0}};
            for (int[] dir : dirs1) {
                int x = cord[0] + dir[0];
                int y = cord[1] + dir[1];
                if (x < 0 || y < 0 || x >= m || y >= n) {
                    cnt = -1;
                    break;
                }

                if (set.contains(((long) x * n) + y)) cnt++;
            }
            if (cnt != -1) ans[cnt]++;

            cnt = 1;
            int[][] dirs2 = {{0, -1}, {1, 0}, {1, -1}};
            for (int[] dir : dirs2) {
                int x = cord[0] + dir[0];
                int y = cord[1] + dir[1];
                if (x < 0 || y < 0 || x >= m || y >= n) {
                    cnt = -1;
                    break;
                }

                if (set.contains(((long) x * n) + y)) cnt++;
            }
            if (cnt != -1) ans[cnt]++;

            cnt = 1;
            int[][] dirs3 = {{0, -1}, {-1, -1}, {-1, 0}};
            for (int[] dir : dirs3) {
                int x = cord[0] + dir[0];
                int y = cord[1] + dir[1];
                if (x < 0 || y < 0 || x >= m || y >= n) {
                    cnt = -1;
                    break;
                }

                if (set.contains(((long) x * n) + y)) cnt++;
            }
            if (cnt != -1) ans[cnt]++;

            cnt = 1;
            int[][] dirs4 = {{0, 1}, {-1, 0}, {-1, 1}};
            for (int[] dir : dirs4) {
                int x = cord[0] + dir[0];
                int y = cord[1] + dir[1];
                if (x < 0 || y < 0 || x >= m || y >= n) {
                    cnt = -1;
                    break;
                }

                if (set.contains(((long) x * n) + y)) cnt++;
            }
            if (cnt != -1) ans[cnt]++;
        }

        for(int i = 2; i < 5;i++) {
            ans[i] /= i;
        }

        long total = (long) (m - 1) *(n-1);

        for(long ele: ans) total -= ele;
        ans[0] = total;

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2768_NumberOfBlackBlocks_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2768_number_of_black_blocks/java/Solution2768_NumberOfBlackBlocks_Approach1Test.java)
- [`Solution2768_NumberOfBlackBlocks_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2768_number_of_black_blocks/java/Solution2768_NumberOfBlackBlocks_Approach2Test.java)
- [`Solution2768_NumberOfBlackBlocks_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_2768_number_of_black_blocks/java/Solution2768_NumberOfBlackBlocks_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
